<template>
  <AppLayout>
    <el-row :gutter="20">
      <el-col :span="10">
        <el-card>
          <template #header>
            <span>AI 问诊</span>
          </template>

          <el-form :model="form" label-width="90px">
            <el-form-item label="选择宠物">
              <el-select
                v-model="form.petId"
                placeholder="请选择宠物"
                style="width: 100%"
              >
                <el-option
                  v-for="item in petList"
                  :key="item.id"
                  :label="item.name"
                  :value="item.id"
                />
              </el-select>
            </el-form-item>

            <el-form-item label="症状描述">
              <el-input
                v-model="form.symptomText"
                type="textarea"
                :rows="8"
                placeholder="请输入宠物当前症状，例如：食欲下降、精神不振、轻微腹泻两天"
              />
            </el-form-item>

            <el-form-item>
              <el-button
                type="primary"
                @click="handleConsult"
                :loading="loading"
              >
                开始问诊
              </el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </el-col>

      <el-col :span="14">
        <el-card>
          <template #header>
            <span>AI 回复</span>
          </template>

          <div
            v-if="currentReply"
            style="white-space: pre-wrap; line-height: 1.8"
          >
            {{ currentReply }}
          </div>
          <el-empty v-else description="暂未生成问诊建议" />
        </el-card>

        <el-card style="margin-top: 20px">
          <template #header>
            <span>历史问诊记录</span>
          </template>

          <el-table :data="historyList" border>
            <el-table-column prop="petName" label="宠物" width="100" />
            <el-table-column prop="symptomText" label="症状描述" />
            <el-table-column prop="aiResponse" label="AI建议" />
            <el-table-column prop="createTime" label="时间" width="180" />
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </AppLayout>
</template>

<script setup>
import { onMounted, reactive, ref } from "vue";
import { ElMessage } from "element-plus";
import AppLayout from "../components/AppLayout.vue";
import { getMyPetsApi } from "../api/pet";
import { aiConsultApi, aiHistoryApi } from "../api/ai";

const petList = ref([]);
const historyList = ref([]);
const currentReply = ref("");
const loading = ref(false);

const form = reactive({
  petId: null,
  symptomText: "",
});

async function loadPets() {
  const res = await getMyPetsApi();
  if (res.code === 200) {
    petList.value = res.data || [];
    if (petList.value.length > 0 && !form.petId) {
      form.petId = petList.value[0].id;
    }
  }
}

async function loadHistory() {
  const res = await aiHistoryApi();
  if (res.code === 200) {
    historyList.value = res.data || [];
  }
}

async function handleConsult() {
  if (!form.petId) {
    ElMessage.warning("请先选择宠物");
    return;
  }
  if (!form.symptomText) {
    ElMessage.warning("请输入症状描述");
    return;
  }

  loading.value = true;
  try {
    const res = await aiConsultApi(form);
    console.log("AI consult response:", res);

    if (res.code === 200) {
      currentReply.value = res.data.aiResponse;
      ElMessage.success("AI 问诊完成");
      form.symptomText = "";
      await loadHistory();
    } else {
      ElMessage.error(res.message || "问诊失败");
    }
  } catch (e) {
    console.error("AI consult error:", e);
    ElMessage.error(e?.response?.data?.message || e?.message || "问诊失败");
  } finally {
    loading.value = false;
  }
}

onMounted(() => {
  loadPets();
  loadHistory();
});
</script>
