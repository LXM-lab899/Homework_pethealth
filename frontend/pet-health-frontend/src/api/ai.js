import request from "../utils/request";

export function aiConsultApi(data) {
  return request({
    url: "/ai/consult",
    method: "post",
    data,
  });
}

export function aiHistoryApi() {
  return request({
    url: "/ai/history",
    method: "get",
  });
}
