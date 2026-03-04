<script setup lang="ts">
import type { JobApplication } from "../types/types";

const props = defineProps<{ job: JobApplication }>();
</script>

<template>
  <div class="border p-2 rounded mb-2">
    <strong>{{ job.position }}</strong> @ {{ job.company }}<br />
    Status: {{ job.status }} | Created: {{ job.createdAt.split("T")[0] }}
  </div>
</template>
