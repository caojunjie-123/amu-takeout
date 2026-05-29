<script setup>
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { Edit3, Plus, Trash2 } from '@lucide/vue'
import { deleteAddress, listAddress, setDefaultAddress } from '../../api/address'
import { demoAddresses } from '../../utils/mockData'

const router = useRouter()
const rows = ref([])

async function load() {
  try {
    rows.value = await listAddress()
  } catch {
    rows.value = demoAddresses
  }
}

async function remove(row) {
  try {
    await deleteAddress(row.id)
  } catch {
    // Preview mode.
  }
  rows.value = rows.value.filter((item) => item.id !== row.id)
}

async function makeDefault(row) {
  try {
    await setDefaultAddress(row.id)
  } catch {
    // Preview mode.
  }
  rows.value.forEach((item) => (item.isDefault = item.id === row.id ? 1 : 0))
}

onMounted(load)
</script>

<template>
  <section class="mobile-section">
    <van-empty v-if="!rows.length" description="暂无地址" />
    <article v-for="item in rows" :key="item.id" class="mobile-card">
      <div class="toolbar" style="margin-bottom: 6px;">
        <strong>{{ item.consignee }} {{ item.phone }}</strong>
        <van-tag v-if="item.isDefault" type="primary">默认</van-tag>
      </div>
      <p class="muted">{{ item.detail }}</p>
      <div class="toolbar" style="margin: 0;">
        <van-button size="small" plain type="primary" @click="makeDefault(item)">设为默认</van-button>
        <div>
          <van-button size="small" plain @click="router.push(`/user/addresses/${item.id}/edit`)"><Edit3 :size="14" /></van-button>
          <van-button size="small" plain type="danger" @click="remove(item)"><Trash2 :size="14" /></van-button>
        </div>
      </div>
    </article>
    <van-button block round type="primary" @click="router.push('/user/addresses/new')">
      <template #icon><Plus :size="16" /></template>
      新增地址
    </van-button>
  </section>
</template>
