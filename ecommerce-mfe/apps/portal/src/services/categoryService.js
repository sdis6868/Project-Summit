import { fetchGraphQL, CREATE_CATEGORY, UPDATE_CATEGORY, DELETE_CATEGORY, GET_MY_CATEGORIES } from "../api/stewardApi";

export const addCategory = async (values, stewardId, imageFile, fetchMyCategories, categoryForm, message) => {
  try {
    const data = await fetchGraphQL(CREATE_CATEGORY, {
      input: { categoryName: values.categoryName, categoryDescription: values.categoryDescription, stewardId },
    });
    const category = data?.createCategory?.data;

    message.info("Uploading image...");
    const uploadRes = await fetch(category.imgUrl, { method: "PUT", body: imageFile });
    if (!uploadRes.ok) throw new Error(`Image upload failed`);

    message.success("Category and image uploaded successfully!");
    fetchMyCategories();
    categoryForm.resetFields();
  } catch (err) {
    if (err.message.includes("Image upload failed") && err.categoryId) {
      await fetchGraphQL(DELETE_CATEGORY, { categoryId: err.categoryId });
      message.error("Image upload failed. Category rolled back.");
    } else {
      message.error(err.message);
    }
  }
};

export const updateCategory = async (selectedCategory, values, stewardId, fetchMyCategories, setUpdateModalVisible, message) => {
  const data = await fetchGraphQL(UPDATE_CATEGORY, {
    input: {
      categoryId: selectedCategory.categoryId,
      categoryName: values.categoryName,
      categoryDescription: values.categoryDescription,
      stewardId,
    },
  });
  if (data?.updateCategory?.data) {
    message.success("Category updated successfully!");
    setUpdateModalVisible(false);
    fetchMyCategories();
  } else {
    message.error(data?.updateCategory?.message || "Failed to update category.");
  }
};

export const deleteCategory = async (categoryId, fetchMyCategories, message) => {
  const data = await fetchGraphQL(DELETE_CATEGORY, { categoryId });
  if (data?.deleteCategory?.status >= 200 && data?.deleteCategory?.status < 300) {
    message.success("Category deleted successfully!");
    fetchMyCategories();
  } else {
    message.error(data?.deleteCategory?.message || "Failed to delete category.");
  }
};

export const getMyCategories = async (stewardId) => {
  const data = await fetchGraphQL(GET_MY_CATEGORIES, { stewardId, page: 1, size: 100 });
  return data?.getCategoriesBySteward?.data || [];
};
