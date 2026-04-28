<template>
  <AppLayout>
    <el-row :gutter="20">
      <el-col :span="8">
        <el-card>
          <template #header>
            <span>周边服务搜索</span>
          </template>

          <el-form :model="form" label-width="80px">
            <el-form-item label="关键词">
              <el-input
                v-model="form.keywords"
                placeholder="如：宠物医院 / 宠物店"
              />
            </el-form-item>

            <el-form-item label="城市">
              <el-input v-model="form.city" placeholder="如：哈尔滨 / 北京" />
            </el-form-item>

            <el-form-item>
              <el-button type="primary" @click="handleSearch">搜索</el-button>
              <el-button @click="locateMe">重新定位</el-button>
            </el-form-item>
          </el-form>

          <el-divider />

          <div v-if="routeSummary" class="route-summary">
            <div><strong>路线摘要</strong></div>
            <div>目的地：{{ routeSummary.name }}</div>
            <div>预计时长：{{ routeSummary.durationText }}</div>
            <div>路线距离：{{ routeSummary.distanceText }}</div>
          </div>

          <div v-if="searchList.length">
            <div
              v-for="item in searchList"
              :key="item.id || item.name + item.location"
              class="result-item"
              :class="{
                active:
                  selectedPlace && selectedPlace.location === item.location,
              }"
              @click="selectPlace(item)"
            >
              <div class="result-title">{{ item.name }}</div>
              <div class="result-address">
                {{ item.address || "暂无地址信息" }}
              </div>
            </div>
          </div>
          <el-empty v-else description="暂无搜索结果" />
        </el-card>
      </el-col>

      <el-col :span="16">
        <el-card>
          <template #header>
            <span>地图展示</span>
          </template>
          <div id="amap-container" style="height: 650px; width: 100%"></div>
        </el-card>
      </el-col>
    </el-row>
  </AppLayout>
</template>

<script setup>
import { onMounted, reactive, ref } from "vue";
import { ElMessage } from "element-plus";
import AppLayout from "../components/AppLayout.vue";
import { ipLocationApi, searchLbsApi, drivingRouteApi } from "../api/lbs";

const form = reactive({
  keywords: "宠物医院",
  city: "",
});

const map = ref(null);
const searchList = ref([]);
const selectedPlace = ref(null);
const routeSummary = ref(null);

const userLngLat = ref(null);
const userMarker = ref(null);
const routePolyline = ref(null);

// 普通 marker 列表
const placeMarkers = ref([]);

function createMarkerContent(color = "#409EFF") {
  const div = document.createElement("div");
  div.style.width = "18px";
  div.style.height = "18px";
  div.style.borderRadius = "50%";
  div.style.backgroundColor = color;
  div.style.border = "2px solid #fff";
  div.style.boxShadow = "0 0 6px rgba(0,0,0,0.35)";
  return div;
}

function clearPlaceMarkers() {
  if (map.value && placeMarkers.value.length) {
    map.value.remove(placeMarkers.value);
  }
  placeMarkers.value = [];
}

function clearRoute() {
  if (map.value && routePolyline.value) {
    map.value.remove(routePolyline.value);
    routePolyline.value = null;
  }
  routeSummary.value = null;
}

function drawUserMarker() {
  if (!map.value || !userLngLat.value) return;

  if (userMarker.value) {
    map.value.remove(userMarker.value);
  }

  userMarker.value = new AMap.Marker({
    position: userLngLat.value,
    title: "我的位置",
    content: createMarkerContent("#67C23A"),
  });

  map.value.add(userMarker.value);
}

function formatDuration(seconds) {
  const sec = Number(seconds || 0);
  const minutes = Math.round(sec / 60);
  if (minutes < 60) {
    return `${minutes} 分钟`;
  }
  const hours = Math.floor(minutes / 60);
  const remain = minutes % 60;
  return `${hours} 小时 ${remain} 分钟`;
}

function formatDistance(meters) {
  const m = Number(meters || 0);
  if (m < 1000) {
    return `${m} 米`;
  }
  return `${(m / 1000).toFixed(1)} 公里`;
}

function updateMarkerHighlight() {
  placeMarkers.value.forEach((marker) => {
    const markerLocation = marker.getExtData()?.location;
    const isActive =
      selectedPlace.value && markerLocation === selectedPlace.value.location;
    marker.setContent(createMarkerContent(isActive ? "#F56C6C" : "#409EFF"));
  });
}

async function locateByBrowser() {
  return new Promise((resolve, reject) => {
    if (!navigator.geolocation) {
      reject(new Error("当前浏览器不支持定位"));
      return;
    }

    navigator.geolocation.getCurrentPosition(
      (position) => {
        const lng = position.coords.longitude;
        const lat = position.coords.latitude;
        resolve([lng, lat]);
      },
      (err) => reject(err),
      {
        enableHighAccuracy: true,
        timeout: 10000,
        maximumAge: 0,
      },
    );
  });
}

async function locateByIpFallback() {
  const res = await ipLocationApi();
  const raw = res?.data?.raw;
  if (raw && raw.rectangle) {
    const firstPoint = raw.rectangle.split(";")[0];
    const [lng, lat] = firstPoint.split(",").map(Number);
    return [lng, lat];
  }
  throw new Error("IP定位失败");
}

async function locateMe() {
  try {
    // 优先浏览器真实定位
    userLngLat.value = await locateByBrowser();
    if (map.value) {
      map.value.setCenter(userLngLat.value);
      map.value.setZoom(14);
    }
    drawUserMarker();
    ElMessage.success("已使用浏览器定位");
  } catch (e) {
    try {
      // 失败则回退到IP定位
      userLngLat.value = await locateByIpFallback();
      if (map.value) {
        map.value.setCenter(userLngLat.value);
        map.value.setZoom(12);
      }
      drawUserMarker();
      ElMessage.warning("浏览器定位失败，已回退到IP定位");
    } catch {
      ElMessage.error("定位失败");
    }
  }
}

async function initMap() {
  map.value = new AMap.Map("amap-container", {
    zoom: 12,
    center: [126.642464, 45.756967], // 先给一个哈尔滨默认点，避免老是北京
  });

  await locateMe();
}

async function handleSearch() {
  try {
    const res = await searchLbsApi({
      keywords: form.keywords,
      city: form.city,
    });

    console.log("LBS search response:", res);

    const raw = res?.data?.raw;
    const pois = raw?.pois || [];
    searchList.value = pois;
    selectedPlace.value = null;
    clearRoute();
    clearPlaceMarkers();
    drawUserMarker();

    pois.forEach((item) => {
      if (!item.location) return;

      const [lng, lat] = item.location.split(",").map(Number);
      const marker = new AMap.Marker({
        position: [lng, lat],
        title: item.name,
        content: createMarkerContent("#409EFF"),
        extData: {
          location: item.location,
        },
      });

      marker.on("click", () => {
        selectPlace(item);
      });

      placeMarkers.value.push(marker);
    });

    if (placeMarkers.value.length) {
      map.value.add(placeMarkers.value);
      map.value.setFitView([
        ...placeMarkers.value,
        ...(userMarker.value ? [userMarker.value] : []),
      ]);
    } else {
      ElMessage.warning("未搜索到结果");
    }
  } catch (e) {
    console.error("LBS search error:", e);
    ElMessage.error(e?.response?.data?.message || e?.message || "搜索失败");
  }
}

async function selectPlace(item) {
  selectedPlace.value = item;
  updateMarkerHighlight();
  clearRoute();

  if (!item.location) {
    ElMessage.warning("该地点没有坐标");
    return;
  }

  const [lng, lat] = item.location.split(",").map(Number);
  map.value.setCenter([lng, lat]);
  map.value.setZoom(15);

  if (!userLngLat.value) {
    ElMessage.warning("当前没有可用的用户位置，仅展示地点");
    return;
  }

  const origin = `${userLngLat.value[0]},${userLngLat.value[1]}`;
  const destination = item.location;

  try {
    const res = await drivingRouteApi({
      origin,
      destination,
    });

    console.log("Driving route response:", res);

    const raw = res?.data?.raw;
    const paths = raw?.route?.paths || [];
    if (!paths.length) {
      ElMessage.warning("未获取到路线");
      return;
    }

    const bestPath = paths[0];
    const steps = bestPath.steps || [];

    const polylinePath = [];
    steps.forEach((step) => {
      if (step.polyline) {
        step.polyline.split(";").forEach((point) => {
          const [lng, lat] = point.split(",").map(Number);
          polylinePath.push([lng, lat]);
        });
      }
    });
    if (!polylinePath.length) {
      ElMessage.warning("路线坐标解析失败");
      return;
    }
    if (polylinePath.length) {
      routePolyline.value = new AMap.Polyline({
        path: polylinePath,
        strokeColor: "#F56C6C",
        strokeWeight: 6,
        strokeOpacity: 0.9,
      });
      map.value.add(routePolyline.value);
      map.value.setFitView([
        routePolyline.value,
        ...(userMarker.value ? [userMarker.value] : []),
      ]);
    }

    routeSummary.value = {
      name: item.name,
      durationText: formatDuration(bestPath.duration),
      distanceText: formatDistance(bestPath.distance),
    };
  } catch (e) {
    console.error("Driving route error:", e);
    ElMessage.error(e?.response?.data?.message || e?.message || "路线规划失败");
  }
}

onMounted(() => {
  initMap();
});
</script>

<style scoped>
.result-item {
  padding: 12px;
  border-bottom: 1px solid #eee;
  cursor: pointer;
  transition: all 0.2s;
}

.result-item:hover {
  background: #f8f8f8;
}

.result-item.active {
  border-left: 4px solid #f56c6c;
  background: #fff2f0;
}

.result-title {
  font-weight: bold;
  color: #333;
}

.result-address {
  margin-top: 4px;
  font-size: 12px;
  color: #666;
}

.route-summary {
  margin-bottom: 16px;
  padding: 12px;
  background: #fdf6ec;
  border: 1px solid #faecd8;
  border-radius: 6px;
  color: #8a5a00;
  line-height: 1.8;
}
</style>
