<template>
  <AppLayout>
    <div class="dashboard-page">
      <el-row :gutter="20" class="card-row">
        <el-col :span="4">
          <el-card class="stat-card">
            <div class="stat-title">宠物总数</div>
            <div class="stat-value">{{ cards.petCount || 0 }}</div>
          </el-card>
        </el-col>

        <el-col :span="4">
          <el-card class="stat-card">
            <div class="stat-title">未读提醒</div>
            <div class="stat-value">{{ cards.unreadAlertCount || 0 }}</div>
          </el-card>
        </el-col>

        <el-col :span="4">
          <el-card class="stat-card">
            <div class="stat-title">AI问诊次数</div>
            <div class="stat-value">{{ cards.aiConsultCount || 0 }}</div>
          </el-card>
        </el-col>

        <el-col :span="4">
          <el-card class="stat-card">
            <div class="stat-title">体重记录数</div>
            <div class="stat-value">{{ cards.weightCount || 0 }}</div>
          </el-card>
        </el-col>

        <el-col :span="4">
          <el-card class="stat-card">
            <div class="stat-title">疫苗记录数</div>
            <div class="stat-value">{{ cards.vaccineCount || 0 }}</div>
          </el-card>
        </el-col>

        <el-col :span="4">
          <el-card class="stat-card">
            <div class="stat-title">驱虫记录数</div>
            <div class="stat-value">{{ cards.dewormCount || 0 }}</div>
          </el-card>
        </el-col>
      </el-row>

      <el-row :gutter="20" class="chart-row">
        <el-col :span="12">
          <el-card>
            <template #header>
              <span>每只宠物最新体重</span>
            </template>
            <v-chart class="chart" :option="weightOption" autoresize />
          </el-card>
        </el-col>

        <el-col :span="12">
          <el-card>
            <template #header>
              <span>宠物健康记录分布</span>
            </template>
            <v-chart class="chart" :option="healthOption" autoresize />
          </el-card>
        </el-col>
      </el-row>

      <el-row :gutter="20" class="chart-row">
        <el-col :span="24">
          <el-card>
            <template #header>
              <span>最近7天 AI 问诊趋势</span>
            </template>
            <v-chart class="chart-wide" :option="aiTrendOption" autoresize />
          </el-card>
        </el-col>
      </el-row>
    </div>
  </AppLayout>
</template>

<script setup>
import { computed, onMounted, ref } from "vue";
import { ElMessage } from "element-plus";
import AppLayout from "../components/AppLayout.vue";
import { getDashboardSummaryApi } from "../api/dashboard";

import { use } from "echarts/core";
import { CanvasRenderer } from "echarts/renderers";
import { BarChart, LineChart } from "echarts/charts";
import {
  GridComponent,
  TooltipComponent,
  LegendComponent,
  TitleComponent,
} from "echarts/components";
import VChart from "vue-echarts";

use([
  CanvasRenderer,
  BarChart,
  LineChart,
  GridComponent,
  TooltipComponent,
  LegendComponent,
  TitleComponent,
]);

const cards = ref({});
const latestWeightChart = ref({
  petNames: [],
  weights: [],
});
const healthDistributionChart = ref({
  petNames: [],
  weightCounts: [],
  vaccineCounts: [],
  dewormCounts: [],
});
const aiTrendChart = ref({
  dates: [],
  counts: [],
});

async function loadDashboard() {
  try {
    const res = await getDashboardSummaryApi();
    if (res.code === 200) {
      cards.value = res.data.cards || {};
      latestWeightChart.value = res.data.latestWeightChart || {
        petNames: [],
        weights: [],
      };
      healthDistributionChart.value = res.data.healthDistributionChart || {
        petNames: [],
        weightCounts: [],
        vaccineCounts: [],
        dewormCounts: [],
      };
      aiTrendChart.value = res.data.aiTrendChart || { dates: [], counts: [] };
    } else {
      ElMessage.error(res.message || "获取统计数据失败");
    }
  } catch (e) {
    ElMessage.error(
      e?.response?.data?.message || e?.message || "获取统计数据失败",
    );
  }
}

const weightOption = computed(() => ({
  tooltip: { trigger: "axis" },
  xAxis: {
    type: "category",
    data: latestWeightChart.value.petNames,
  },
  yAxis: {
    type: "value",
    name: "kg",
  },
  series: [
    {
      name: "最新体重",
      type: "bar",
      data: latestWeightChart.value.weights,
    },
  ],
}));

const healthOption = computed(() => ({
  tooltip: { trigger: "axis" },
  legend: {
    data: ["体重记录", "疫苗记录", "驱虫记录"],
  },
  xAxis: {
    type: "category",
    data: healthDistributionChart.value.petNames,
  },
  yAxis: {
    type: "value",
  },
  series: [
    {
      name: "体重记录",
      type: "bar",
      data: healthDistributionChart.value.weightCounts,
    },
    {
      name: "疫苗记录",
      type: "bar",
      data: healthDistributionChart.value.vaccineCounts,
    },
    {
      name: "驱虫记录",
      type: "bar",
      data: healthDistributionChart.value.dewormCounts,
    },
  ],
}));

const aiTrendOption = computed(() => ({
  tooltip: { trigger: "axis" },
  xAxis: {
    type: "category",
    data: aiTrendChart.value.dates,
  },
  yAxis: {
    type: "value",
  },
  series: [
    {
      name: "AI问诊次数",
      type: "line",
      smooth: true,
      data: aiTrendChart.value.counts,
    },
  ],
}));

onMounted(() => {
  loadDashboard();
});
</script>

<style scoped>
.dashboard-page {
  padding: 4px;
}

.card-row {
  margin-bottom: 20px;
}

.chart-row {
  margin-bottom: 20px;
}

.stat-card {
  text-align: center;
}

.stat-title {
  font-size: 14px;
  color: #666;
  margin-bottom: 12px;
}

.stat-value {
  font-size: 30px;
  font-weight: bold;
  color: #303133;
}

.chart {
  height: 360px;
}

.chart-wide {
  height: 420px;
}
</style>
