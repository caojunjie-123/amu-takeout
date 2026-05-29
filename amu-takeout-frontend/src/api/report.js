import request from './request'

export const getTurnoverStatistics = (params) => request.get('/admin/reports/turnover', { params })
export const getUserStatistics = (params) => request.get('/admin/reports/users', { params })
export const getOrderReportStatistics = (params) => request.get('/admin/reports/orders', { params })
export const getTop10 = (params) => request.get('/admin/reports/sales-rankings', { params })
export const exportReport = (params) => request.get('/admin/report-files', { params, responseType: 'blob' })
