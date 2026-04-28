import request from "../utils/request";

export function ipLocationApi() {
  return request({
    url: "/lbs/ip-location",
    method: "get",
  });
}

export function searchLbsApi(params) {
  return request({
    url: "/lbs/search",
    method: "get",
    params,
  });
}

export function drivingRouteApi(params) {
  return request({
    url: "/lbs/route/driving",
    method: "get",
    params,
  });
}
