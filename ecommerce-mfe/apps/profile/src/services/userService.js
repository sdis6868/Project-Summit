export const updateUserService = async (formData) => {
  const mutation = `
    mutation UpdateUser($input: UserInput!) {
      updateUser(input: $input) {
        status
        message
        user {
          userId
          firstName
          lastName
          email
          phone
          address
          imgUrl
          role
        }
      }
    }
  `;

  const variables = {
    input: {
      userId: formData.userId,
      firstName: formData.firstName,
      lastName: formData.lastName,
      email: formData.email,
      phone: formData.phone,
      address: formData.address || "",
      imgUrl: formData.imgUrl || "",
      role: formData.role?.toUpperCase() || "CUSTOMER",
      attributes: formData.attributes || {},
    },
  };

  try {
    const res = await fetch("http://localhost:4000/", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ query: mutation, variables }),
    });

    const result = await res.json();

    if (result.errors) {
      console.error("GraphQL errors:", result.errors);
      throw new Error(result.errors[0].message);
    }

    return result.data?.updateUser;
  } catch (error) {
    console.error("Update failed:", error);
    throw error;
  }
};


export const fetchUserByIdService = async (userId) => {
  const query = `
    query GetUser($userId: String!) {
      getUserByUserID(userId: $userId) {
        status
        message
        user {
          userId
          firstName
          lastName
          email
          phone
          address
          role
          attributes
          imgUrl
          createdAt
          updatedAt
        }
      }
    }`;

  try {
    const res = await fetch("http://localhost:4000/", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ query, variables: { userId } }),
    });
    const result = await res.json();
    return result.data?.getUserByUserID || null;
  } catch (err) {
    console.error(err);
    return null;
  }
};