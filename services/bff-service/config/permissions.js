export const rolePermissions = {
  CUSTOMER: {
    queries: [
      'getAllProducts',
      'getCartItems',
      'getCategories',
      'getCategoryById',
      'getItemDetails',
      'getProductByCategory',
      'getProductById',
      'getProductByStatus',
      'searchProducts'
    ],
    mutations: [
      'updateCartProduct'
    ],
  },
  SUPPLIER: {
    queries: [
      'getAllProducts',
      'getProductBySupplierId',
      'getProductByCategory',
      'getProductById',
      'getProductByStatus'
    ],
    mutations: [
      'addProduct',
      'updateProduct',
      'deleteProduct'
    ],
  },
  STEWARD: {
    queries: [
      'getAllProducts',
      'getProductByStewardId',
      'getCategories',
      'getCategoryById',
      'getUsers',
      'getUserByUserID'
    ],
    mutations: [
      'createCategory',
      'updateCategory',
      'deleteCategory',
      'updateProductStatus',
    ],
  },
};
