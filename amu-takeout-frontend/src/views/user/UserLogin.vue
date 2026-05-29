<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { showToast } from 'vant'
import { MessageCircle } from '@lucide/vue'
import { useUserAuthStore } from '../../stores/userAuth'

const router = useRouter()
const auth = useUserAuthStore()
const loading = ref(false)

async function login() {
  loading.value = true
  try {
    await auth.login()
    showToast('登录成功')
  } catch {
    auth.mockLogin()
    showToast('后端登录接口未就绪，已进入预览模式')
  } finally {
    loading.value = false
    router.push('/user/home')
  }
}
</script>

<template>
  <div class="mobile-page-shell">
    <div class="mobile-phone">
      <section class="shop-hero" style="min-height: 260px; display: grid; align-content: end;">
        <p class="eyebrow" style="color: #d7e6ff;">Sky Takeout</p>
        <h2>苍穹外卖</h2>
        <p>模拟微信登录后开始点餐</p>
      </section>
      <section class="mobile-section">
        <div class="mobile-card">
          <h3>用户端预览</h3>
          <p class="muted">真实项目中这里会接微信登录。复现阶段先用 mock code 调后端，后端未完成时使用本地预览登录。</p>
          <van-button block round type="primary" :loading="loading" @click="login">
            <template #icon><MessageCircle :size="18" /></template>
            模拟微信登录
          </van-button>
        </div>
      </section>
    </div>
  </div>
</template>
