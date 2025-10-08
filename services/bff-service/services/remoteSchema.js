import { wrapSchema, introspectSchema, FilterRootFields } from '@graphql-tools/wrap';
import { print } from 'graphql';
import { fetch } from 'cross-fetch';
import { logger } from '../config/logger.js';
import { restrictFieldsByRole } from './executorWrapper.js';

export async function makeRemoteSchema(
  uri,
  blockedQueries = [],
  blockedMutations = [],
  userRole = null
) {
  if (!uri) {
    logger.warn('Remote service URL is not defined!');
    return null;
  }

  let executor = async ({ document, variables }) => {
  const query = print(document);



  try {
    const res = await fetch(uri, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ query, variables }),
    });

    if (!res.ok) throw new Error(`HTTP ${res.status}`);
    const json = await res.json();


    return json;
  } catch (err) {
    logger.warn(`Error fetching schema from ${uri}: ${err.message}`);
    return { data: {} };
  }
};


  if (userRole) {
    executor = restrictFieldsByRole(executor, userRole);
  }

  try {
    const schema = await introspectSchema(executor);

    const transforms = [];
    if (blockedQueries.length || blockedMutations.length) {
      transforms.push(
        new FilterRootFields((operation, fieldName) => {
          if (operation === 'Query') return !blockedQueries.includes(fieldName);
          if (operation === 'Mutation') return !blockedMutations.includes(fieldName);
          return true;
        })
      );
    }

    return wrapSchema({ schema, executor, transforms });
  } catch (err) {
    logger.warn(`Skipping schema from ${uri}: ${err.message}`);
    return null;
  }
}
