import { createStore } from 'vuex'

const store = createStore({
  state: {
    user:{}
  },

  // 对变量操作（同步）  页面方法使用commit触发
  mutations: {
    setUser(state, user) {
      state.user = user
    }
  },

  // 对变量操作（异步）
  actions: {
  },
  modules: {
  }
})

export default store
