<template>
  <div class="blog-form">
    <h2>编辑博客</h2>
    
    <form @submit.prevent="submitForm" v-if="blog">
      <div class="form-group">
        <label for="title">标题</label>
        <input 
          type="text" 
          id="title" 
          v-model="form.title" 
          required
          placeholder="请输入博客标题"
          class="form-input"
        />
      </div>
      
      <div class="form-group">
        <label for="author">作者</label>
        <input 
          type="text" 
          id="author" 
          v-model="form.author" 
          required
          placeholder="请输入作者姓名"
          class="form-input"
        />
      </div>
      
      <div class="form-group">
        <label for="category">分类</label>
        <select id="category" v-model="form.category" required class="form-input">
          <option value="" disabled>请选择分类</option>
          <option value="前端技术">前端技术</option>
          <option value="后端技术">后端技术</option>
          <option value="人工智能">人工智能</option>
          <option value="云计算">云计算</option>
          <option value="大数据">大数据</option>
          <option value="区块链">区块链</option>
          <option value="数据库">数据库</option>
          <option value="DevOps">DevOps</option>
          <option value="开发工具">开发工具</option>
        </select>
      </div>
      
      <div class="form-group">
        <label for="content">内容</label>
        <textarea 
          id="content" 
          v-model="form.content" 
          required
          rows="10"
          placeholder="请输入博客内容..."
          class="form-textarea"
        ></textarea>
      </div>
      
      <div class="form-actions">
        <router-link :to="`/blog/${blog.id}`" class="btn btn-cancel">取消</router-link>
        <button type="submit" class="btn btn-submit">保存修改</button>
      </div>
    </form>
    
    <div v-else class="loading">
      <p>加载中...</p>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import axios from 'axios'

const route = useRoute()
const router = useRouter()

const blog = ref(null)

const form = reactive({
  title: '',
  author: '',
  category: '',
  content: ''
})

const fetchBlog = async () => {
  try {
    const response = await axios.get(`/api/blogs/${route.params.id}`)
    blog.value = response.data
    form.title = blog.value.title
    form.author = blog.value.author
    form.category = blog.value.category
    form.content = blog.value.content
  } catch (error) {
    console.error('Failed to fetch blog:', error)
  }
}

const submitForm = async () => {
  try {
    await axios.put(`/api/blogs/${route.params.id}`, form)
    router.push(`/blog/${route.params.id}`)
  } catch (error) {
    console.error('Failed to update blog:', error)
    alert('更新博客失败')
  }
}

onMounted(fetchBlog)
</script>

<style>
.blog-form {
  max-width: 700px;
  margin: 0 auto;
}

.blog-form h2 {
  font-size: 1.8rem;
  margin-bottom: 2rem;
  text-align: center;
}

.form-group {
  margin-bottom: 1.5rem;
}

.form-group label {
  display: block;
  margin-bottom: 0.5rem;
  font-weight: 600;
  color: #333;
}

.form-input {
  width: 100%;
  padding: 0.75rem 1rem;
  border: 1px solid #ddd;
  border-radius: 8px;
  font-size: 1rem;
  transition: border-color 0.3s;
}

.form-input:focus {
  outline: none;
  border-color: #667eea;
}

.form-textarea {
  width: 100%;
  padding: 0.75rem 1rem;
  border: 1px solid #ddd;
  border-radius: 8px;
  font-size: 1rem;
  resize: vertical;
  transition: border-color 0.3s;
}

.form-textarea:focus {
  outline: none;
  border-color: #667eea;
}

.form-actions {
  display: flex;
  gap: 1rem;
  justify-content: flex-end;
  margin-top: 2rem;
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

.btn-cancel {
  background: #f0f0f0;
  color: #333;
}

.btn-submit {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.loading {
  text-align: center;
  padding: 4rem;
  color: #888;
}

@media (max-width: 768px) {
  .form-actions {
    justify-content: center;
    flex-wrap: wrap;
  }
}
</style>