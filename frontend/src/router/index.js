import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  { path: '/', name: 'Login', component: () => import('../views/Login.vue') },
  
  { path: '/patient', name: 'PatientLayout', component: () => import('../views/patient/PatientLayout.vue'), children: [
    { path: 'home', name: 'PatientHome', component: () => import('../views/patient/Home.vue') },
    { path: 'departments', name: 'PatientDepartments', component: () => import('../views/patient/Departments.vue') },
    { path: 'doctors/:departmentId', name: 'PatientDoctors', component: () => import('../views/patient/Doctors.vue') },
    { path: 'schedule/:doctorId', name: 'PatientSchedule', component: () => import('../views/patient/Schedule.vue') },
    { path: 'appointments', name: 'PatientAppointments', component: () => import('../views/patient/Appointments.vue') },
    { path: 'profile', name: 'PatientProfile', component: () => import('../views/patient/Profile.vue') },
  ]},
  
  { path: '/doctor', name: 'DoctorLayout', component: () => import('../views/doctor/DoctorLayout.vue'), children: [
    { path: 'home', name: 'DoctorHome', component: () => import('../views/doctor/Home.vue') },
    { path: 'schedule', name: 'DoctorSchedule', component: () => import('../views/doctor/Schedule.vue') },
    { path: 'appointments', name: 'DoctorAppointments', component: () => import('../views/doctor/Appointments.vue') },
    { path: 'records', name: 'DoctorRecords', component: () => import('../views/doctor/Records.vue') },
    { path: 'profile', name: 'DoctorProfile', component: () => import('../views/doctor/Profile.vue') },
  ]},
  
  { path: '/admin', name: 'AdminLayout', component: () => import('../views/admin/AdminLayout.vue'), children: [
    { path: 'home', name: 'AdminHome', component: () => import('../views/admin/Home.vue') },
    { path: 'users', name: 'AdminUsers', component: () => import('../views/admin/Users.vue') },
    { path: 'doctors', name: 'AdminDoctors', component: () => import('../views/admin/Doctors.vue') },
    { path: 'departments', name: 'AdminDepartments', component: () => import('../views/admin/Departments.vue') },
    { path: 'schedules', name: 'AdminSchedules', component: () => import('../views/admin/Schedules.vue') },
    { path: 'appointments', name: 'AdminAppointments', component: () => import('../views/admin/Appointments.vue') },
    { path: 'statistics', name: 'AdminStatistics', component: () => import('../views/admin/Statistics.vue') },
  ]}
]

const router = new VueRouter({
  routes
})

router.beforeEach((to, from, next) => {
  const user = localStorage.getItem('user')
  
  // 如果用户未登录且不是访问登录页，重定向到登录页
  if (!user && to.path !== '/') {
    next('/')
  } 
  // 如果用户已登录且访问登录页，重定向到对应角色的首页
  else if (user && to.path === '/') {
    const userData = JSON.parse(user)
    if (userData.role === 'admin') {
      next('/admin/home')
    } else if (userData.role === 'doctor') {
      next('/doctor/home')
    } else {
      next('/patient/home')
    }
  } 
  // 其他情况正常导航
  else {
    next()
  }
})

export default router