import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('../views/Home.vue')
  },
  {
    path: '/students',
    name: 'Students',
    component: () => import('../views/Students.vue')
  },
  {
    path: '/student/:id',
    name: 'StudentDetail',
    component: () => import('../views/StudentDetail.vue')
  },
  {
    path: '/add-student',
    name: 'AddStudent',
    component: () => import('../views/AddStudent.vue')
  },
  {
    path: '/courses',
    name: 'Courses',
    component: () => import('../views/Courses.vue')
  },
  {
    path: '/course/:id',
    name: 'CourseDetail',
    component: () => import('../views/CourseDetail.vue')
  },
  {
    path: '/add-course',
    name: 'AddCourse',
    component: () => import('../views/AddCourse.vue')
  },
  {
    path: '/grades',
    name: 'Grades',
    component: () => import('../views/Grades.vue')
  },
  {
    path: '/grade/:id',
    name: 'GradeDetail',
    component: () => import('../views/GradeDetail.vue')
  },
  {
    path: '/departments',
    name: 'Departments',
    component: () => import('../views/Departments.vue')
  },
  {
    path: '/department/:id',
    name: 'DepartmentDetail',
    component: () => import('../views/DepartmentDetail.vue')
  },
  {
    path: '/reports',
    name: 'Reports',
    component: () => import('../views/Reports.vue')
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router