<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Search } from '@lucide/vue'
import StatusTag from '../../components/admin/StatusTag.vue'
import { createCategory, deleteCategory, pageCategory, updateCategory, updateCategoryStatus } from '../../api/category'
import { demoCategories } from '../../utils/mockData'
import { normalizePage } from '../../utils/format'

const rows = ref([])
const total = ref(0)
const dialogVisible = ref(false)
const query = reactive({ name: '', type: '', page: 1, pageSize: 10 })
const form = reactive({ id: null, name: '', type: 1, sort: 1 })

async function load() {
  try {
    const data = normalizePage(await pageCategory(query))
    rows.value = data.records
    total.value = data.total
  } catch {
    rows.value = demoCategories
    total.value = demoCategories.length
  }
}

function open(row = null) {
  Object.assign(form, row || { id: null, name: '', type: 1, sort: 1 })
  dialogVisible.value = true
}

async function save() {
  try {
    form.id ? await updateCategory(form) : await createCategory(form)
    ElMessage.success('保存成功')
    dialogVisible.value = false
    load()
  } catch {
    ElMessage.warning('后端接口未就绪，当前仅完成前端表单预览')
    dialogVisible.value = false
  }
}

async function remove(row) {
  await ElMessageBox.confirm(`确认删除分类「${row.name}」？`, '删除分类', { type: 'warning' })
  try {
    await deleteCategory(row.id)
    ElMessage.success('删除成功')
    load()
  } catch {
    rows.value = rows.value.filter((item) => item.id !== row.id)
  }
}

async function toggle(row) {
  const next = Number(row.status) === 1 ? 0 : 1
  try {
    await updateCategoryStatus(row.id, next)
  } catch {
    // Preview mode.
  }
  row.status = next
}

onMounted(load)
</script>

<template>
  <section class="page-card">
    <div class="toolbar">
      <div class="toolbar-left">
        <el-input v-model="query.name" placeholder="分类名称" clearable style="width: 200px" />
        <el-select v-model="query.type" placeholder="类型" clearable style="width: 150px">
          <el-option label="菜品分类" :value="1" />
          <el-option label="套餐分类" :value="2" />
        </el-select>
        <el-button type="primary" :icon="Search" @click="load">查询</el-button>
      </div>
      <el-button type="primary" :icon="Plus" @click="open()">新增分类</el-button>
    </div>
    <el-table :data="rows" border>
      <el-table-column prop="name" label="分类名称" />
      <el-table-column label="类型"><template #default="{ row }">{{ row.type === 1 ? '菜品分类' : '套餐分类' }}</template></el-table-column>
      <el-table-column prop="sort" label="排序" width="90" />
      <el-table-column label="状态" width="100"><template #default="{ row }"><StatusTag :value="row.status" /></template></el-table-column>
      <el-table-column label="操作" width="220">
        <template #default="{ row }">
          <el-button link type="primary" @click="open(row)">编辑</el-button>
          <el-button link :type="row.status === 1 ? 'warning' : 'success'" @click="toggle(row)">{{ row.status === 1 ? '禁用' : '启用' }}</el-button>
          <el-button link type="danger" @click="remove(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination v-model:current-page="query.page" v-model:page-size="query.pageSize" layout="total, sizes, prev, pager, next" :total="total" @change="load" />

    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑分类' : '新增分类'" width="460px">
      <el-form label-position="top">
        <el-form-item label="分类名称"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="分类类型">
          <el-radio-group v-model="form.type"><el-radio :value="1">菜品分类</el-radio><el-radio :value="2">套餐分类</el-radio></el-radio-group>
        </el-form-item>
        <el-form-item label="排序"><el-input-number v-model="form.sort" :min="1" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="save">保存</el-button>
      </template>
    </el-dialog>
  </section>
</template>
