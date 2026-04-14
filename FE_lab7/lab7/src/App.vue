<template>
  <div class="container mt-4">
    <h2 class="text-center text-primary fw-bold mb-4">HỆ THỐNG QUẢN LÝ (LAB 7)</h2>

    <ul class="nav nav-tabs" id="myTab" role="tablist">
      <li class="nav-item" role="presentation">
        <button class="nav-link active fw-bold" data-bs-toggle="tab" data-bs-target="#category" type="button">1. Loại Hàng</button>
      </li>
      <li class="nav-item" role="presentation">
        <button class="nav-link fw-bold" data-bs-toggle="tab" data-bs-target="#product" type="button">2. Sản Phẩm</button>
      </li>
      <li class="nav-item" role="presentation">
        <button class="nav-link fw-bold" data-bs-toggle="tab" data-bs-target="#user" type="button">3. Người Dùng</button>
      </li>
    </ul>

    <div class="tab-content border border-top-0 p-4 bg-white shadow-sm rounded-bottom" id="myTabContent">
      
      <div class="tab-pane fade show active" id="category">
        <div class="row">
          <div class="col-md-4">
            <h5 class="text-secondary fw-bold">Thông tin Loại Hàng</h5>
            <input v-model="category.id" :disabled="editMode.category" class="form-control mb-2" placeholder="Mã loại (VD: L01)">
            <input v-model="category.name" class="form-control mb-3" placeholder="Tên loại hàng">
            <button @click="saveCategory" class="btn btn-primary me-2">{{ editMode.category ? 'Cập nhật' : 'Thêm mới' }}</button>
            <button @click="resetCategory" class="btn btn-secondary">Làm mới</button>
          </div>
          <div class="col-md-8">
            <table class="table table-hover align-middle">
              <thead class="table-dark"><tr><th>Mã Loại</th><th>Tên Loại</th><th>Thao tác</th></tr></thead>
              <tbody>
                <tr v-for="c in categories" :key="c.id">
                  <td class="fw-bold">{{ c.id }}</td><td>{{ c.name }}</td>
                  <td>
                    <button @click="editCategory(c)" class="btn btn-sm btn-warning me-1">Sửa</button>
                    <button @click="deleteCategory(c.id)" class="btn btn-sm btn-danger">Xóa</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>

      <div class="tab-pane fade" id="product">
        <div class="row">
          <div class="col-md-4">
            <h5 class="text-secondary fw-bold">Thông tin Sản Phẩm</h5>
            <input v-model="product.id" :disabled="editMode.product" class="form-control mb-2" placeholder="Mã SP (VD: SP01)">
            <input v-model="product.name" class="form-control mb-2" placeholder="Tên sản phẩm">
            <input v-model="product.price" type="number" class="form-control mb-2" placeholder="Giá tiền">
            <input v-model="product.date" type="date" class="form-control mb-2">
            
            <select v-model="product.categoryId" class="form-select mb-3">
              <option value="" disabled>-- Chọn loại hàng --</option>
              <option v-for="c in categories" :key="c.id" :value="c.id">{{ c.name }}</option>
            </select>

            <button @click="saveProduct" class="btn btn-primary me-2">{{ editMode.product ? 'Cập nhật' : 'Thêm mới' }}</button>
            <button @click="resetProduct" class="btn btn-secondary">Làm mới</button>
          </div>
          <div class="col-md-8">
            <table class="table table-hover align-middle">
              <thead class="table-dark"><tr><th>Mã SP</th><th>Tên</th><th>Giá</th><th>Ngày Nhập</th><th>Mã Loại</th><th>Thao tác</th></tr></thead>
              <tbody>
                <tr v-for="p in products" :key="p.id">
                  <td class="fw-bold">{{ p.id }}</td><td>{{ p.name }}</td>
                  <td><span class="badge bg-success">{{ p.price }}</span></td>
                  <td>{{ p.date }}</td><td>{{ p.categoryId }}</td>
                  <td>
                    <button @click="editProduct(p)" class="btn btn-sm btn-warning me-1">Sửa</button>
                    <button @click="deleteProduct(p.id)" class="btn btn-sm btn-danger">Xóa</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>

      <div class="tab-pane fade" id="user">
        <div class="row">
          <div class="col-md-4">
            <h5 class="text-secondary fw-bold">Thông tin Người Dùng</h5>
            <input v-model="user.username" :disabled="editMode.user" class="form-control mb-2" placeholder="Tên đăng nhập">
            <input v-model="user.password" type="password" class="form-control mb-2" placeholder="Mật khẩu">
            <input v-model="user.fullname" class="form-control mb-2" placeholder="Họ và tên">
            
            <div class="mb-2">
              <label class="me-3 fw-bold">Vai trò:</label>
              <input type="radio" v-model="user.role" value="USER" class="me-1"> USER
              <input type="radio" v-model="user.role" value="ADMIN" class="ms-3 me-1"> ADMIN
            </div>
            
            <div class="mb-3">
              <input type="checkbox" v-model="user.enabled" class="me-2"> Hoạt động (Enabled)
            </div>

            <button @click="saveUser" class="btn btn-primary me-2">{{ editMode.user ? 'Cập nhật' : 'Thêm mới' }}</button>
            <button @click="resetUser" class="btn btn-secondary">Làm mới</button>
          </div>
          <div class="col-md-8">
            <table class="table table-hover align-middle">
              <thead class="table-dark"><tr><th>Username</th><th>Họ Tên</th><th>Vai trò</th><th>Trạng thái</th><th>Thao tác</th></tr></thead>
              <tbody>
                <tr v-for="u in users" :key="u.username">
                  <td class="fw-bold">{{ u.username }}</td><td>{{ u.fullname }}</td>
                  <td><span class="badge bg-info text-dark">{{ u.role }}</span></td>
                  <td><span :class="u.enabled ? 'text-success fw-bold' : 'text-danger fw-bold'">{{ u.enabled ? 'Active' : 'Locked' }}</span></td>
                  <td>
                    <button @click="editUser(u)" class="btn btn-sm btn-warning me-1">Sửa</button>
                    <button @click="deleteUser(u.username)" class="btn btn-sm btn-danger">Xóa</button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>

    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import axios from 'axios';

// URL của Spring Boot Backend
const HOST = "http://localhost:8080/api";

// --- CÁC BIẾN LƯU DỮ LIỆU ---
const categories = ref([]);
const products = ref([]);
const users = ref([]);

const category = ref({ id: '', name: '' });
const product = ref({ id: '', name: '', price: 0, date: '', categoryId: '' });
const user = ref({ username: '', password: '', fullname: '', enabled: true, role: 'USER' });

const editMode = ref({ category: false, product: false, user: false });

// --- HÀM XỬ LÝ CHUNG ---
const fetchData = async (endpoint, stateRef) => {
  try {
    const res = await axios.get(`${HOST}/${endpoint}`);
    stateRef.value = res.data;
  } catch (err) { 
    console.error(`Lỗi tải ${endpoint}:`, err); 
    // Nếu lỗi 401 thì báo do chưa cấu hình SecurityConfig
    if(err.response && err.response.status === 401) alert("Lỗi 401: Backend chưa mở khóa bảo mật SecurityConfig!");
  }
};

const saveData = async (endpoint, item, idField, modeKey) => {
  if (!item[idField]) return alert("Vui lòng nhập ID/Username!");
  try {
    if (editMode.value[modeKey]) {
      await axios.put(`${HOST}/${endpoint}/${item[idField]}`, item);
      alert("Cập nhật thành công!");
    } else {
      await axios.post(`${HOST}/${endpoint}`, item);
      alert("Thêm mới thành công!");
    }
  } catch (err) { alert("Lỗi lưu dữ liệu! (Có thể ID đã tồn tại)"); }
};

const deleteData = async (endpoint, id) => {
  if (!confirm(`Bạn chắc chắn muốn xóa ${id}?`)) return;
  try {
    await axios.delete(`${HOST}/${endpoint}/${id}`);
    alert("Xóa thành công!");
  } catch (err) { alert("Không thể xóa (Do ràng buộc khóa ngoại)"); }
};

// --- XỬ LÝ TỪNG TAB ---
const loadCategories = () => fetchData('categories', categories);
const saveCategory = async () => { await saveData('categories', category.value, 'id', 'category'); loadCategories(); resetCategory(); };
const editCategory = (item) => { category.value = { ...item }; editMode.value.category = true; };
const deleteCategory = async (id) => { await deleteData('categories', id); loadCategories(); };
const resetCategory = () => { category.value = { id: '', name: '' }; editMode.value.category = false; };

const loadProducts = () => fetchData('products', products);
const saveProduct = async () => { await saveData('products', product.value, 'id', 'product'); loadProducts(); resetProduct(); };
const editProduct = (item) => { product.value = { ...item }; editMode.value.product = true; };
const deleteProduct = async (id) => { await deleteData('products', id); loadProducts(); };
const resetProduct = () => { product.value = { id: '', name: '', price: 0, date: '', categoryId: '' }; editMode.value.product = false; };

const loadUsers = () => fetchData('users', users);
const saveUser = async () => { await saveData('users', user.value, 'username', 'user'); loadUsers(); resetUser(); };
const editUser = (item) => { user.value = { ...item }; editMode.value.user = true; };
const deleteUser = async (id) => { await deleteData('users', id); loadUsers(); };
const resetUser = () => { user.value = { username: '', password: '', fullname: '', enabled: true, role: 'USER' }; editMode.value.user = false; };

// Tự động tải dữ liệu khi mở web
onMounted(() => {
  loadCategories();
  loadProducts();
  loadUsers();
});
</script>

<style scoped>
body { background-color: #f8f9fa; }
.nav-tabs .nav-link { color: #495057; cursor: pointer; }
.nav-tabs .nav-link.active { color: #0d6efd; border-bottom-color: transparent; }
</style>