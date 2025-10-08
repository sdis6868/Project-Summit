const GRAPHQL_URL = "http://localhost:4000/";

export const fetchCartItemsQuery = (userId) => `
  query {
    getCartItems(userId: "${userId}") {
      status
      message
      data {
        itemId
        productId
        productName
        productDescription
        price
        quantity
        imgUrl
        addedAt
      }
    }
  }
`;

export const updateCartQuantityMutation = (userId, itemId, quantity) => `
  mutation {
    updateCartProduct(userId: "${userId}", itemId: "${itemId}", quantity: ${quantity}) {
      status
      message
      data {
        itemId
        quantity
      }
    }
  }
`;

export const removeCartItemMutation = (userId, itemId) => `
  mutation {
    removeProduct(userId: "${userId}", itemId: "${itemId}") {
      status
      message
      data {
        itemId
      }
    }
  }
`;

export const executeGraphQL = async (query) => {
  const res = await fetch(GRAPHQL_URL, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ query }),
  });
  const result = await res.json();
  if (result.errors?.length) throw new Error(result.errors.map(e => e.message).join(", "));
  return result.data;
};
