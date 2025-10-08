import bcrypt from 'bcryptjs';
import jwt from 'jsonwebtoken';
import { v4 as uuidv4 } from 'uuid';
import { delegateToSchema } from '@graphql-tools/delegate';

export const authResolvers = {
  Mutation: {
    register: async (_, { firstName, lastName, email, password, role }, context) => {
      const hashedPassword = await bcrypt.hash(password, 10);
      const userId = uuidv4();

      try {
        const result = await delegateToSchema({
          schema: context.userSchema,
          operation: 'mutation',
          fieldName: 'createUser',
          args: { input: { id: userId, firstName, lastName, email, password: hashedPassword, role } },
          context,
        });

        return result;
      } catch (err) {
        throw new Error(`Failed to create user via User Service: ${err.message}`);
      }
    },

    login: async (_, { email, password }, context) => {
      try {
        const user = await delegateToSchema({
          schema: context.userSchema,
          operation: 'query',
          fieldName: 'userByEmail',
          args: { email },
          context,
        });

        if (!user) throw new Error('Invalid credentials');

        const valid = await bcrypt.compare(password, user.password);
        if (!valid) throw new Error('Invalid credentials');

        const token = jwt.sign({ userId: user.id, role: user.role }, 'your-secret-key', { expiresIn: '1h' });

        return {
          token,
          user: {
            id: user.id,
            firstName: user.firstName,
            lastName: user.lastName,
            email: user.email,
            role: user.role,
          },
        };
      } catch (err) {
        throw new Error(`Login failed: ${err.message}`);
      }
    },
  },
};
