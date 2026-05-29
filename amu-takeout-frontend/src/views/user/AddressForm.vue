<script setup>
import { onMounted, reactive } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { showToast } from 'vant'
import { createAddress, getAddress, updateAddress } from '../../api/address'
import { demoAddresses } from '../../utils/mockData'

const route = useRoute()
const router = useRouter()
const form = reactive({ id: null, consignee: '', sex: '1', phone: '', detail: '', label: '家' })

async function load() {
  if (!route.params.id) return
  try {
    Object.assign(form, await getAddress(route.params.id))
  } catch {
    Object.assign(form, demoAddresses.find((item) => String(item.id) === String(route.params.id)) || {})
  }
}

async function save() {
  try {
    form.id ? await updateAddress(form) : await createAddress(form)
    showToast('保存成功')
  } catch {
    showToast('后端地址接口未就绪，已完成表单预览')
  }
  router.push('/user/addresses')
}

onMounted(load)
</script>

<template>
  <section class="mobile-section">
    <div class="mobile-card">
      <van-field v-model="form.consignee" label="联系人" placeholder="姓名" />
      <van-radio-group v-model="form.sex" direction="horizontal" style="padding: 10px 16px;">
        <van-radio name="1">先生</van-radio>
        <van-radio name="0">女士</van-radio>
      </van-radio-group>
      <van-field v-model="form.phone" label="手机号" placeholder="收货手机号" />
      <van-field v-model="form.detail" label="详细地址" type="textarea" placeholder="门牌号、楼层等" />
      <van-field v-model="form.label" label="标签" placeholder="家 / 公司 / 学校" />
    </div>
    <van-button block round type="primary" @click="save">保存地址</van-button>
  </section>
</template>
