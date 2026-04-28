<template>
  <div class="login-page">
    <el-card class="login-card">
      <h2 style="text-align: center; margin-bottom: 24px">宠物健康平台登录</h2>

      <el-form :model="loginForm" label-width="80px">
        <el-form-item label="用户名">
          <el-input v-model="loginForm.username" placeholder="请输入用户名" />
        </el-form-item>

        <el-form-item label="密码">
          <el-input
            v-model="loginForm.password"
            type="password"
            placeholder="请输入密码"
            show-password
          />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" style="width: 100%" @click="handleLogin">
            登录
          </el-button>
        </el-form-item>
      </el-form>

      <div class="register-entry">
        <span>还没有账号？</span>
        <el-button link type="primary" @click="openRegisterDialog"
          >立即注册</el-button
        >
      </div>
    </el-card>

    <el-dialog v-model="registerDialogVisible" title="新用户注册" width="500px">
      <el-form :model="registerForm" label-width="90px">
        <el-form-item label="用户名">
          <el-input
            v-model="registerForm.username"
            placeholder="请输入用户名"
          />
        </el-form-item>

        <el-form-item label="密码">
          <el-input
            v-model="registerForm.password"
            type="password"
            show-password
            placeholder="请输入密码"
          />
        </el-form-item>

        <el-form-item label="昵称">
          <el-input v-model="registerForm.nickname" placeholder="请输入昵称" />
        </el-form-item>

        <el-form-item label="手机号">
          <el-input v-model="registerForm.phone" placeholder="请输入手机号" />
        </el-form-item>

        <el-form-item label="邮箱">
          <el-input v-model="registerForm.email" placeholder="请输入邮箱" />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="registerDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleRegister">注册</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { reactive, ref } from "vue";
import { ElMessage } from "element-plus";
import { useRouter } from "vue-router";
import { loginApi, registerApi } from "../api/auth";
import { setToken } from "../utils/auth";

const router = useRouter();

const registerDialogVisible = ref(false);

const loginForm = reactive({
  username: "",
  password: "",
});

const registerForm = reactive({
  username: "",
  password: "",
  nickname: "",
  phone: "",
  email: "",
});

function resetRegisterForm() {
  registerForm.username = "";
  registerForm.password = "";
  registerForm.nickname = "";
  registerForm.phone = "";
  registerForm.email = "";
}

function openRegisterDialog() {
  resetRegisterForm();
  registerDialogVisible.value = true;
}

async function handleLogin() {
  try {
    const res = await loginApi(loginForm);
    if (res.code === 200) {
      setToken(res.data.token);
      ElMessage.success("登录成功");
      router.push("/profile");
    } else {
      ElMessage.error(res.message || "登录失败");
    }
  } catch (error) {
    ElMessage.error(error?.response?.data?.message || "登录失败");
  }
}

async function handleRegister() {
  try {
    const res = await registerApi(registerForm);
    if (res.code === 200) {
      ElMessage.success("注册成功，请登录");
      registerDialogVisible.value = false;

      // 自动把用户名密码带回登录框，方便直接登录
      loginForm.username = registerForm.username;
      loginForm.password = registerForm.password;
    } else {
      ElMessage.error(res.message || "注册失败");
    }
  } catch (error) {
    ElMessage.error(error?.response?.data?.message || "注册失败");
  }
}
</script>

<style scoped>
.login-page {
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background: linear-gradient(135deg, #dbeafe, #f0f9ff);
}

.login-card {
  width: 420px;
}

.register-entry {
  margin-top: 8px;
  text-align: center;
  color: #666;
}
</style>
