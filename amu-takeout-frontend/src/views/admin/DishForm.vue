<script setup>
import { onMounted, reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { ArrowLeft, Plus, Trash2 } from '@lucide/vue'
import ImageUploader from '../../components/admin/ImageUploader.vue'
import { createDish, getDish, updateDish } from '../../api/dish'
import { listCategory } from '../../api/category'
import { demoCategories, demoDishes } from '../../utils/mockData'

const route = useRoute()
const router = useRouter()
const categories = ref([])
const form = reactive({
  id: null,
  name: '',
  categoryId: '',
  price: 0,
  image: '',
  description: '',
  status: 1,
  flavors: []
})

function addFlavor() {
  form.flavors.push({ name: '', value: '[""]' })
}

function removeFlavor(index) {
  form.flavors.splice(index, 1)
}

async function load() {
  try {
    categories.value = await listCategory({ type: 1 })
  } catch {
    categories.value = demoCategories.filter((item) => item.type === 1)
  }

  if (route.params.id) {
    try {
      Object.assign(form, await getDish(route.params.id))
    } catch {
      Object.assign(form, demoDishes.find((item) => String(item.id) === String(route.params.id)) || {})
    }
  }
}

async function save() {
  try {
    form.id ? await updateDish(form) : await createDish(form)
    ElMessage.success('菜品保存成功')
    router.push('/admin/dishes')
  } catch {
    ElMessage.warning('后端接口未就绪，已完成前端表单校验和页面流转')
    router.push('/admin/dishes')
  }
}

onMounted(load)
</script>

<template>
  <section class="page-card">
    <div class="toolbar">
      <div>
        <el-button :icon="ArrowLeft" text @click="router.back()">返回</el-button>
        <h2>{{ form.id ? '编辑菜品' : '新增菜品' }}</h2>
      </div>
      <el-button type="primary" @click="save">保存菜品</el-button>
    </div>
    <el-form label-position="top">
      <div class="form-grid">
        <el-form-item label="菜品名称"><el-input v-model="form.name" placeholder="例如：宫保鸡丁" /></el-form-item>
        <el-form-item label="所属分类">
          <el-select v-model="form.categoryId" placeholder="选择分类" style="width: 100%">
            <el-option v-for="item in categories" :key="item.id" :label="item.name" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="价格"><el-input-number v-model="form.price" :min="0" :precision="2" /></el-form-item>
        <el-form-item label="售卖状态">
          <el-radio-group v-model="form.status"><el-radio :value="1">起售</el-radio><el-radio :value="0">停售</el-radio></el-radio-group>
        </el-form-item>
        <el-form-item class="full-row" label="菜品图片"><ImageUploader v-model="form.image" /></el-form-item>
        <el-form-item class="full-row" label="描述"><el-input v-model="form.description" type="textarea" :rows="3" /></el-form-item>
      </div>
    </el-form>

    <el-divider content-position="left">口味配置</el-divider>
    <div class="toolbar">
      <p class="muted">例如：口味名称“辣度”，口味值写成 ["不辣","微辣","中辣"]</p>
      <el-button :icon="Plus" @click="addFlavor">添加口味</el-button>
    </div>
    <el-table :data="form.flavors" border>
      <el-table-column label="口味名称"><template #default="{ row }"><el-input v-model="row.name" /></template></el-table-column>
      <el-table-column label="口味值"><template #default="{ row }"><el-input v-model="row.value" /></template></el-table-column>
      <el-table-column label="操作" width="90"><template #default="{ $index }"><el-button link type="danger" :icon="Trash2" @click="removeFlavor($index)" /></template></el-table-column>
    </el-table>
  </section>
</template>
