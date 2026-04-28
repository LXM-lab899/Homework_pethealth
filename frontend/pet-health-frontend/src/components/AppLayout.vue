<template>
  <el-container style="height: 100vh">
    <el-aside width="220px" style="background: #304156; color: #fff">
      <div
        style="
          padding: 20px;
          font-size: 20px;
          font-weight: bold;
          text-align: center;
        "
      >
        宠物健康平台
      </div>

      <el-menu
        :default-active="route.path"
        router
        background-color="#304156"
        text-color="#fff"
        active-text-color="#ffd04b"
      >
        <el-menu-item index="/profile">个人中心</el-menu-item>
        <el-menu-item index="/pets">宠物档案</el-menu-item>
        <el-menu-item index="/health">健康记录</el-menu-item>
        <el-menu-item index="/alerts">提醒列表</el-menu-item>
        <el-menu-item index="/ai">AI问诊</el-menu-item>
        <el-menu-item index="/nearby">周边服务</el-menu-item>
      </el-menu>
    </el-aside>

    <el-container>
      <el-header
        style="
          display: flex;
          justify-content: flex-end;
          align-items: center;
          border-bottom: 1px solid #eee;
        "
      >
        <el-button type="danger" plain @click="logout">退出登录</el-button>
      </el-header>
      <el-main style="background: #f5f7fa">
        <slot />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { useRoute, useRouter } from "vue-router";
import { removeToken } from "../utils/auth";

const route = useRoute();
const router = useRouter();

function logout() {
  removeToken();
  router.push("/login");
}
</script>
