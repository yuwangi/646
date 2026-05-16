<template>
  <div>
    <NavBar />
    <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
      
      <!-- Stats Cards -->
      <div class="grid grid-cols-1 md:grid-cols-3 gap-6 mb-8">
        <div class="bg-white p-6 rounded-xl shadow-lg border-l-4 border-indigo-500 hover:shadow-xl transition-shadow">
          <h3 class="text-gray-500 text-sm font-medium">总用户数</h3>
          <p class="text-3xl font-bold text-gray-800 mt-2">{{ stats.totalUsers }}</p>
        </div>
        <div class="bg-white p-6 rounded-xl shadow-lg border-l-4 border-green-500 hover:shadow-xl transition-shadow">
          <h3 class="text-gray-500 text-sm font-medium">开设课程</h3>
          <p class="text-3xl font-bold text-gray-800 mt-2">{{ stats.totalCourses }}</p>
        </div>
        <div class="bg-white p-6 rounded-xl shadow-lg border-l-4 border-purple-500 hover:shadow-xl transition-shadow">
          <h3 class="text-gray-500 text-sm font-medium">累计签到</h3>
          <p class="text-3xl font-bold text-gray-800 mt-2">{{ stats.totalCheckins }}</p>
        </div>
      </div>

      <!-- Create Session -->
      <div class="bg-white rounded-xl shadow-lg p-6 mb-8">
        <h2 class="text-xl font-bold text-gray-800 mb-6 border-b pb-2">发起签到</h2>
        <div class="flex flex-col md:flex-row gap-4 items-end">
          <div class="flex-1 w-full">
            <label class="block text-sm font-medium text-gray-700 mb-1">选择课程</label>
            <select v-model="selectedCourse" class="w-full border-gray-300 rounded-md shadow-sm focus:ring-indigo-500 focus:border-indigo-500 p-2 border">
              <option v-for="course in courses" :key="course.id" :value="course.id">{{ course.name }}</option>
            </select>
          </div>
          <div class="w-full md:w-48">
             <label class="block text-sm font-medium text-gray-700 mb-1">有效时长 (分钟)</label>
             <input type="number" v-model="duration" class="w-full border-gray-300 rounded-md shadow-sm focus:ring-indigo-500 focus:border-indigo-500 p-2 border" min="1" max="60">
          </div>
          <button 
            @click="createSession" 
            class="px-6 py-2 bg-indigo-600 text-white font-semibold rounded-md hover:bg-indigo-700 shadow-md transition-colors w-full md:w-auto"
          >
            生成签到码
          </button>
        </div>
      </div>

      <!-- Session List -->
      <div class="bg-white rounded-xl shadow-lg p-6 mb-8">
         <h2 class="text-xl font-bold text-gray-800 mb-6 border-b pb-2">历史签到</h2>
         <div class="overflow-x-auto">
           <table class="min-w-full divide-y divide-gray-200">
             <thead class="bg-gray-50">
               <tr>
                 <th class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">课程</th>
                 <th class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">签到码</th>
                 <th class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">创建时间</th>
                 <th class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">发起人</th>
               </tr>
             </thead>
             <tbody class="bg-white divide-y divide-gray-200">
               <tr v-for="session in sessions" :key="session.id" class="hover:bg-gray-50">
                 <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-gray-900">{{ session.courseName }}</td>
                 <td class="px-6 py-4 whitespace-nowrap text-sm text-indigo-600 font-bold bg-indigo-50 rounded-md inline-block my-2 px-2 py-1">{{ session.code }}</td>
                 <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-500">{{ formatTime(session.createdAt) }}</td>
                 <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-500">{{ session.creatorName }}</td>
               </tr>
             </tbody>
           </table>
         </div>
      </div>

    </div>

    <!-- Modals -->
    <BaseModal 
      v-model:visible="showModal" 
      :title="modalTitle" 
      :message="modalMessage" 
      :showCancel="false"
    />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import NavBar from '../components/NavBar.vue';
import BaseModal from '../components/BaseModal.vue';
import request from '../api/request';

const stats = ref({ totalUsers: 0, totalCourses: 0, totalCheckins: 0 });
const courses = ref([]);
const sessions = ref([]);
const selectedCourse = ref(null);
const duration = ref(10);

const showModal = ref(false);
const modalTitle = ref('');
const modalMessage = ref('');

const formatTime = (time) => {
  return new Date(time).toLocaleString('zh-CN');
};

const fetchStats = async () => {
  try {
    const res = await request.get('/stats/dashboard');
    stats.value = res;
  } catch (e) {
    console.error(e);
  }
};

const fetchCourses = async () => {
   try {
    const res = await request.get('/courses');
    courses.value = res;
    if (courses.value.length > 0) selectedCourse.value = courses.value[0].id;
  } catch (e) {
    console.error(e);
  }
};

const fetchSessions = async () => {
   try {
    const res = await request.get('/checkin/sessions');
    sessions.value = res.reverse(); // Show newest first
  } catch (e) {
    console.error(e);
  }
};

const createSession = async () => {
  if (!selectedCourse.value) return;
  try {
    const res = await request.post('/checkin/session', {
      courseId: selectedCourse.value,
      durationMinutes: duration.value
    });
    modalTitle.value = '签到创建成功';
    modalMessage.value = `签到码: ${res.code} (有效期 ${duration.value} 分钟)`;
    showModal.value = true;
    fetchSessions(); // Refresh list
    fetchStats();
  } catch (e) {
    modalTitle.value = '创建失败';
    modalMessage.value = e.response?.data?.error || 'Unknown error';
    showModal.value = true;
  }
};

onMounted(() => {
  fetchStats();
  fetchCourses();
  fetchSessions();
});
</script>
