import { createRouter, createWebHistory } from "vue-router";
import LoginView from "../views/LoginView.vue";
import PetView from "../views/PetView.vue";
import HealthView from "../views/HealthView.vue";
import AlertView from "../views/AlertView.vue";
import AiConsultView from "../views/AiConsultView.vue";
import NearbyView from "../views/NearbyView.vue";
import ProfileView from "../views/ProfileView.vue";
import { getToken } from "../utils/auth";

const routes = [
  { path: "/", redirect: "/profile" },
  { path: "/login", component: LoginView },
  { path: "/pets", component: PetView },
  { path: "/health", component: HealthView },
  { path: "/alerts", component: AlertView },
  { path: "/ai", component: AiConsultView },
  { path: "/nearby", component: NearbyView },
  { path: "/profile", component: ProfileView },
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

router.beforeEach((to, from, next) => {
  if (to.path === "/login") {
    next();
    return;
  }
  const token = getToken();
  if (!token) {
    next("/login");
    return;
  }
  next();
});

export default router;
