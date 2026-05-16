<template>
  <div>
    <NavBar />
    <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
      
      <div class="flex flex-col items-center justify-center py-12">
         <div class="bg-white rounded-2xl shadow-xl p-10 w-full max-w-lg text-center transform transition-all hover:scale-105 duration-300 border-t-4 border-indigo-500">
            <h2 class="text-3xl font-extrabold text-gray-800 mb-8">签到打卡</h2>
            <div class="mb-6 relative">
              <input 
                v-model="checkinCode" 
                type="text" 
                maxlength="6"
                class="w-full text-center text-4xl tracking-widest font-mono border-2 border-gray-300 rounded-lg py-4 focus:outline-none focus:border-indigo-500 transition-colors uppercase"
                placeholder="******"
              />
              <p class="text-gray-400 text-sm mt-2">请输入6位数字签到码</p>
            </div>
            
            <button 
              @click="handleCheckin"
              class="w-full bg-gradient-to-r from-indigo-600 to-purple-600 text-white font-bold py-4 rounded-lg shadow-lg hover:shadow-xl transform transition-all active:scale-95 text-lg"
              :disabled="loading"
            >
              {{ loading ? '签到中...' : '立即签到' }}
            </button>
         </div>
      </div>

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
import NavBar from '../components/NavBar.vue';
import BaseModal from '../components/BaseModal.vue';
import request from '../api/request';

const checkinCode = ref('');
const loading = ref(false);
const showModal = ref(false);
const modalTitle = ref('');
const modalMessage = ref('');

const handleCheckin = async () => {
  if (!checkinCode.value || checkinCode.value.length !== 6) {
    modalTitle.value = '提示';
    modalMessage.value = '请输入正确的6位签到码';
    showModal.value = true;
    return;
  }

  loading.value = true;
  try {
    await request.post('/checkin/attend', {
      code: checkinCode.value
    });
    modalTitle.value = '签到成功';
    modalMessage.value = '您已成功完成本次签到！';
    showModal.value = true;
    checkinCode.value = '';
  } catch (e) {
    modalTitle.value = '签到失败';
    modalMessage.value = e.response?.data?.error || '签到码无效或已失效';
    showModal.value = true;
  } finally {
    loading.value = false;
  }
};
</script>
