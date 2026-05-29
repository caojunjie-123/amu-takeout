import request from './request'

export const pageCategory = (params) => request.get('/admin/categories', { params })
export const listCategory = (params) => request.get('/admin/categories/list', { params })
export const createCategory = (data) => request.post('/admin/categories', data)
export const updateCategory = (data) => request.put(`/admin/categories/${data.id}`, data)
export const deleteCategory = (id) => request.delete(`/admin/categories/${id}`)
export const updateCategoryStatus = (id, status) => request.patch(`/admin/categories/${id}/status`, { status })
export const listUserCategory = (params) => request.get('/user/categories', { params })
