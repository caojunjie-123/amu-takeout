export function money(value) {
  const number = Number(value || 0)
  return `￥${number.toFixed(2)}`
}

export function dateText(value) {
  if (!value) return '-'
  return String(value).replace('T', ' ').slice(0, 19)
}

export function normalizePage(data, fallbackRows = []) {
  if (!data) {
    return { total: fallbackRows.length, records: fallbackRows }
  }
  return {
    total: data.total ?? data.count ?? data.records?.length ?? data.rows?.length ?? 0,
    records: data.records ?? data.rows ?? data.list ?? []
  }
}
