<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { Plus, Search, RotateCcw } from '@lucide/vue'
import ImageUploader from '../../components/admin/ImageUploader.vue'
import StatusTag from '../../components/admin/StatusTag.vue'
import { createEmployee, pageEmployee, updateEmployee, updateEmployeeStatus } from '../../api/employee'
import { normalizePage } from '../../utils/format'

const loading = ref(false)
const dialogVisible = ref(false)
const rows = ref([])
const total = ref(0)
const query = reactive({ id: '', name: '', idNumber: '', page: 1, pageSize: 10 })
const form = reactive(emptyEmployee())

function emptyEmployee() {
  return {
    id: null,
    username: '',
    name: '',
    phone: '',
    gender: 1,
    idNumber: '',
    image: '',
    status: 1
  }
}

function normalizeEmployee(row = {}) {
  return {
    ...emptyEmployee(),
    ...row,
    gender: Number(row.gender ?? 1)
  }
}

function genderText(value) {
  return Number(value) === 0 ? '女' : '男'
}

function employeePayload() {
  return {
    id: form.id,
    username: form.username,
    name: form.name,
    phone: form.phone,
    gender: form.gender,
    idNumber: form.idNumber,
    image: form.image,
    status: form.status
  }
}

function search() {
  query.page = 1
  load()
}

function reset() {
  query.id = ''
  query.name = ''
  query.idNumber = ''
  query.page = 1
  query.pageSize = 10
  load()
}

async function load() {
  loading.value = true
  try {
    const data = normalizePage(await pageEmployee(query))
    rows.value = data.records.map(normalizeEmployee)
    total.value = data.total
  } catch (error) {
    rows.value = []
    total.value = 0
    ElMessage.error(error.message || '员工分页接口请求失败')
  } finally {
    loading.value = false
  }
}

function open(row = null) {
  Object.assign(form, row ? normalizeEmployee(row) : emptyEmployee())
  dialogVisible.value = true
}

async function save() {
  try {
    const payload = employeePayload()
    form.id ? await updateEmployee(payload) : await createEmployee(payload)
    ElMessage.success('保存成功')
    dialogVisible.value = false
    load()
  } catch {
    ElMessage.warning('后端接口未就绪，当前仅完成前端表单预览')
    dialogVisible.value = false
  }
}

async function toggle(row) {
  const next = Number(row.status) === 1 ? 0 : 1
  try {
    await updateEmployeeStatus(row.id, next)
    row.status = next
    ElMessage.success('状态已更新')
  } catch {
    row.status = next
  }
}

onMounted(load)
</script>

<template>
  <section class="page-card">
    <div class="toolbar">
      <div class="toolbar-left">
        <el-input v-model="query.id" clearable placeholder="员工ID" style="width: 140px" @keyup.enter="search" />
        <el-input v-model="query.name" clearable placeholder="员工姓名" style="width: 180px" @keyup.enter="search" />
        <el-input v-model="query.idNumber" clearable placeholder="身份证号" style="width: 220px" @keyup.enter="search" />
        <el-button type="primary" :icon="Search" @click="search">查询</el-button>
        <el-button :icon="RotateCcw" @click="reset">重置</el-button>
      </div>
      <el-button type="primary" :icon="Plus" @click="open()">新增员工</el-button>
    </div>
    <el-table v-loading="loading" :data="rows" border>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column label="头像" width="90">
        <template #default="{ row }">
          <img v-if="row.image" class="dish-thumb" :src="row.image" alt="" />
          <span v-else class="muted">暂无</span>
        </template>
      </el-table-column>
      <el-table-column prop="username" label="账号" min-width="120" />
      <el-table-column prop="name" label="姓名" min-width="120" />
      <el-table-column prop="phone" label="手机号" min-width="140" />
      <el-table-column label="性别" width="90"><template #default="{ row }">{{ genderText(row.gender) }}</template></el-table-column>
      <el-table-column prop="idNumber" label="身份证号" min-width="180" />
      <el-table-column label="状态" width="100"><template #default="{ row }"><StatusTag :value="row.status" /></template></el-table-column>
      <el-table-column prop="createTime" label="创建时间" min-width="170" />
      <el-table-column prop="updateTime" label="最后修改" min-width="170" />
      <el-table-column label="操作" width="180" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="open(row)">编辑</el-button>
          <el-button link :type="row.status === 1 ? 'warning' : 'success'" @click="toggle(row)">{{ row.status === 1 ? '禁用' : '启用' }}</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination v-model:current-page="query.page" v-model:page-size="query.pageSize" layout="total, sizes, prev, pager, next" :total="total" @change="load" />

    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑员工' : '新增员工'" width="620px">
      <el-form label-position="top">
        <div class="form-grid">
          <el-form-item label="账号"><el-input v-model="form.username" /></el-form-item>
          <el-form-item label="姓名"><el-input v-model="form.name" /></el-form-item>
          <el-form-item label="手机号"><el-input v-model="form.phone" /></el-form-item>
          <el-form-item label="性别">
            <el-radio-group v-model="form.gender"><el-radio :value="1">男</el-radio><el-radio :value="0">女</el-radio></el-radio-group>
          </el-form-item>
          <el-form-item label="状态">
            <el-radio-group v-model="form.status"><el-radio :value="1">正常</el-radio><el-radio :value="0">禁用</el-radio></el-radio-group>
          </el-form-item>
          <el-form-item class="full-row" label="身份证号"><el-input v-model="form.idNumber" /></el-form-item>
          <el-form-item class="full-row" label="员工头像"><ImageUploader v-model="form.image" /></el-form-item>
        </div>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="save">保存</el-button>
      </template>
    </el-dialog>
  </section>
</template>
