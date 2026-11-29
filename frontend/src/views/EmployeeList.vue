<template>
  <div>
    <ul>
      <li v-for="e in employees" :key="e.id"> {{e.firstName}}</li>
    </ul>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getAllEmployees } from '@/services/employeeService.js'

const employees = ref([])
const error = ref(null)

onMounted(async () => {
  try {
    employees.value = await getAllEmployees()
  } catch (e) {
    error.value = e.message
  }
})
</script>

<style lang="scss" scoped>

</style>
