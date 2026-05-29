<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { ArrowLeft, Plus, Trash2 } from '@lucide/vue'
import ImageUploader from '../../components/admin/ImageUploader.vue'
import { listCategory } from '../../api/category'
import { listDish } from '../../api/dish'
import { createSetmeal, getSetmeal, updateSetmeal } from '../../api/setmeal'
import { demoCategories, demoDishes, demoSetmeals } from '../../utils/mockData'
import { money } from '../../utils/format'

const route = useRoute()
const router = useRouter()
const categories = ref([])
const dishes = ref([])
const selectedDishId = ref('')
const form = reactive({ id: null, name: '', categoryId: '', price: 0, image: '', description: '', status: 1, setmealDishes: [] })
const selectedDish = computed(() => dishes.value.find((item) => item.id === selectedDishId.value))

async function load() {
  try {
    categories.value = await listCategory({ type: 2 })
  } catch {
    categories.value = demoCategories.filter((item) => item.type === 2)
  }
  try {
    dishes.value = await listDish({})
  } catch {
    dishes.value = demoDishes
  }
  if (route.params.id) {
    try {
      Object.assign(form, await getSetmeal(route.params.id))
    } catch {
      Object.assign(form, demoSetmeals.find((item) => String(item.id) === String(route.params.id)) || {})
    }
  }
}

function addDish() {
  if (!selectedDish.value) return
  form.setmealDishes.push({ dishId: selectedDish.value.id, name: selectedDish.value.name, price: selectedDish.value.price, copies: 1 })
  selectedDishId.value = ''
}

async function save() {
  try {
    form.id ? await updateSetmeal(form) : await createSetmeal(form)
    ElMessage.success('套餐保存成功')
    router.push('/admin/setmeals')
  } catch {
    ElMessage.warning('后端接口未就绪，已完成前端表单预览')
    router.push('/admin/setmeals')
  }
}

onMounted(load)
</script>

<template>
  <section class="page-card">
    <div class="toolbar">
      <div>
        <el-button :icon="ArrowLeft" text @click="router.back()">返回</el-button>
        <h2>{{ form.id ? '编辑套餐' : '新增套餐' }}</h2>
      </div>
      <el-button type="primary" @click="save">保存套餐</el-button>
    </div>
    <el-form label-position="top">
      <div class="form-grid">
        <el-form-item label="套餐名称"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="套餐分类">
          <el-select v-model="form.categoryId" style="width: 100%"><el-option v-for="item in categories" :key="item.id" :label="item.name" :value="item.id" /></el-select>
        </el-form-item>
        <el-form-item label="价格"><el-input-number v-model="form.price" :min="0" :precision="2" /></el-form-item>
        <el-form-item label="售卖状态"><el-radio-group v-model="form.status"><el-radio :value="1">起售</el-radio><el-radio :value="0">停售</el-radio></el-radio-group></el-form-item>
        <el-form-item class="full-row" label="套餐图片"><ImageUploader v-model="form.image" /></el-form-item>
        <el-form-item class="full-row" label="描述"><el-input v-model="form.description" type="textarea" :rows="3" /></el-form-item>
      </div>
    </el-form>

    <el-divider content-position="left">套餐菜品</el-divider>
    <div class="toolbar">
      <div class="toolbar-left">
        <el-select v-model="selectedDishId" placeholder="选择菜品" filterable style="width: 260px">
          <el-option v-for="item in dishes" :key="item.id" :label="`${item.name} ${money(item.price)}`" :value="item.id" />
        </el-select>
        <el-button :icon="Plus" @click="addDish">加入套餐</el-button>
      </div>
    </div>
    <el-table :data="form.setmealDishes" border>
      <el-table-column prop="name" label="菜品" />
      <el-table-column label="价格"><template #default="{ row }">{{ money(row.price) }}</template></el-table-column>
      <el-table-column label="份数"><template #default="{ row }"><el-input-number v-model="row.copies" :min="1" /></template></el-table-column>
      <el-table-column width="90"><template #default="{ $index }"><el-button link type="danger" :icon="Trash2" @click="form.setmealDishes.splice($index, 1)" /></template></el-table-column>
    </el-table>
  </section>
</template>
