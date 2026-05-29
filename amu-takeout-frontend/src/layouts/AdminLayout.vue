<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { storeToRefs } from 'pinia'
import {
  BarChart3,
  Boxes,
  ClipboardList,
  LayoutDashboard,
  LogOut,
  Menu,
  Package,
  Salad,
  Users
} from '@lucide/vue'
import { ElMessageBox } from 'element-plus'
import { useAdminAuthStore } from '../stores/adminAuth'

const route = useRoute()
const router = useRouter()
const auth = useAdminAuthStore()
const { employee } = storeToRefs(auth)

const menuItems = [
  { path: '/admin/dashboard', label: '工作台', icon: LayoutDashboard },
  { path: '/admin/employees', label: '员工管理', icon: Users },
  { path: '/admin/categories', label: '分类管理', icon: Menu },
  { path: '/admin/dishes', label: '菜品管理', icon: Salad },
  { path: '/admin/setmeals', label: '套餐管理', icon: Package },
  { path: '/admin/orders', label: '订单管理', icon: ClipboardList },
  { path: '/admin/reports', label: '数据统计', icon: BarChart3 }
]

const activePath = computed(() => {
  if (route.path.startsWith('/admin/dishes')) return '/admin/dishes'
  if (route.path.startsWith('/admin/setmeals')) return '/admin/setmeals'
  return route.path
})

async function logout() {
  await ElMessageBox.confirm('确认退出管理端？', '退出登录', { type: 'warning' })
  await auth.logout()
  router.push('/admin/login')
}
</script>

<template>
  <div class="admin-layout">
    <aside class="admin-sidebar">
      <div class="admin-brand">
        <Boxes :size="24" />
        <div>
          <strong>苍穹外卖</strong>
          <span>商家管理端</span>
        </div>
      </div>
      <nav class="admin-nav">
        <RouterLink
          v-for="item in menuItems"
          :key="item.path"
          :to="item.path"
          :class="{ active: activePath === item.path }"
        >
          <component :is="item.icon" :size="18" />
          <span>{{ item.label }}</span>
        </RouterLink>
      </nav>
    </aside>

    <div class="admin-main">
      <header class="admin-topbar">
        <div>
          <p class="eyebrow">Sky Takeout Console</p>
          <h1>{{ route.meta.title || '工作台' }}</h1>
        </div>
        <div class="admin-user">
          <span>{{ employee?.name || employee?.userName || '管理员' }}</span>
          <el-button :icon="LogOut" circle @click="logout" />
        </div>
      </header>
      <main class="admin-content">
        <RouterView />
      </main>
    </div>
  </div>
</template>
