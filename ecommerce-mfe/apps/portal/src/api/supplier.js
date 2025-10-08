const GRAPHQL_URL = "http://localhost:4000/";

export const fetchProductsBySupplierQuery = (supplierId, page = 1, size = 100) => `
  query {
    getProductBySupplierId(supplierId: "${supplierId}", page: ${page}, size: ${size}) {
      status
      message
      data {
        productId
        productName
        productDescription
        price
        discount
        stockQuantity
        status
        imgUrl
        createdAt
        updatedAt
      }
    }
  }
`;

export const fetchCategoriesQuery = (page = 1, size = 1000) => `
  query {
    getCategories(page: ${page}, size: ${size}) {
      status
      message
      data {
        categoryId
        categoryName
      }
    }
  }
`;

export const createProductMutation = (input) => `
  mutation {
    createProduct(input: {
      productName: "${input.productName}",
      productDescription: "${input.productDescription}",
      price: ${input.price},
      discount: ${input.discount || 0},
      stockQuantity: ${input.stockQuantity},
      categoryId: "${input.categoryId}",
      supplierId: "${input.supplierId}"
    }) {
      status
      message
      data {
        productId
        productName
        imgUrl
      }
    }
  }
`;

export const deleteProductMutation = (productId) => `
  mutation {
    deleteProduct(productId: "${productId}") {
      status
      message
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
