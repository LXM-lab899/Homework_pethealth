import request from "../utils/request";

export function getHealthOverviewApi(petId) {
  return request({
    url: `/health/overview/${petId}`,
    method: "get",
  });
}

export function addWeightApi(data) {
  return request({
    url: "/health/weight",
    method: "post",
    data,
  });
}

export function updateWeightApi(id, data) {
  return request({
    url: `/health/weight/${id}`,
    method: "put",
    data,
  });
}

export function deleteWeightApi(id) {
  return request({
    url: `/health/weight/${id}`,
    method: "delete",
  });
}

export function addVaccineApi(data) {
  return request({
    url: "/health/vaccine",
    method: "post",
    data,
  });
}

export function updateVaccineApi(id, data) {
  return request({
    url: `/health/vaccine/${id}`,
    method: "put",
    data,
  });
}

export function deleteVaccineApi(id) {
  return request({
    url: `/health/vaccine/${id}`,
    method: "delete",
  });
}

export function addDewormApi(data) {
  return request({
    url: "/health/deworm",
    method: "post",
    data,
  });
}

export function updateDewormApi(id, data) {
  return request({
    url: `/health/deworm/${id}`,
    method: "put",
    data,
  });
}

export function deleteDewormApi(id) {
  return request({
    url: `/health/deworm/${id}`,
    method: "delete",
  });
}
