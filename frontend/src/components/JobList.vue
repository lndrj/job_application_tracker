<script setup lang="ts">
import JobItem from "./JobItem.vue";
import type { JobApplication } from "../types/types";

const props = defineProps<{ jobs: JobApplication[] }>();
</script>

<template>
  <div>
    <h2 class="text-2xl font-bold mb-4">Job Applications</h2>
    <JobItem v-for="job in props.jobs" :key="job.id" :job="job" />
  </div>
</template>
