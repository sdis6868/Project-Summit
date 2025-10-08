import { v5 as uuidv5 } from "uuid";
import { NAMESPACE } from "../constants/loginConstants";
import { GET_USER_BY_ID_QUERY } from "../graphql/loginQueries";

export const generateUserUUID = (email, password) => {
  const uniqueString = `${email}:${password}`;
  return uuidv5(uniqueString, NAMESPACE);
};

export const fetchUserByUUID = async (userUUID) => {
  const query = GET_USER_BY_ID_QUERY(userUUID);

  const response = await fetch("http://localhost:4000/", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ query }),
  });

  const result = await response.json();
  return result.data?.getUserByUserID || null;
};
