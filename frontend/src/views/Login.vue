<template>
  <div class="min-h-screen flex items-center justify-center bg-gradient-to-br from-indigo-100 to-purple-100">
    <div class="bg-white p-8 rounded-2xl shadow-2xl w-full max-w-md transform transition-all hover:scale-105 duration-300">
      <h2 class="text-3xl font-extrabold text-center mb-8 text-indigo-600 tracking-wide">
        智能签到系统
      </h2>
      <form @submit.prevent="handleLogin" class="space-y-6">
        <div>
          <label class="block text-gray-700 font-medium mb-2">用户名</label>
          <input 
            v-model="username" 
            type="text" 
            required
            class="w-full px-4 py-3 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:border-transparent transition-shadow"
            placeholder="请输入用户名"
          />
        </div>
        <div>
          <label class="block text-gray-700 font-medium mb-2">密码</label>
          <input 
            v-model="password" 
            type="password" 
            required
            class="w-full px-4 py-3 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:border-transparent transition-shadow"
            placeholder="请输入密码"
          />
        </div>
        <button 
          type="submit" 
          class="w-full bg-gradient-to-r from-indigo-600 to-purple-600 text-white font-bold py-3 rounded-lg hover:shadow-lg transform transition-transform active:scale-95"
          :disabled="loading"
        >
          <span v-if="!loading">登 录</span>
          <span v-else>登录中...</span>
        </button>
      </form>
    </div>

    <BaseModal 
      v-model:visible="showModal" 
      :title="modalTitle" 
      :message="modalMessage" 
      :showCancel="false"
    />
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import request from '../api/request';
import BaseModal from '../components/BaseModal.vue';

const router = useRouter();
const username = ref('');
const password = ref('');
const loading = ref(false);

const showModal = ref(false);
const modalTitle = ref('');
const modalMessage = ref('');

const handleLogin = async () => {
  loading.value = true;
  try {
    const res = await request.post('/auth/login', {
      username: username.value,
      password: password.value
    });
    
    // Save token
    localStorage.setItem('token', res.token);
    localStorage.setItem('user', JSON.stringify({ username: res.username, role: res.role }));

    // Redirect
    if (res.role === 'ADMIN') {
      router.push('/admin');
    } else {
      router.push('/student');
    }
  } catch (error) {
    console.error(error);
    modalTitle.value = '登录失败';
    modalMessage.value = error.response?.data?.error || '用户名或密码错误';
    showModal.value = true;
  } finally {
    loading.value = false;
  }
};
</script>
