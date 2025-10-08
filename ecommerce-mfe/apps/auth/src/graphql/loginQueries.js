export const GET_USER_BY_ID_QUERY = (userUUID) => `
  query {
    getUserByUserID(userId: "${userUUID}") {
      status
      message
      user {
        userId
        firstName
        lastName
        email
        phone
        address
        attributes
        role
        imgUrl
        createdAt
        updatedAt
      }
    }
  }
`;
