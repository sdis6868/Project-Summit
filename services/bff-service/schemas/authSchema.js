import { gql } from 'graphql-tag';

export const authTypeDefs = gql`
  type User {
    id: ID!
    firstName: String!
    lastName: String!
    email: String!
    role: String!
  }

  type AuthPayload {
    token: String!
    user: User!
  }

  type Mutation {
    register(
      firstName: String!
      lastName: String!
      email: String!
      password: String!
      role: String!
    ): User!

    login(email: String!, password: String!): AuthPayload!
  }
`;
