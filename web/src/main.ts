import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import store from './store'

                                    // #app,选择器，肯定有div id="app"
createApp(App).use(store).use(router).mount('#app')
// Vue CLI初始执行main.ts将内容App.vue渲染到index.html，完成页面显示
