<template>
  <AppLayout>
    <el-card>
      <template #header>
        <span>健康记录</span>
      </template>

      <div style="margin-bottom: 20px">
        <el-select
          v-model="selectedPetId"
          placeholder="请选择宠物"
          style="width: 220px"
          @change="loadOverview"
        >
          <el-option
            v-for="item in petList"
            :key="item.id"
            :label="item.name"
            :value="item.id"
          />
        </el-select>
      </div>

      <div v-if="selectedPetId">
        <el-row :gutter="20">
          <el-col :span="8">
            <el-card>
              <div
                style="
                  display: flex;
                  justify-content: space-between;
                  align-items: center;
                "
              >
                <h3>体重记录</h3>
                <el-button type="primary" size="small" @click="openAddWeight"
                  >新增体重</el-button
                >
              </div>
              <el-table
                :data="overview.weightRecords || []"
                size="small"
                style="margin-top: 12px"
              >
                <el-table-column prop="recordDate" label="日期" />
                <el-table-column prop="weight" label="体重" />
                <el-table-column prop="remark" label="备注" />
                <el-table-column label="操作" width="140">
                  <template #default="scope">
                    <el-button size="small" @click="openEditWeight(scope.row)"
                      >编辑</el-button
                    >
                    <el-button
                      size="small"
                      type="danger"
                      @click="handleDeleteWeight(scope.row.id)"
                      >删除</el-button
                    >
                  </template>
                </el-table-column>
              </el-table>
            </el-card>
          </el-col>

          <el-col :span="8">
            <el-card>
              <div
                style="
                  display: flex;
                  justify-content: space-between;
                  align-items: center;
                "
              >
                <h3>疫苗记录</h3>
                <el-button type="success" size="small" @click="openAddVaccine"
                  >新增疫苗</el-button
                >
              </div>
              <el-table
                :data="overview.vaccineRecords || []"
                size="small"
                style="margin-top: 12px"
              >
                <el-table-column prop="vaccineName" label="疫苗" />
                <el-table-column prop="recordDate" label="接种日期" />
                <el-table-column prop="nextDate" label="下次日期" />
                <el-table-column label="操作" width="140">
                  <template #default="scope">
                    <el-button size="small" @click="openEditVaccine(scope.row)"
                      >编辑</el-button
                    >
                    <el-button
                      size="small"
                      type="danger"
                      @click="handleDeleteVaccine(scope.row.id)"
                      >删除</el-button
                    >
                  </template>
                </el-table-column>
              </el-table>
            </el-card>
          </el-col>

          <el-col :span="8">
            <el-card>
              <div
                style="
                  display: flex;
                  justify-content: space-between;
                  align-items: center;
                "
              >
                <h3>驱虫记录</h3>
                <el-button type="warning" size="small" @click="openAddDeworm"
                  >新增驱虫</el-button
                >
              </div>
              <el-table
                :data="overview.dewormRecords || []"
                size="small"
                style="margin-top: 12px"
              >
                <el-table-column prop="dewormType" label="驱虫类型" />
                <el-table-column prop="recordDate" label="驱虫日期" />
                <el-table-column prop="nextDate" label="下次日期" />
                <el-table-column label="操作" width="140">
                  <template #default="scope">
                    <el-button size="small" @click="openEditDeworm(scope.row)"
                      >编辑</el-button
                    >
                    <el-button
                      size="small"
                      type="danger"
                      @click="handleDeleteDeworm(scope.row.id)"
                      >删除</el-button
                    >
                  </template>
                </el-table-column>
              </el-table>
            </el-card>
          </el-col>
        </el-row>
      </div>
    </el-card>

    <el-dialog
      v-model="weightDialog"
      :title="isEditWeight ? '编辑体重' : '新增体重'"
    >
      <el-form :model="weightForm" label-width="90px">
        <el-form-item label="日期">
          <el-date-picker
            v-model="weightForm.recordDate"
            type="date"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="体重">
          <el-input v-model="weightForm.weight" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="weightForm.remark" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="weightDialog = false">取消</el-button>
        <el-button type="primary" @click="submitWeight">确定</el-button>
      </template>
    </el-dialog>

    <el-dialog
      v-model="vaccineDialog"
      :title="isEditVaccine ? '编辑疫苗' : '新增疫苗'"
    >
      <el-form :model="vaccineForm" label-width="90px">
        <el-form-item label="疫苗名称">
          <el-input v-model="vaccineForm.vaccineName" />
        </el-form-item>
        <el-form-item label="接种日期">
          <el-date-picker
            v-model="vaccineForm.recordDate"
            type="date"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="下次日期">
          <el-date-picker
            v-model="vaccineForm.nextDate"
            type="date"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="vaccineForm.remark" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="vaccineDialog = false">取消</el-button>
        <el-button type="success" @click="submitVaccine">确定</el-button>
      </template>
    </el-dialog>

    <el-dialog
      v-model="dewormDialog"
      :title="isEditDeworm ? '编辑驱虫' : '新增驱虫'"
    >
      <el-form :model="dewormForm" label-width="90px">
        <el-form-item label="驱虫类型">
          <el-input v-model="dewormForm.dewormType" />
        </el-form-item>
        <el-form-item label="驱虫日期">
          <el-date-picker
            v-model="dewormForm.recordDate"
            type="date"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="下次日期">
          <el-date-picker
            v-model="dewormForm.nextDate"
            type="date"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="dewormForm.remark" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dewormDialog = false">取消</el-button>
        <el-button type="warning" @click="submitDeworm">确定</el-button>
      </template>
    </el-dialog>
  </AppLayout>
</template>

<script setup>
import { onMounted, reactive, ref } from "vue";
import { ElMessage, ElMessageBox } from "element-plus";
import AppLayout from "../components/AppLayout.vue";
import { getMyPetsApi } from "../api/pet";
import {
  addDewormApi,
  addVaccineApi,
  addWeightApi,
  deleteDewormApi,
  deleteVaccineApi,
  deleteWeightApi,
  getHealthOverviewApi,
  updateDewormApi,
  updateVaccineApi,
  updateWeightApi,
} from "../api/health";

const petList = ref([]);
const selectedPetId = ref(null);
const overview = ref({});

const weightDialog = ref(false);
const vaccineDialog = ref(false);
const dewormDialog = ref(false);

const isEditWeight = ref(false);
const isEditVaccine = ref(false);
const isEditDeworm = ref(false);

const editingWeightId = ref(null);
const editingVaccineId = ref(null);
const editingDewormId = ref(null);

const weightForm = reactive({
  recordDate: "",
  weight: "",
  remark: "",
});

const vaccineForm = reactive({
  vaccineName: "",
  recordDate: "",
  nextDate: "",
  remark: "",
});

const dewormForm = reactive({
  dewormType: "",
  recordDate: "",
  nextDate: "",
  remark: "",
});

function resetWeightForm() {
  weightForm.recordDate = "";
  weightForm.weight = "";
  weightForm.remark = "";
  editingWeightId.value = null;
  isEditWeight.value = false;
}

function resetVaccineForm() {
  vaccineForm.vaccineName = "";
  vaccineForm.recordDate = "";
  vaccineForm.nextDate = "";
  vaccineForm.remark = "";
  editingVaccineId.value = null;
  isEditVaccine.value = false;
}

function resetDewormForm() {
  dewormForm.dewormType = "";
  dewormForm.recordDate = "";
  dewormForm.nextDate = "";
  dewormForm.remark = "";
  editingDewormId.value = null;
  isEditDeworm.value = false;
}

async function loadPets() {
  const res = await getMyPetsApi();
  if (res.code === 200) {
    petList.value = res.data || [];
    if (petList.value.length > 0) {
      if (!selectedPetId.value) {
        selectedPetId.value = petList.value[0].id;
      }
      await loadOverview();
    }
  }
}

async function loadOverview() {
  if (!selectedPetId.value) return;
  const res = await getHealthOverviewApi(selectedPetId.value);
  if (res.code === 200) {
    overview.value = res.data || {};
  } else {
    ElMessage.error(res.message || "获取健康记录失败");
  }
}

function openAddWeight() {
  resetWeightForm();
  weightDialog.value = true;
}

function openEditWeight(row) {
  isEditWeight.value = true;
  editingWeightId.value = row.id;
  weightForm.recordDate = row.recordDate;
  weightForm.weight = row.weight;
  weightForm.remark = row.remark;
  weightDialog.value = true;
}

function openAddVaccine() {
  resetVaccineForm();
  vaccineDialog.value = true;
}

function openEditVaccine(row) {
  isEditVaccine.value = true;
  editingVaccineId.value = row.id;
  vaccineForm.vaccineName = row.vaccineName;
  vaccineForm.recordDate = row.recordDate;
  vaccineForm.nextDate = row.nextDate;
  vaccineForm.remark = row.remark;
  vaccineDialog.value = true;
}

function openAddDeworm() {
  resetDewormForm();
  dewormDialog.value = true;
}

function openEditDeworm(row) {
  isEditDeworm.value = true;
  editingDewormId.value = row.id;
  dewormForm.dewormType = row.dewormType;
  dewormForm.recordDate = row.recordDate;
  dewormForm.nextDate = row.nextDate;
  dewormForm.remark = row.remark;
  dewormDialog.value = true;
}

async function submitWeight() {
  const payload = {
    petId: selectedPetId.value,
    ...weightForm,
  };

  let res;
  if (isEditWeight.value) {
    res = await updateWeightApi(editingWeightId.value, payload);
  } else {
    res = await addWeightApi(payload);
  }

  if (res.code === 200) {
    ElMessage.success(isEditWeight.value ? "修改体重成功" : "新增体重成功");
    weightDialog.value = false;
    resetWeightForm();
    await loadOverview();
    await loadPets();
  } else {
    ElMessage.error(res.message || "操作失败");
  }
}

async function submitVaccine() {
  const payload = {
    petId: selectedPetId.value,
    ...vaccineForm,
  };

  let res;
  if (isEditVaccine.value) {
    res = await updateVaccineApi(editingVaccineId.value, payload);
  } else {
    res = await addVaccineApi(payload);
  }

  if (res.code === 200) {
    ElMessage.success(isEditVaccine.value ? "修改疫苗成功" : "新增疫苗成功");
    vaccineDialog.value = false;
    resetVaccineForm();
    await loadOverview();
  } else {
    ElMessage.error(res.message || "操作失败");
  }
}

async function submitDeworm() {
  const payload = {
    petId: selectedPetId.value,
    ...dewormForm,
  };

  let res;
  if (isEditDeworm.value) {
    res = await updateDewormApi(editingDewormId.value, payload);
  } else {
    res = await addDewormApi(payload);
  }

  if (res.code === 200) {
    ElMessage.success(isEditDeworm.value ? "修改驱虫成功" : "新增驱虫成功");
    dewormDialog.value = false;
    resetDewormForm();
    await loadOverview();
  } else {
    ElMessage.error(res.message || "操作失败");
  }
}

async function handleDeleteWeight(id) {
  try {
    await ElMessageBox.confirm("确认删除该体重记录吗？", "提示", {
      type: "warning",
    });
    const res = await deleteWeightApi(id);
    if (res.code === 200) {
      ElMessage.success("删除体重成功");
      await loadOverview();
      await loadPets();
    } else {
      ElMessage.error(res.message || "删除失败");
    }
  } catch {}
}

async function handleDeleteVaccine(id) {
  try {
    await ElMessageBox.confirm("确认删除该疫苗记录吗？", "提示", {
      type: "warning",
    });
    const res = await deleteVaccineApi(id);
    if (res.code === 200) {
      ElMessage.success("删除疫苗成功");
      await loadOverview();
    } else {
      ElMessage.error(res.message || "删除失败");
    }
  } catch {}
}

async function handleDeleteDeworm(id) {
  try {
    await ElMessageBox.confirm("确认删除该驱虫记录吗？", "提示", {
      type: "warning",
    });
    const res = await deleteDewormApi(id);
    if (res.code === 200) {
      ElMessage.success("删除驱虫成功");
      await loadOverview();
    } else {
      ElMessage.error(res.message || "删除失败");
    }
  } catch {}
}

onMounted(() => {
  loadPets();
});
</script>
