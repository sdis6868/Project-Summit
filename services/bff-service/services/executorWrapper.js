import { GraphQLError } from 'graphql';
import { rolePermissions } from '../config/permissions.js';

export function restrictFieldsByRole(executor, userRole) {
  return async ({ document, variables }) => {
    if (!userRole) {
      throw new GraphQLError('User role not provided', { extensions: { status: 401 } });
    }

    const allowed = rolePermissions[userRole];
    if (!allowed) {
      throw new GraphQLError('Invalid user role', { extensions: { status: 403 } });
    }

    const operationFields = document.definitions
      .filter(def => def.kind === 'OperationDefinition')
      .flatMap(def => def.selectionSet.selections.map(sel => sel.name.value));

    const forbiddenField = operationFields.find(f =>
      !allowed.queries.includes(f) && !allowed.mutations.includes(f)
    );

    if (forbiddenField) {
      throw new GraphQLError(
        `Access to '${forbiddenField}' is forbidden for role ${userRole}`,
        { extensions: { status: 403 } }
      );
    }

    return executor({ document, variables });
  };
}
