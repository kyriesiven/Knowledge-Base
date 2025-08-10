import { createStore } from 'vuex'

declare let SessionStorage: any;
const USER = "USER";

const store:any = createStore({
  state: {
    user: SessionStorage.get(USER) || {}
  },

  // 对变量操作（同步）  页面方法使用commit触发
  mutations: {
    setUser(state, user) {
      state.user = user
      SessionStorage.set(USER, user)
    }
  },

  // 对变量操作（异步）
  actions: {
  },
  modules: {
  }
})

export default store;
