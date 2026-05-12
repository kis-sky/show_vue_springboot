import { createRouter, createWebHistory } from 'vue-router'
import BlogList from '../components/BlogList.vue'
import BlogDetail from '../components/BlogDetail.vue'
import BlogCreate from '../components/BlogCreate.vue'
import BlogEdit from '../components/BlogEdit.vue'

const routes = [
  { path: '/', name: 'BlogList', component: BlogList },
  { path: '/blog/:id', name: 'BlogDetail', component: BlogDetail },
  { path: '/create', name: 'BlogCreate', component: BlogCreate },
  { path: '/edit/:id', name: 'BlogEdit', component: BlogEdit }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router