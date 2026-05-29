<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { LogIn } from '@lucide/vue'
import { useAdminAuthStore } from '../../stores/adminAuth'

const router = useRouter()
const auth = useAdminAuthStore()
const loading = ref(false)
const form = reactive({ username: 'admin', password: '123456' })

async function submit() {
  loading.value = true
  try {
    await auth.login(form)
    ElMessage.success('登录成功')
    router.push('/admin/dashboard')
  } catch {
    auth.token = `mock-admin-token-${Date.now()}`
    auth.employee = { id: 1, name: '管理员', userName: form.username, token: auth.token }
    localStorage.setItem('admin_token', auth.token)
    localStorage.setItem('admin_employee', JSON.stringify(auth.employee))
    ElMessage.warning('后端登录接口未就绪，已进入前端预览模式')
    router.push('/admin/dashboard')
  } finally {
    loading.value = false
  }
}
</script>

<template>
  <div class="admin-login">
    <section class="login-panel">
      <p class="eyebrow">Sky Takeout Console</p>
      <h1>苍穹外卖管理端</h1>
      <p class="muted">商家后台管理、商品维护、订单处理和数据统计</p>
      <el-form label-position="top" @submit.prevent="submit">
        <el-form-item label="账号">
          <el-input v-model="form.username" size="large" placeholder="请输入账号" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" size="large" type="password" show-password placeholder="请输入密码" />
        </el-form-item>
        <el-button type="primary" size="large" :icon="LogIn" :loading="loading" style="width: 100%" @click="submit">
          登录
        </el-button>
      </el-form>
    </section>
  </div>
</template>
