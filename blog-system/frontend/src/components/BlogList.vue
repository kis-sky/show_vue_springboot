<template>
  <div class="blog-list">
    <div class="search-bar">
      <input 
        type="text" 
        v-model="searchQuery" 
        placeholder="搜索博客..."
        class="search-input"
      />
      <select v-model="selectedCategory" class="category-select">
        <option value="">全部分类</option>
        <option v-for="category in categories" :key="category" :value="category">
          {{ category }}
        </option>
      </select>
    </div>
    
    <div class="blog-grid">
      <div 
        v-for="blog in filteredBlogs" 
        :key="blog.id" 
        class="blog-card"
      >
        <div class="blog-category">{{ blog.category }}</div>
        <h3 class="blog-title">
          <router-link :to="`/blog/${blog.id}`">{{ blog.title }}</router-link>
        </h3>
        <p class="blog-excerpt">{{ truncateContent(blog.content) }}</p>
        <div class="blog-meta">
          <span class="author">{{ blog.author }}</span>
          <span class="date">{{ formatDate(blog.createdAt) }}</span>
          <span class="views">{{ blog.viewCount }} 阅读</span>
        </div>
        <div class="blog-actions">
          <router-link :to="`/edit/${blog.id}`" class="btn btn-edit">编辑</router-link>
          <button @click="deleteBlog(blog.id)" class="btn btn-delete">删除</button>
        </div>
      </div>
    </div>
    
    <div v-if="filteredBlogs.length === 0" class="empty-state">
      <p>暂无博客内容</p>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import axios from 'axios'

const blogs = ref([])
const searchQuery = ref('')
const selectedCategory = ref('')

const categories = computed(() => {
  const cats = [...new Set(blogs.value.map(b => b.category))]
  return cats.sort()
})

const filteredBlogs = computed(() => {
  return blogs.value.filter(blog => {
    const matchSearch = blog.title.toLowerCase().includes(searchQuery.value.toLowerCase()) ||
                       blog.content.toLowerCase().includes(searchQuery.value.toLowerCase())
    const matchCategory = !selectedCategory.value || blog.category === selectedCategory.value
    return matchSearch && matchCategory
  })
})

const truncateContent = (content) => {
  return content.length > 100 ? content.substring(0, 100) + '...' : content
}

const formatDate = (dateStr) => {
  const date = new Date(dateStr)
  return date.toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: 'long',
    day: 'numeric'
  })
}

const fetchBlogs = async () => {
  try {
    const response = await axios.get('/api/blogs')
    blogs.value = response.data
  } catch (error) {
    console.error('Failed to fetch blogs:', error)
  }
}

const deleteBlog = async (id) => {
  if (confirm('确定要删除这篇博客吗？')) {
    try {
      await axios.delete(`/api/blogs/${id}`)
      blogs.value = blogs.value.filter(b => b.id !== id)
    } catch (error) {
      console.error('Failed to delete blog:', error)
    }
  }
}

onMounted(fetchBlogs)
</script>

<style>
.blog-list {
  max-width: 1200px;
  margin: 0 auto;
}

.search-bar {
  display: flex;
  gap: 1rem;
  margin-bottom: 2rem;
  flex-wrap: wrap;
}

.search-input {
  flex: 1;
  min-width: 200px;
  padding: 0.75rem 1rem;
  border: 1px solid #ddd;
  border-radius: 8px;
  font-size: 1rem;
  transition: border-color 0.3s;
}

.search-input:focus {
  outline: none;
  border-color: #667eea;
}

.category-select {
  padding: 0.75rem 1rem;
  border: 1px solid #ddd;
  border-radius: 8px;
  font-size: 1rem;
  background: white;
  cursor: pointer;
}

.blog-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 2rem;
}

.blog-card {
  background: white;
  border-radius: 12px;
  padding: 1.5rem;
  box-shadow: 0 2px 8px rgba(0,0,0,0.08);
  transition: transform 0.3s, box-shadow 0.3s;
}

.blog-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 4px 16px rgba(0,0,0,0.12);
}

.blog-category {
  display: inline-block;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 0.25rem 0.75rem;
  border-radius: 20px;
  font-size: 0.8rem;
  margin-bottom: 0.75rem;
}

.blog-title {
  font-size: 1.3rem;
  margin-bottom: 0.75rem;
}

.blog-title a {
  color: #333;
  text-decoration: none;
}

.blog-title a:hover {
  color: #667eea;
}

.blog-excerpt {
  color: #666;
  font-size: 0.95rem;
  line-height: 1.6;
  margin-bottom: 1rem;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.blog-meta {
  display: flex;
  gap: 1rem;
  color: #888;
  font-size: 0.85rem;
  margin-bottom: 1rem;
}

.blog-actions {
  display: flex;
  gap: 0.75rem;
}

.btn {
  padding: 0.5rem 1rem;
  border: none;
  border-radius: 6px;
  font-size: 0.9rem;
  cursor: pointer;
  transition: opacity 0.3s;
  text-decoration: none;
  display: inline-block;
}

.btn:hover {
  opacity: 0.8;
}

.btn-edit {
  background: #667eea;
  color: white;
}

.btn-delete {
  background: #e74c3c;
  color: white;
}

.empty-state {
  text-align: center;
  padding: 4rem;
  color: #888;
}

@media (max-width: 768px) {
  .blog-grid {
    grid-template-columns: 1fr;
  }
}
</style>