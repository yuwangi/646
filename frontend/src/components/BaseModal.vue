<template>
  <div v-if="visible" class="fixed inset-0 z-50 flex items-center justify-center bg-black bg-opacity-50 transition-opacity">
    <div class="bg-white rounded-lg shadow-xl w-96 transform transition-all p-6">
      <div class="mb-4">
        <h3 class="text-lg font-bold text-gray-900">{{ title }}</h3>
      </div>
      <div class="mb-6 text-gray-600">
        {{ message }}
      </div>
      <div class="flex justify-end space-x-2">
        <button 
          v-if="showCancel" 
          @click="close" 
          class="px-4 py-2 border border-gray-300 rounded hover:bg-gray-100 transition-colors"
        >
          取消
        </button>
        <button 
          @click="confirm" 
          class="px-4 py-2 bg-primary text-white rounded hover:bg-opacity-90 transition-colors shadow-md"
        >
          确定
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { defineProps, defineEmits } from 'vue';

const props = defineProps({
  visible: Boolean,
  title: {
    type: String,
    default: '提示'
  },
  message: String,
  showCancel: {
    type: Boolean,
    default: false
  }
});

const emits = defineEmits(['update:visible', 'confirm']);

const close = () => {
  emits('update:visible', false);
};

const confirm = () => {
  emits('confirm');
  close();
};
</script>
