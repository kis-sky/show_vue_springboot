<template>
  <div class="blog-detail" v-if="blog">
    <div class="blog-header">
      <span class="blog-category">{{ blog.category }}</span>
      <h1 class="blog-title">{{ blog.title }}</h1>
      <div class="blog-meta">
        <span class="author">{{ blog.author }}</span>
        <span class="date">{{ formatDate(blog.createdAt) }}</span>
        <span class="views">{{ blog.viewCount }} 阅读</span>
      </div>
    </div>
    
    <div class="blog-content">
      <p>{{ blog.content }}</p>
    </div>
    
    <div class="blog-actions">
      <router-link to="/" class="btn btn-back">返回列表</router-link>
      <router-link :to="`/edit/${blog.id}`" class="btn btn-edit">编辑</router-link>
      <button @click="deleteBlog(blog.id)" class="btn btn-delete">删除</button>
    </div>
  </div>
  
  <div v-else class="loading">
    <p>加载中...</p>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import axios from 'axios'

const route = useRoute()
const router = useRouter()
const blog = ref(null)

const formatDate = (dateStr) => {
  const date = new Date(dateStr)
  return date.toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: 'long',
    day: 'numeric'
  })
}

const fetchBlog = async () => {
  try {
    const response = await axios.get(`/api/blogs/${route.params.id}`)
    blog.value = response.data
  } catch (error) {
    console.error('Failed to fetch blog:', error)
  }
}

const deleteBlog = async (id) => {
  if (confirm('确定要删除这篇博客吗？')) {
    try {
      await axios.delete(`/api/blogs/${id}`)
      router.push('/')
    } catch (error) {
      console.error('Failed to delete blog:', error)
    }
  }
}

onMounted(fetchBlog)
</script>

<style>
.blog-detail {
  max-width: 800px;
  margin: 0 auto;
}

.blog-header {
  margin-bottom: 2rem;
}

.blog-category {
  display: inline-block;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 0.5rem 1rem;
  border-radius: 20px;
  font-size: 0.9rem;
  margin-bottom: 1rem;
}

.blog-title {
  font-size: 2.2rem;
  font-weight: bold;
  margin-bottom: 1rem;
  line-height: 1.3;
}

.blog-meta {
  display: flex;
  gap: 1.5rem;
  color: #888;
  font-size: 1rem;
}

.blog-content {
  background: white;
  padding: 2rem;
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.08);
  margin-bottom: 2rem;
}

.blog-content p {
  font-size: 1.1rem;
  line-height: 1.8;
  color: #444;
  white-space: pre-wrap;
}

.blog-actions {
  display: flex;
  gap: 1rem;
}

.btn {
  padding: 0.75rem 1.5rem;
  border: none;
  border-radius: 8px;
  font-size: 1rem;
  cursor: pointer;
  transition: opacity 0.3s;
  text-decoration: none;
  display: inline-block;
}

.btn:hover {
  opacity: 0.8;
}

.btn-back {
  background: #f0f0f0;
  color: #333;
}

.btn-edit {
  background: #667eea;
  color: white;
}

.btn-delete {
  background: #e74c3c;
  color: white;
}

.loading {
  text-align: center;
  padding: 4rem;
  color: #888;
}

@media (max-width: 768px) {
  .blog-title {
    font-size: 1.6rem;
  }
  
  .blog-meta {
    flex-direction: column;
    gap: 0.5rem;
  }
  
  .blog-actions {
    flex-wrap: wrap;
  }
}
</style>