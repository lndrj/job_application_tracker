<script setup lang="ts">
import { onMounted, ref } from "vue";
import JobForm from "./components/JobForm.vue";
import JobList from "./components/JobList.vue";
import type { JobApplication } from "./types/types";
import { api } from "./utils/api";

const jobs = ref<JobApplication[]>([]);

function handleJobAdded(job: JobApplication) {
  jobs.value.push(job);
}

async function fetchJobs() {
  const response = await api.get<JobApplication[]>("/jobs");
  jobs.value = response.data;
}

onMounted(fetchJobs);
</script>

<template>
  <div class="p-4">
    <h1 class="text-4xl font-bold mb-6">Job Tracker</h1>
    <JobForm @jobAdded="handleJobAdded" />
    <JobList :jobs="jobs" />
  </div>
</template>
