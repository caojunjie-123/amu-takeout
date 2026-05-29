<script setup>
import { onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Search, Trash2 } from '@lucide/vue'
import StatusTag from '../../components/admin/StatusTag.vue'
import { deleteDish, pageDish, updateDishStatus } from '../../api/dish'
import { demoDishes } from '../../utils/mockData'
import { money, normalizePage } from '../../utils/format'

const router = useRouter()
const rows = ref([])
const total = ref(0)
const selected = ref([])
const query = reactive({ name: '', categoryId: '', status: '', page: 1, pageSize: 10 })

async function load() {
  try {
    const data = normalizePage(await pageDish(query))
    rows.value = data.records
    total.value = data.total
  } catch {
    rows.value = demoDishes
    total.value = demoDishes.length
  }
}

async function remove(ids) {
  await ElMessageBox.confirm('确认删除选中的菜品？', '删除菜品', { type: 'warning' })
  try {
    await deleteDish(ids)
    ElMessage.success('删除成功')
    load()
  } catch {
    rows.value = rows.value.filter((item) => !ids.includes(item.id))
  }
}

async function toggle(row) {
  const next = Number(row.status) === 1 ? 0 : 1
  try {
    await updateDishStatus(row.id, next)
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
        <el-input v-model="query.name" placeholder="菜品名称" clearable style="width: 200px" />
        <el-select v-model="query.status" placeholder="售卖状态" clearable style="width: 140px">
          <el-option label="起售" :value="1" />
          <el-option label="停售" :value="0" />
        </el-select>
        <el-button type="primary" :icon="Search" @click="load">查询</el-button>
      </div>
      <div class="toolbar-right">
        <el-button :icon="Trash2" :disabled="!selected.length" @click="remove(selected.map((item) => item.id))">批量删除</el-button>
        <el-button type="primary" :icon="Plus" @click="router.push('/admin/dishes/new')">新增菜品</el-button>
      </div>
    </div>
    <el-table :data="rows" border @selection-change="selected = $event">
      <el-table-column type="selection" width="48" />
      <el-table-column label="图片" width="96"><template #default="{ row }"><img class="dish-thumb" :src="row.image" alt="" /></template></el-table-column>
      <el-table-column prop="name" label="菜品名称" min-width="140" />
      <el-table-column prop="categoryName" label="分类" min-width="120" />
      <el-table-column label="价格" width="110"><template #default="{ row }"><span class="money">{{ money(row.price) }}</span></template></el-table-column>
      <el-table-column label="状态" width="100"><template #default="{ row }"><StatusTag :value="row.status" type="sale" /></template></el-table-column>
      <el-table-column label="操作" width="210" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="router.push(`/admin/dishes/${row.id}/edit`)">编辑</el-button>
          <el-button link :type="row.status === 1 ? 'warning' : 'success'" @click="toggle(row)">{{ row.status === 1 ? '停售' : '起售' }}</el-button>
          <el-button link type="danger" @click="remove([row.id])">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination v-model:current-page="query.page" v-model:page-size="query.pageSize" layout="total, sizes, prev, pager, next" :total="total" @change="load" />
  </section>
</template>
