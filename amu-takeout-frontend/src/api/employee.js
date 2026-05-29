import request from './request'

export const loginEmployee = (data) => request.post('/admin/tokens', data)
export const logoutEmployee = () => request.delete('/admin/tokens/current')
export const pageEmployee = (params) => request.get('/admin/employees', { params })
export const createEmployee = (data) => request.post('/admin/employees', data)
export const getEmployee = (id) => request.get(`/admin/employees/${id}`)
export const updateEmployee = (data) => request.put(`/admin/employees/${data.id}`, data)
export const updateEmployeeStatus = (id, status) => request.patch(`/admin/employees/${id}/status`, { status })
