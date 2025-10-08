import { stitchSchemas } from '@graphql-tools/stitch';
import { makeRemoteSchema } from '../services/remoteSchema.js';
import { env } from '../config/env.js';
import { logger } from '../config/logger.js';
import { GraphQLSchema, GraphQLObjectType, GraphQLString } from 'graphql';

export async function buildGatewaySchema() {
  const services = [
    { url: env.USER_SERVICE_URL, blockedQueries: [], blockedMutations: [] },
    { url: env.CART_SERVICE_URL, blockedQueries: [], blockedMutations: [] },
    { url: env.PRODUCT_SERVICE_URL, blockedQueries: [], blockedMutations: [] },
    { url: env.SEARCH_SERVICE_URL, blockedQueries: [], blockedMutations: [] },
  ];

  const schemas = await Promise.all(
    services.map(service =>
      makeRemoteSchema(
        service.url,
        service.blockedQueries || [],
        service.blockedMutations || []
      )
    )
  );

  const validSchemas = schemas.filter(Boolean);

  if (validSchemas.length === 0) {
    logger.warn('No backend services available. Starting with fallback schema.');

    return new GraphQLSchema({
      query: new GraphQLObjectType({
        name: 'Query',
        fields: {
          status: {
            type: GraphQLString,
            description: 'Returns the status of the BFF gateway',
            resolve: () => 'No backend services are currently available',
          },
        },
      }),
    });
  }

  return stitchSchemas({ subschemas: validSchemas });
}
