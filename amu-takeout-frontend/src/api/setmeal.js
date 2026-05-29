import request from './request'

export const pageSetmeal = (params) => request.get('/admin/setmeals', { params })
export const getSetmeal = (id) => request.get(`/admin/setmeals/${id}`)
export const createSetmeal = (data) => request.post('/admin/setmeals', data)
export const updateSetmeal = (data) => request.put(`/admin/setmeals/${data.id}`, data)
export const deleteSetmeal = (ids) => request.delete('/admin/setmeals', { params: { ids: Array.isArray(ids) ? ids.join(',') : ids } })
export const updateSetmealStatus = (id, status) => request.patch(`/admin/setmeals/${id}/status`, { status })
export const listUserSetmeal = (params) => request.get('/user/setmeals', { params })
export const listSetmealDish = (id) => request.get(`/user/setmeals/${id}/dishes`)
