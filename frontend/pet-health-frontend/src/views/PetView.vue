<template>
  <AppLayout>
    <el-card>
      <template #header>
        <div
          style="
            display: flex;
            justify-content: space-between;
            align-items: center;
          "
        >
          <span>宠物档案</span>
          <el-button type="primary" @click="openAddDialog">新增宠物</el-button>
        </div>
      </template>

      <el-table :data="petList" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="名称" />
        <el-table-column prop="species" label="种类" />
        <el-table-column prop="breed" label="品种" />
        <el-table-column prop="gender" label="性别" />
        <el-table-column prop="birthDate" label="出生日期" />
        <el-table-column prop="weight" label="当前体重(公斤)" />
        <el-table-column prop="medicalHistory" label="病史" />
        <el-table-column label="操作" width="220">
          <template #default="scope">
            <el-button size="small" @click="openEditDialog(scope.row)"
              >编辑</el-button
            >
            <el-button
              size="small"
              type="danger"
              @click="handleDelete(scope.row.id)"
              >删除</el-button
            >
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog
      v-model="dialogVisible"
      :title="isEdit ? '编辑宠物' : '新增宠物'"
      width="500px"
    >
      <el-form :model="form" label-width="90px">
        <el-form-item label="名称">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="种类">
          <el-input v-model="form.species" />
        </el-form-item>
        <el-form-item label="品种">
          <el-input v-model="form.breed" />
        </el-form-item>
        <el-form-item label="性别">
          <el-input v-model="form.gender" />
        </el-form-item>
        <el-form-item label="出生日期">
          <el-date-picker
            v-model="form.birthDate"
            type="date"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="体重">
          <el-input v-model="form.weight" />
        </el-form-item>
        <el-form-item label="病史">
          <el-input v-model="form.medicalHistory" type="textarea" />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </AppLayout>
</template>

<script setup>
import { onMounted, reactive, ref } from "vue";
import { ElMessage, ElMessageBox } from "element-plus";
import AppLayout from "../components/AppLayout.vue";
import {
  addPetApi,
  deletePetApi,
  getMyPetsApi,
  updatePetApi,
} from "../api/pet";

const petList = ref([]);
const dialogVisible = ref(false);
const isEdit = ref(false);
const currentId = ref(null);

const form = reactive({
  name: "",
  species: "",
  breed: "",
  gender: "",
  birthDate: "",
  weight: "",
  medicalHistory: "",
});

function resetForm() {
  form.name = "";
  form.species = "";
  form.breed = "";
  form.gender = "";
  form.birthDate = "";
  form.weight = "";
  form.medicalHistory = "";
}

async function loadPets() {
  const res = await getMyPetsApi();
  if (res.code === 200) {
    petList.value = res.data || [];
  }
}

function openAddDialog() {
  resetForm();
  isEdit.value = false;
  currentId.value = null;
  dialogVisible.value = true;
}

function openEditDialog(row) {
  isEdit.value = true;
  currentId.value = row.id;
  form.name = row.name;
  form.species = row.species;
  form.breed = row.breed;
  form.gender = row.gender;
  form.birthDate = row.birthDate;
  form.weight = row.weight;
  form.medicalHistory = row.medicalHistory;
  dialogVisible.value = true;
}

async function handleSubmit() {
  try {
    let res;

    if (isEdit.value) {
      res = await updatePetApi(currentId.value, form);
      if (res.code === 200) {
        ElMessage.success("修改成功");
      } else {
        ElMessage.error(res.message || "修改失败");
        return;
      }
    } else {
      res = await addPetApi(form);
      if (res.code === 200) {
        ElMessage.success("新增成功");
      } else {
        ElMessage.error(res.message || "新增失败");
        return;
      }
    }

    dialogVisible.value = false;
    await loadPets();
  } catch (error) {
    ElMessage.error(error?.response?.data?.message || "操作失败");
  }
}

async function handleDelete(id) {
  try {
    await ElMessageBox.confirm("确认删除该宠物吗？", "提示", {
      type: "warning",
    });
    await deletePetApi(id);
    ElMessage.success("删除成功");
    loadPets();
  } catch {}
}

onMounted(() => {
  loadPets();
});
</script>
