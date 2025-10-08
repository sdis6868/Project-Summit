export const fetchGraphQL = async (query, variables = {}) => {
  try {
    const res = await fetch("http://localhost:4000/", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ query, variables }),
    });
    const result = await res.json();
    return result.data;
  } catch (err) {
    throw new Error("GraphQL request failed");
  }
};

// ------------------- Queries -------------------
export const GET_PENDING_PRODUCTS = `
  query {
    getProductByStatus(page: 1, size: 100, status: PENDING) {
      data { productId productName productDescription price }
    }
  }
`;

export const GET_REVIEWED_PRODUCTS = `
  query GetProductByStewardId($stewardId: ID!) {
    getProductByStewardId(stewardId: $stewardId, page: 1, size: 100) {
      data { productId productName productDescription price status }
    }
  }
`;

export const GET_MY_CATEGORIES = `
  query GetCategoriesBySteward($stewardId: ID!, $page: Int!, $size: Int!) {
    getCategoriesBySteward(stewardId: $stewardId, page: $page, size: $size) {
      status
      message
      data { categoryId categoryName categoryDescription createdAt }
    }
  }
`;

// ------------------- Mutations -------------------
export const CREATE_CATEGORY = `
  mutation CreateCategory($input: CategoryInput!) {
    createCategory(input: $input) {
      status
      message
      data { categoryId categoryName categoryDescription createdAt updatedAt imgUrl }
    }
  }
`;

export const UPDATE_CATEGORY = `
  mutation UpdateCategory($input: CategoryUpdateInput!) {
    updateCategory(input: $input) {
      status
      message
      data { categoryId categoryName categoryDescription updatedAt }
    }
  }
`;

export const DELETE_CATEGORY = `
  mutation DeleteCategory($categoryId: ID!) {
    deleteCategory(categoryId: $categoryId) { status message }
  }
`;

export const UPDATE_PRODUCT_STATUS = `
  mutation UpdateProductStatus($productId: ID!, $status: Status!, $stewardId: ID!, $stewardReason: String!) {
    updateProductStatus(
      productId: $productId,
      status: $status,
      stewardId: $stewardId,
      stewardReason: $stewardReason
    ) {
      status
      message
      data {
        productId productName productDescription price discount stockQuantity supplierId imgUrl createdAt updatedAt
        category { categoryId categoryName categoryDescription createdAt updatedAt stewardId }
      }
    }
  }
`;

export const CREATE_SEARCH_PRODUCT = `
  mutation CreateSearchProduct($input: SearchProductInput!) {
    createSearchProduct(input: $input) {
      status
      message
      data { productId productName }
    }
  }
`;
