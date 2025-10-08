import { fetchGraphQL, GET_PENDING_PRODUCTS, GET_REVIEWED_PRODUCTS, UPDATE_PRODUCT_STATUS, CREATE_SEARCH_PRODUCT } from "../api/stewardApi";

export const getPendingProducts = async () => {
  const data = await fetchGraphQL(GET_PENDING_PRODUCTS);
  return data?.getProductByStatus?.data || [];
};

export const getReviewedProducts = async (stewardId) => {
  const data = await fetchGraphQL(GET_REVIEWED_PRODUCTS, { stewardId });
  return data?.getProductByStewardId?.data || [];
};

export const updateProductStatus = async (productId, status, stewardId, reason, fetchPendingProducts, fetchReviewedProducts, createSearchProductFunc, message) => {
  if (!reason || reason.trim() === "") {
    message.warning("Action cancelled: reason is required.");
    return;
  }

  const data = await fetchGraphQL(UPDATE_PRODUCT_STATUS, { productId, status, stewardId, stewardReason: reason });
  if (data?.updateProductStatus?.status === "200") {
    const updatedProduct = data.updateProductStatus.data;
    fetchPendingProducts();
    fetchReviewedProducts();
    if (status === "ACCEPTED") await createSearchProductFunc(updatedProduct);
  } else {
    message.error(data?.updateProductStatus?.message || "Failed to update product status.");
  }
};

export const createSearchProduct = async (product) => {
  const data = await fetchGraphQL(CREATE_SEARCH_PRODUCT, {
    input: {
      productId: product.productId,
      productName: product.productName,
      productDescription: product.productDescription,
      price: parseFloat(product.price),
      discount: product.discount ?? 0,
      stockQuantity: product.stockQuantity ?? 0,
      categoryId: product.category.categoryId,
      supplierId: product.supplierId,
      imgUrl: product.imgUrl,
    },
  });
  if (data?.createSearchProduct?.status === "200") console.log("Product saved to search db successfully!");
};
