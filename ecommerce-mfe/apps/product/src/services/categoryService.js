export const fetchCategoriesService = async (page = 1, size = 12) => {
  const query = `query { getCategories(page: ${page}, size: ${size}) { status message data { categoryId categoryName categoryDescription imgUrl } } }`;
  try {
    const res = await fetch("http://localhost:4000/", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ query }),
    });
    const result = await res.json();
    return { categories: result.data.getCategories.data, totalItems: result.data.getCategories.data.length };
  } catch {
    return null;
  }
};

export const fetchSuppliersService = async (page = 1, size = 50) => {
  const query = `
    query GetUsers($role: UserRole!, $page: Int!, $size: Int!) {
      getUsers(role: $role, page: $page, size: $size) {
        user { userId firstName lastName email phone imgUrl }
      }
    }`;
  const variables = { role: "SUPPLIER", page, size };
  try {
    const res = await fetch("http://localhost:4000/", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ query, variables }),
    });
    const result = await res.json();
    return result.data?.getUsers?.user || [];
  } catch {
    return [];
  }
};

export const fetchFilteredProductsService = async (page, size, search, category, supplier) => {
  const query = `
    query SearchProducts($query: String!, $categoryId: ID, $supplierId: ID, $page: Int!, $size: Int!) {
      searchProducts(query: $query, categoryId: $categoryId, supplierId: $supplierId, page: $page, size: $size) {
        status
        data { productId productName price productDescription imgUrl categoryId }
        metaData { totalItems }
      }
    }`;
  const variables = { query: search, categoryId: category, supplierId: supplier, page, size };
  try {
    const res = await fetch("http://localhost:4000/", { method: "POST", headers: { "Content-Type": "application/json" }, body: JSON.stringify({ query, variables }) });
    const response = (await res.json()).data?.searchProducts;
    return { products: response.data || [], totalItems: response.metaData?.totalItems || 0 };
  } catch {
    return { products: [], totalItems: 0 };
  }
};
