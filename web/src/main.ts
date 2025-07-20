import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import store from './store'
import Antd from 'ant-design-vue'  // 导入整个组件库的 JavaScript 逻辑
import 'ant-design-vue/dist/antd.css'  // 全局 CSS 样式文件
import * as Icons from '@ant-design/icons-vue'  // 图标

                                    // #app,选择器，肯定有div id="app"
const app = createApp(App);
app.use(store).use(router).use(Antd).mount('#app');
// Vue CLI初始执行main.ts将内容App.vue渲染到index.html，完成页面显示

// 全局使用图标
const icons: any = Icons;
for (const i in icons) {
    app.component(i, icons[i])
}
