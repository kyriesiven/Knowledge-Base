<template>
  <a-layout>
    <a-layout-content
        :style="{ background: '#fff', padding: '24px', margin: 0, minHeight: '280px' }"
    >
      <p>
        <a-form layout="inline" :model="param">
          <a-form-item>
            <a-input v-model:value="param.name" placeholder="名称">
            </a-input>
          </a-form-item>
          <a-form-item>
            <a-button type="primary" @click="handleQuery({page: 1, size: pagination.pageSize})">
              查询
            </a-button>
          </a-form-item>
          <a-form-item>
            <a-button type="primary" @click="add()">
              新增
            </a-button>
          </a-form-item>
        </a-form>
      </p>
      <a-table
          :columns="columns"
          :row-key="record => record.id"
          :data-source="categorys"
          :pagination="pagination"
          :loading="loading"
          @change="handleTableChange"
      >
        <template #cover="{ text: cover }">
          <img v-if="cover" :src="cover" alt="avatar" />
        </template>
        <template v-slot:action="{ text, record }">
          <a-space size="small">
            <a-button type="primary" @click="edit(record)">
              编辑
            </a-button>
            <a-popconfirm
                title="删除后不可恢复，确认删除?"
                ok-text="是"
                cancel-text="否"
                @confirm="handleDelete(record.id)"
            >
              <a-button type="danger">
                删除
              </a-button>
            </a-popconfirm>
          </a-space>
        </template>
      </a-table>
    </a-layout-content>
  </a-layout>
  <a-modal
      title="分类表单"
      v-model:visible="modalVisible"
      :confirm-loading="modalLoading"
      @ok="handleModalOk"
  >
    <a-form :model="category" :label-col="{ span: 6 }" :wrapper-col="{ span: 18 }">
      <a-form-item label="名称">
        <a-input v-model:value="category.name" />
      </a-form-item>
      <a-form-item label="父分类">
        <a-input v-model:value="category.parent" />
      </a-form-item>
      <a-form-item label="顺序">
        <a-input v-model:value="category.sort" />
      </a-form-item>
    </a-form>
  </a-modal>
</template>

<script lang="ts">
import { defineComponent, onMounted, ref } from 'vue';
import axios from 'axios';
import {message} from 'ant-design-vue';
import {Tool} from '@/until/tool';

export default defineComponent({
  name: 'AdminCategory',
  setup() {
    const param:any = ref({});
    param.value = {};
    const categorys:any = ref();
    const pagination:any = ref({
      current: 1,
      pageSize: 10,
      total: 0
    });
    const loading:any = ref(false);

    const columns:any = [
      {
        title: '名称',
        dataIndex: 'name'
      },
      {
        title: '父分类',
        key: 'parent',
        dataIndex: 'parent'
      },
      {
        title: '顺序',
        dataIndex: 'sort'
      },
      {
        title: 'Action',
        key: 'action',
        slots: { customRender: 'action' }
      }
    ];

    /**
     * 数据查询
     **/
    const handleQuery = (p: any) => {
      loading.value = true;
      axios.get("/category/list", {
        params:{
          page: p.page,
          size: p.size,
          name: param.value.name
        }
      }).then((response) => {
        loading.value = false;
        const data = response.data;
        if (data.success){
          categorys.value = data.content.list;  // list即后端返回数据中content下的list

          // 重置分页按钮
          pagination.value.current = p.page;
          pagination.value.total = data.content.total;
        } else {
          message.error(data.message);
        }


      });
    };

    /**
     * 表格点击页码时触发
     */
    const handleTableChange = (pagination: any) => {
      console.log("看看自带的分页参数都有啥：" + pagination);
      handleQuery({
        page: pagination.current,
        size: pagination.pageSize
      });
    };


    // -------- 表单 ---------
    const category:any = ref({});
    const modalVisible:any = ref(false);     // 模态框是否可见
    const modalLoading:any = ref(false);     // 模态框加载状态
    const handleModalOk = () => {
      modalLoading.value = true;
      axios.post("category/save", category.value).then((response) => {
        modalLoading.value = false;
        const data = response.data;  // data = commonResp
        if (data.success){
          modalVisible.value = false;


          // 重新加载列表
          handleQuery({
            /**
             * page size与后端传入参数一致
             *
             */
            // 重新查询当前这个分页组件，所在的这个页码
            page: pagination.value.current,
            size: pagination.value.pageSize
          });
        }else {
          message.error(data.message);
        }
      })
    };

    /**
     * 编辑
     */
    const edit:any = (record: any) => {
      modalVisible.value = true;
      category.value = Tool.copy(record)
    };

    /**
     * 新增
     */
    const add:any = () => {
      modalVisible.value = true;
      category.value = {};
    };

    /**
     * 删除
     */
    const handleDelete:any = (id: number) => {
      axios.delete("category/delete" + id).then((response) => {
        const data = response.data;  // data = commonResp
        if (data.success) {
          // 重新加载列表
          handleQuery({
            /**
             * page size与后端传入参数一致
             *
             */
            // 重新查询当前这个分页组件，所在的这个页码
            page: pagination.value.current,
            size: pagination.value.pageSize
          });
        }
      });
    };

    onMounted(() => {
      handleQuery({
        /**
         * page size与后端传入参数一致
         *
         */
        // 初始页面为1
        page: 1,
        size: pagination.value.pageSize
      });
    });

    return {
      // 表格
      param,
      categorys,
      pagination,
      columns,
      loading,
      handleTableChange,
      handleQuery,

      // 操作
      edit,  // 修改
      add,   // 新增

      // 表单
      category,
      modalVisible,
      modalLoading,
      handleModalOk,

      handleDelete
    }
  }
});
</script>

<style scoped>
img {
  width: 50px;
  height: 50px;
}
</style>