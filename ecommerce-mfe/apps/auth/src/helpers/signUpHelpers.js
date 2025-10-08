import { v5 as uuidv5 } from "uuid";
import { NAMESPACE } from "../constants/signUpConstants";
import { CREATE_USER_MUTATION } from "../graphql/signUpQueries";

export const generateUserUUID = (email, password) => {
  const uniqueString = `${email}:${password}`;
  return uuidv5(uniqueString, NAMESPACE);
};

export const createUser = async (formData, userUUID) => {
  const mutation = CREATE_USER_MUTATION(formData, userUUID);

  const response = await fetch("http://localhost:4000/", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ query: mutation }),
  });

  const result = await response.json();
  return result.data?.createUser || null;
};
