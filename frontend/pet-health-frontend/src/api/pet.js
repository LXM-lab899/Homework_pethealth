import request from "../utils/request";

export function getMyPetsApi() {
  return request({
    url: "/pets/my",
    method: "get",
  });
}

export function addPetApi(data) {
  return request({
    url: "/pets",
    method: "post",
    data,
  });
}

export function updatePetApi(id, data) {
  return request({
    url: `/pets/${id}`,
    method: "put",
    data,
  });
}

export function deletePetApi(id) {
  return request({
    url: `/pets/${id}`,
    method: "delete",
  });
}
