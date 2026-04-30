import axios from 'axios'

const baseURL = process.env.NODE_ENV === 'production' ? '/api' : 'http://localhost:8080/hospital/api'

const service = axios.create({
  baseURL,
  timeout: 30000
})

service.interceptors.response.use(
  response => {
    const res = response.data
    if (res.code !== 200) {
      return Promise.reject(new Error(res.message || 'Error'))
    }
    return res.data
  },
  error => {
    return Promise.reject(error)
  }
)

export const userAPI = {
  login: data => service.post('/user/login', data),
  register: data => service.post('/user/register', data),
  getById: id => service.get(`/user/${id}`),
  update: (id, data) => service.put(`/user/${id}`, data),
  delete: id => service.delete(`/user/${id}`),
  getAll: () => service.get('/user')
}

export const adminAPI = {
  login: data => service.post('/admin/login', data),
  getById: id => service.get(`/admin/${id}`),
  update: (id, data) => service.put(`/admin/${id}`, data),
  delete: id => service.delete(`/admin/${id}`),
  getAll: () => service.get('/admin')
}

export const doctorAPI = {
  login: data => service.post('/doctor/login', data),
  getById: id => service.get(`/doctor/${id}`),
  create: data => service.post('/doctor', data),
  update: (id, data) => service.put(`/doctor/${id}`, data),
  delete: id => service.delete(`/doctor/${id}`),
  getAll: () => service.get('/doctor'),
  getByDepartment: departmentId => service.get(`/doctor/department/${departmentId}`)
}

export const departmentAPI = {
  getById: id => service.get(`/department/${id}`),
  create: data => service.post('/department', data),
  update: (id, data) => service.put(`/department/${id}`, data),
  delete: id => service.delete(`/department/${id}`),
  getAll: () => service.get('/department')
}

export const scheduleAPI = {
  getById: id => service.get(`/schedule/${id}`),
  create: data => service.post('/schedule', data),
  update: (id, data) => service.put(`/schedule/${id}`, data),
  delete: id => service.delete(`/schedule/${id}`),
  getByDoctor: doctorId => service.get(`/schedule/doctor/${doctorId}`),
  getByDoctorAndDate: (doctorId, date) => service.get(`/schedule/doctor/${doctorId}/date/${date}`),
  getByDate: date => service.get(`/schedule/date/${date}`)
}

export const appointmentAPI = {
  getById: id => service.get(`/appointment/${id}`),
  create: data => service.post('/appointment', data),
  update: (id, data) => service.put(`/appointment/${id}`, data),
  delete: id => service.delete(`/appointment/${id}`),
  getByUser: userId => service.get(`/appointment/user/${userId}`),
  getByDoctor: doctorId => service.get(`/appointment/doctor/${doctorId}`),
  getByDoctorAndDate: (doctorId, date) => service.get(`/appointment/doctor/${doctorId}/date/${date}`),
  getAll: () => service.get('/appointment'),
  cancel: id => service.post(`/appointment/${id}/cancel`),
  complete: id => service.post(`/appointment/${id}/complete`)
}

export const medicalRecordAPI = {
  getById: id => service.get(`/medical-record/${id}`),
  create: data => service.post('/medical-record', data),
  update: (id, data) => service.put(`/medical-record/${id}`, data),
  delete: id => service.delete(`/medical-record/${id}`),
  getByUser: userId => service.get(`/medical-record/user/${userId}`),
  getByDoctor: doctorId => service.get(`/medical-record/doctor/${doctorId}`),
  getByAppointment: appointmentId => service.get(`/medical-record/appointment/${appointmentId}`),
  getAll: () => service.get('/medical-record')
}

export const statisticsAPI = {
  get: () => service.get('/statistics')
}