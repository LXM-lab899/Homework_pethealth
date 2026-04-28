import request from "../utils/request";

export function getMyAlertsApi() {
  return request({
    url: "/alerts/my",
    method: "get",
  });
}

export function markReadApi(id) {
  return request({
    url: `/alerts/${id}/read`,
    method: "put",
  });
}
