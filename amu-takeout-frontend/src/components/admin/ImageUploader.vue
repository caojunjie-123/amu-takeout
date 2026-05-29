<script setup>
import { ElMessage } from 'element-plus'
import { uploadImage } from '../../api/upload'

const model = defineModel({ type: String, default: '' })

async function handleChange(file) {
  try {
    const url = await uploadImage(file.raw)
    model.value = url
  } catch {
    model.value = URL.createObjectURL(file.raw)
    ElMessage.warning('后端上传接口未就绪，当前使用本地预览地址')
  }
}
</script>

<template>
  <div class="image-uploader">
    <el-upload
      action="#"
      :auto-upload="false"
      :show-file-list="false"
      accept="image/*"
      :on-change="handleChange"
    >
      <div v-if="model" class="image-preview">
        <img :src="model" alt="图片预览" />
      </div>
      <el-button v-else type="primary" plain>选择图片</el-button>
    </el-upload>
  </div>
</template>
