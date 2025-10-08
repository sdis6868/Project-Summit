import { ApolloServer } from '@apollo/server';
import { startStandaloneServer } from '@apollo/server/standalone';
import { buildGatewaySchema } from './schemas/index.js';
import { logger } from './config/logger.js';


async function startServer() {
  const schema = await buildGatewaySchema();

  const server = new ApolloServer({
    schema,
    context: ({ req }) => {
      const userRole = req.headers['x-user-role']; 
      return { userRole };
    },
    formatError: (err) => ({
      status: err.extensions?.status || 500,
      message: err.message || 'Internal Server Error',
      data: null,
    }),
  });

  const { url } = await startStandaloneServer(server, {
    listen: { port: 4000 },
  });

  logger.info(`BFF Gateway running at ${url}`);
}

startServer().catch((err) => {
  logger.error('Failed to start BFF server', err);
});
