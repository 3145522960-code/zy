<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="症状ID" prop="symptomId">
        <el-input
          v-model="queryParams.symptomId"
          placeholder="请输入症状ID"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="中药材ID" prop="herbId">
        <el-input
          v-model="queryParams.herbId"
          placeholder="请输入中药材ID"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="Plus"
          @click="handleAdd"
          v-hasPermi="['system:herb:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['system:herb:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['system:herb:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['system:herb:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="herbList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="症状ID" align="center" prop="symptomId" />
      <el-table-column label="症状名称" align="center" prop="symptomName" />
      <el-table-column label="中药材ID" align="center" prop="herbId" />
      <el-table-column label="中药材名称" align="center" prop="herbName" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['system:herb:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['system:herb:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改症状关联药材对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="herbRef" :model="form" :rules="rules" label-width="80px">

        <el-form-item label="症状ID" prop="symptomId">
<!--          <el-input v-model="form.symptomId" placeholder="请输入症状ID" />-->
          <el-select
              v-model="value"

              filterable
              remote
              reserve-keyword
              placeholder="请选择"
              :remote-method="remoteMethod"
              :loading="loading"
              style="width: 240px"
          >
            <el-option

                @click="getSymptomId(item.id)"
                v-for="item in symptomList"
                :key="item.value"
                :label="item.name"
                :value="item.name"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="中药材ID" prop="herbId">
<!--          <el-input v-model="form.herbId" placeholder="请输入中药材ID" />-->

          <el-select
              v-model="materialIds"
              multiple

              filterable
              remote
              reserve-keyword
              :loading="loading"
              placeholder="Select"
              style="width: 240px"
              @remove-tag="removeTest"

          >
            <el-option @click="testmaterialIds"
                v-for="item in materialList"
                :key="item.value"
                :label="item.name"
                :value="item.id"
            />
          </el-select>

        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Herb">
import { listHerb, getHerb, delHerb, addHerb, updateHerb ,listSymptom,listMaterial,addRelationData} from "@/api/herb";
import { onMounted, ref } from 'vue'
const { proxy } = getCurrentInstance();
const value = ref()
const valueMaterial = ref([])
const materialIds = ref([])
const materialList = ref([])
const symptomId = ref()


const herbList = ref([]);
const open = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const title = ref("");
// 症状内容列表
const symptomList = ref([])



const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    symptomId: null,
    herbId: null
  },
  rules: {

  }
});

const { queryParams, form, rules } = toRefs(data);
function removeTest(){
  console.log(materialIds.value)

}
function  testmaterialIds(){
  console.log(materialIds.value)
}

function getSymptomId(id){
  symptomId.value = id
}

/** 添加数据到关联表中 */
function insertDataRelation(){

}






/** 查询药材列表 */
function getListMaterial() {
  loading.value = true;
  listMaterial().then(response => {
    materialList.value = response.data
  });
}


/** 查询症状列表 */
function getListSymptom() {
  loading.value = true;
  listSymptom().then(response => {
    console.log(response.data)
    symptomList.value = response.data
  });
}



/** 查询症状关联药材列表 */
function getList() {
  loading.value = true;
  listHerb(queryParams.value).then(response => {
    herbList.value = response.rows;
    total.value = response.total;
    loading.value = false;
  });
}

// 取消按钮
function cancel() {
  open.value = false;
  reset();
}

// 表单重置
function reset() {
  form.value = {
    id: null,
    symptomId: null,
    herbId: null
  };
  proxy.resetForm("herbRef");
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1;
  getList();
}

/** 重置按钮操作 */
function resetQuery() {
  proxy.resetForm("queryRef");
  handleQuery();
}

// 多选框选中数据
function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
function handleAdd() {
  reset();
  open.value = true;
  title.value = "添加症状关联药材";
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset();
  const _id = row.id || ids.value
  getHerb(_id).then(response => {
    form.value = response.data;
    open.value = true;
    title.value = "修改症状关联药材";
  });
}

/** 提交按钮 */
function submitForm() {

  //症状id

  //对应的药材id 多个，数组形式

  loading.value = true;
  addRelationData({
    symptomId: symptomId.value,
    materialIds: materialIds.value
  }).then(response => {
    if(response.code === 200){
      proxy.$modal.msgSuccess("成功");
      open.value = false;
      getList()
    }else{

    }
  });
  // insertDataRelation()
  // proxy.$refs["herbRef"].validate(valid => {
  //   if (valid) {
  //     if (form.value.id != null) {
  //       updateHerb(form.value).then(response => {
  //         proxy.$modal.msgSuccess("修改成功");
  //         open.value = false;
  //         getList();
  //       });
  //     } else {
  //       addHerb(form.value).then(response => {
  //         proxy.$modal.msgSuccess("新增成功");
  //         open.value = false;
  //         // getList();
  //       });
  //     }
  //   }
  // });
}

/** 删除按钮操作 */
function handleDelete(row) {
  const _ids = row.id || ids.value;
  proxy.$modal.confirm('是否确认删除症状关联药材编号为"' + _ids + '"的数据项？').then(function() {
    return delHerb(_ids);
  }).then(() => {
    getList();
    proxy.$modal.msgSuccess("删除成功");
  }).catch(() => {});
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('system/herb/export', {
    ...queryParams.value
  }, `herb_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getListSymptom();
  getListMaterial();
})
getList();
</script>
