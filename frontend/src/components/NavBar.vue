<template>
  <nav class="bg-white shadow-md mb-8">
    <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
      <div class="flex justify-between h-16">
        <div class="flex items-center">
          <span class="text-2xl font-bold text-indigo-600">智能签到</span>
        </div>
        <div class="flex items-center space-x-4">
          <span class="text-gray-700">欢迎, {{ username }} ({{ roleText }})</span>
          <button 
            @click="logout" 
            class="text-red-500 hover:text-red-700 font-medium transition-colors"
          >
            退出
          </button>
        </div>
      </div>
    </div>
  </nav>
</template>

<script setup>
import { computed } from 'vue';
import { useRouter } from 'vue-router';

const router = useRouter();
const user = JSON.parse(localStorage.getItem('user') || '{}');
const username = user.username || 'User';

const roleText = computed(() => {
  return user.role === 'ADMIN' ? '管理员' : '学生';
});

const logout = () => {
  localStorage.removeItem('token');
  localStorage.removeItem('user');
  router.push('/login');
};
</script>
