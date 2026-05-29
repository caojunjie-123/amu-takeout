import request from './request'

export const listAddress = () => request.get('/user/addresses')
export const createAddress = (data) => request.post('/user/addresses', data)
export const getAddress = (id) => request.get(`/user/addresses/${id}`)
export const updateAddress = (data) => request.put(`/user/addresses/${data.id}`, data)
export const deleteAddress = (id) => request.delete(`/user/addresses/${id}`)
export const setDefaultAddress = (id) => request.put('/user/default-address', { addressId: id })
export const getDefaultAddress = () => request.get('/user/default-address')
