<script setup>
import { useRoute, useRouter } from 'vue-router'
import { ClipboardList, Home, MapPin, ShoppingCart, UserRound } from '@lucide/vue'

const router = useRouter()
const route = useRoute()

const tabs = [
  { path: '/user/home', label: '点餐', icon: Home },
  { path: '/user/cart', label: '购物车', icon: ShoppingCart },
  { path: '/user/orders', label: '订单', icon: ClipboardList },
  { path: '/user/addresses', label: '地址', icon: MapPin }
]
</script>

<template>
  <div class="mobile-page-shell">
    <div class="mobile-phone">
      <header class="mobile-header">
        <div>
          <p class="eyebrow">Sky Takeout</p>
          <h1>{{ route.meta.title || '点餐' }}</h1>
        </div>
        <button class="icon-button" @click="router.push('/user/login')" title="用户登录">
          <UserRound :size="21" />
        </button>
      </header>

      <main class="mobile-content">
        <RouterView />
      </main>

      <nav class="mobile-tabs">
        <button
          v-for="tab in tabs"
          :key="tab.path"
          :class="{ active: route.path.startsWith(tab.path) }"
          @click="router.push(tab.path)"
        >
          <component :is="tab.icon" :size="20" />
          <span>{{ tab.label }}</span>
        </button>
      </nav>
    </div>
  </div>
</template>
