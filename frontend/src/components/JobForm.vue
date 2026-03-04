<script setup lang="ts">
import { ref } from "vue";
import type { JobApplication, JobStatus } from "../types/types";
import { api } from "../utils/api";

const company = ref("");
const position = ref("");
const status = ref<JobStatus>("APPLIED");

const emit = defineEmits(["jobAdded"]);

async function addJob() {
  const newJob = {
    company: company.value,
    position: position.value,
    status: status.value,
  };
  const response = await api.post<JobApplication>("/jobs", newJob);
  emit("jobAdded", response.data);

  // reset
  company.value = "";
  position.value = "";
  status.value = "APPLIED";
}
</script>

<template>
  <div class="mb-4 p-2 border rounded">
    <input v-model="company" placeholder="Company" class="border p-1 mr-2" />
    <input v-model="position" placeholder="Position" class="border p-1 mr-2" />
    <select v-model="status" class="border p-1 mr-2">
      <option value="APPLIED">Applied</option>
      <option value="INTERVIEW">Interview</option>
      <option value="OFFER">Offer</option>
      <option value="REJECTED">Rejected</option>
    </select>
    <button @click="addJob" class="bg-blue-500 text-white p-1 rounded">
      Add Job
    </button>
  </div>
</template>
