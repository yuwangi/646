import { createRouter, createWebHistory } from 'vue-router';
import Login from '../views/Login.vue';

const routes = [
  {
    path: '/',
    redirect: '/login'
  },
  {
    path: '/login',
    name: 'Login',
    component: Login
  },
  {
    path: '/admin',
    name: 'AdminDashboard',
    component: () => import('../views/AdminDashboard.vue'),
    meta: { requiresAuth: true, role: 'ADMIN' }
  },
  {
    path: '/student',
    name: 'StudentDashboard',
    component: () => import('../views/StudentDashboard.vue'),
    meta: { requiresAuth: true, role: 'STUDENT' }
  }
];

const router = createRouter({
  history: createWebHistory(),
  routes
});

// Guard
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token');
  const user = JSON.parse(localStorage.getItem('user') || '{}');

  if (to.meta.requiresAuth) {
    if (!token) {
      next('/login');
    } else {
      if (to.meta.role && user.role !== to.meta.role) {
        // Redirect to correct dashboard if trying to access wrong one
        if (user.role === 'ADMIN') next('/admin');
        else next('/student');
      } else {
        next();
      }
    }
  } else {
    // If logged in and going to login page, redirect
    if (to.path === '/login' && token) {
      if (user.role === 'ADMIN') next('/admin');
      else next('/student');
    } else {
      next();
    }
  }
});

export default router;
