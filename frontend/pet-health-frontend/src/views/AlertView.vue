<template>
  <AppLayout>
    <el-card>
      <template #header>
        <span>提醒列表</span>
      </template>

      <el-table :data="alertList" border>
        <el-table-column prop="title" label="标题" width="160" />
        <el-table-column prop="content" label="内容" />
        <el-table-column prop="relatedDate" label="相关日期" width="140" />
        <el-table-column prop="isRead" label="状态" width="100">
          <template #default="scope">
            <el-tag :type="scope.row.isRead === 1 ? 'success' : 'danger'">
              {{ scope.row.isRead === 1 ? "已读" : "未读" }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120">
          <template #default="scope">
            <el-button
              v-if="scope.row.isRead === 0"
              type="primary"
              size="small"
              @click="handleRead(scope.row.id)"
            >
              标记已读
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </AppLayout>
</template>

<script setup>
import { onMounted, ref } from "vue";
import { ElMessage } from "element-plus";
import AppLayout from "../components/AppLayout.vue";
import { getMyAlertsApi, markReadApi } from "../api/alert";

const alertList = ref([]);

async function loadAlerts() {
  const res = await getMyAlertsApi();
  if (res.code === 200) {
    alertList.value = res.data || [];
  }
}

async function handleRead(id) {
  await markReadApi(id);
  ElMessage.success("标记成功");
  loadAlerts();
}

onMounted(() => {
  loadAlerts();
});
</script>
