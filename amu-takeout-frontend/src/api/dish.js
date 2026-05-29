import request from './request'

export const pageDish = (params) => request.get('/admin/dishes', { params })
export const listDish = (params) => request.get('/admin/dishes', { params })
export const getDish = (id) => request.get(`/admin/dishes/${id}`)
export const createDish = (data) => request.post('/admin/dishes', data)
export const updateDish = (data) => request.put(`/admin/dishes/${data.id}`, data)
export const deleteDish = (ids) => request.delete('/admin/dishes', { params: { ids: Array.isArray(ids) ? ids.join(',') : ids } })
export const updateDishStatus = (id, status) => request.patch(`/admin/dishes/${id}/status`, { status })
export const listUserDish = (params) => request.get('/user/dishes', { params })
