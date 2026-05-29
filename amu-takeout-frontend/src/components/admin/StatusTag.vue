<script setup>
import { computed } from 'vue'
import { STATUS_TEXT } from '../../utils/constants'

const props = defineProps({
  value: { type: [String, Number], default: '' },
  type: { type: String, default: 'enabled' }
})

const text = computed(() => STATUS_TEXT[props.type]?.[props.value] || props.value || '-')
const tagType = computed(() => {
  if (props.type === 'order') {
    return { 1: 'warning', 2: 'danger', 3: 'primary', 4: 'warning', 5: 'success', 6: 'info' }[props.value] || 'info'
  }
  return Number(props.value) === 1 ? 'success' : 'info'
})
</script>

<template>
  <el-tag :type="tagType" effect="light">{{ text }}</el-tag>
</template>
