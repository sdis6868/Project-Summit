export const CREATE_USER_MUTATION = (formData, userUUID) => `
  mutation {
    createUser(input: {
      phone: "${formData.phone}"
      userId: "${userUUID}"
      email: "${formData.email}"
      firstName: "${formData.firstName}"
      lastName: "${formData.lastName}"
      role: ${formData.role.toUpperCase()}
    }) {
      status
      message
      user {
        userId
        firstName
        lastName
        email
        phone
        createdAt
        updatedAt
        role
      }
    }
  }
`;
