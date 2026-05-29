import { createRouter, createWebHistory } from 'vue-router'
import { useAdminAuthStore } from '../stores/adminAuth'
import { useUserAuthStore } from '../stores/userAuth'

const AdminLayout = () => import('../layouts/AdminLayout.vue')
const UserLayout = () => import('../layouts/UserLayout.vue')
const AdminLogin = () => import('../views/admin/AdminLogin.vue')
const AdminDashboard = () => import('../views/admin/AdminDashboard.vue')
const EmployeeList = () => import('../views/admin/EmployeeList.vue')
const CategoryList = () => import('../views/admin/CategoryList.vue')
const DishList = () => import('../views/admin/DishList.vue')
const DishForm = () => import('../views/admin/DishForm.vue')
const SetmealList = () => import('../views/admin/SetmealList.vue')
const SetmealForm = () => import('../views/admin/SetmealForm.vue')
const OrderList = () => import('../views/admin/OrderList.vue')
const ReportDashboard = () => import('../views/admin/ReportDashboard.vue')
const UserLogin = () => import('../views/user/UserLogin.vue')
const UserHome = () => import('../views/user/UserHome.vue')
const UserCart = () => import('../views/user/UserCart.vue')
const Checkout = () => import('../views/user/Checkout.vue')
const AddressList = () => import('../views/user/AddressList.vue')
const AddressForm = () => import('../views/user/AddressForm.vue')
const UserOrderList = () => import('../views/user/UserOrderList.vue')
const UserOrderDetail = () => import('../views/user/UserOrderDetail.vue')

const routes = [
  { path: '/', redirect: '/admin/login' },
  { path: '/admin/login', component: AdminLogin },
  {
    path: '/admin',
    component: AdminLayout,
    meta: { requiresAdminAuth: true },
    redirect: '/admin/dashboard',
    children: [
      { path: 'dashboard', component: AdminDashboard, meta: { title: '工作台' } },
      { path: 'employees', component: EmployeeList, meta: { title: '员工管理' } },
      { path: 'categories', component: CategoryList, meta: { title: '分类管理' } },
      { path: 'dishes', component: DishList, meta: { title: '菜品管理' } },
      { path: 'dishes/new', component: DishForm, meta: { title: '新增菜品' } },
      { path: 'dishes/:id/edit', component: DishForm, meta: { title: '编辑菜品' } },
      { path: 'setmeals', component: SetmealList, meta: { title: '套餐管理' } },
      { path: 'setmeals/new', component: SetmealForm, meta: { title: '新增套餐' } },
      { path: 'setmeals/:id/edit', component: SetmealForm, meta: { title: '编辑套餐' } },
      { path: 'orders', component: OrderList, meta: { title: '订单管理' } },
      { path: 'reports', component: ReportDashboard, meta: { title: '数据统计' } }
    ]
  },
  { path: '/user/login', component: UserLogin },
  {
    path: '/user',
    component: UserLayout,
    redirect: '/user/home',
    children: [
      { path: 'home', component: UserHome, meta: { title: '点餐' } },
      { path: 'cart', component: UserCart, meta: { title: '购物车', requiresUserAuth: true } },
      { path: 'checkout', component: Checkout, meta: { title: '确认订单', requiresUserAuth: true } },
      { path: 'addresses', component: AddressList, meta: { title: '地址管理', requiresUserAuth: true } },
      { path: 'addresses/new', component: AddressForm, meta: { title: '新增地址', requiresUserAuth: true } },
      { path: 'addresses/:id/edit', component: AddressForm, meta: { title: '编辑地址', requiresUserAuth: true } },
      { path: 'orders', component: UserOrderList, meta: { title: '订单', requiresUserAuth: true } },
      { path: 'orders/:id', component: UserOrderDetail, meta: { title: '订单详情', requiresUserAuth: true } }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior: () => ({ top: 0 })
})

router.beforeEach((to) => {
  if (to.meta.requiresAdminAuth) {
    const auth = useAdminAuthStore()
    if (!auth.isLoggedIn) return '/admin/login'
  }
  if (to.meta.requiresUserAuth) {
    const auth = useUserAuthStore()
    if (!auth.isLoggedIn) return '/user/login'
  }
  document.title = `${to.meta.title || '苍穹外卖'} - 苍穹外卖`
  return true
})

export default router
