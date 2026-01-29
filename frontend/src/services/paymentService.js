import api from './api'

const paymentService = {
  getPayments: async (params = {}) => {
    const response = await api.get('/payments', { params })
    return response.data
  },

  getPaymentById: async (id) => {
    const response = await api.get(`/payments/${id}`)
    return response.data
  },

  createPayment: async (paymentData) => {
    const response = await api.post('/payments', paymentData)
    return response.data
  },

  updatePayment: async (id, paymentData) => {
    const response = await api.put(`/payments/${id}`, paymentData)
    return response.data
  },

  deletePayment: async (id) => {
    const response = await api.delete(`/payments/${id}`)
    return response.data
  },

  getPaymentStats: async () => {
    const response = await api.get('/payments/stats')
    return response.data
  },
}

export default paymentService
