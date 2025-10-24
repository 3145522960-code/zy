<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="症状名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入症状名称"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="图片url" prop="imageUrl">
        <el-input
          v-model="queryParams.imageUrl"
          placeholder="请输入图片url"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="创建时间" prop="createdAt">
        <el-date-picker clearable
          v-model="queryParams.createdAt"
          type="date"
          value-format="YYYY-MM-DD"
          placeholder="请选择创建时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="更新时间" prop="updatedAt">
        <el-date-picker clearable
          v-model="queryParams.updatedAt"
          type="date"
          value-format="YYYY-MM-DD"
          placeholder="请选择更新时间">
        </el-date-picker>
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
          v-hasPermi="['system:symptom:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['system:symptom:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['system:symptom:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['system:symptom:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="symptomList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="症状ID" align="center" prop="id" />
      <el-table-column label="症状名称" align="center" prop="name" />
      <el-table-column label="图片url" align="center" prop="imageUrl" >
        <template #default="{ row }">
          <img :src="row.imageUrl" alt="Image" style="width: 100px; height: auto;"/>
        </template>
      </el-table-column>
      <el-table-column label="症状描述" align="center" prop="description" />
      <el-table-column label="症状产生的原因" align="center" prop="cause" />
      <el-table-column label="注意事项" align="center" prop="precautions" />
      <el-table-column label="创建时间" align="center" prop="createdAt" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.createdAt, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="更新时间" align="center" prop="updatedAt" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.updatedAt, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['system:symptom:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['system:symptom:remove']">删除</el-button>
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

    <!-- 添加或修改常见症状对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="symptomRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="症状名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入症状名称" />
        </el-form-item>
        <el-form-item label="图片url" prop="imageUrl">
<!--          <el-input v-model="form.imageUrl" placeholder="请输入图片url" />-->
          <el-upload
              action=""
              name="file"
              list-type="picture"
              v-model:file-list="fileList"
              class="upload-demo"
              :before-upload="beforeUpload"
          >
            <el-button type="primary">上传图片</el-button>

          </el-upload>
        </el-form-item>
        <el-form-item label="症状描述" prop="description">
          <el-input v-model="form.description" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="症状产生的原因" prop="cause">
          <el-input v-model="form.cause" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="注意事项" prop="precautions">
          <el-input v-model="form.precautions" type="textarea" placeholder="请输入内容" />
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

<script setup name="Symptom">
import { listSymptom, getSymptom, delSymptom, addSymptom, updateSymptom,uploadFile } from "@/api/symptom";

const { proxy } = getCurrentInstance();
const fileList = ref([]);
const symptomList = ref([]);
const open = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const title = ref("");

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    name: null,
    imageUrl: null,
    description: null,
    cause: null,
    precautions: null,
    createdAt: null,
    updatedAt: null
  },
  rules: {
    name: [
      { required: true, message: "症状名称不能为空", trigger: "blur" }
    ],
    createdAt: [
      { required: true, message: "创建时间不能为空", trigger: "blur" }
    ],
    updatedAt: [
      { required: true, message: "更新时间不能为空", trigger: "blur" }
    ]
  }
});

const { queryParams, form, rules } = toRefs(data);
/** 上传图片 */
function beforeUpload(file){
  console.log(file)
  console.log("123")
  const formData = new FormData();
  formData.append("file", file);
  uploadFile(formData).then(response => {
    form.value.imageUrl = response.msg;
    fileList.value.push({
      'name': file.name,
      'imageUrl': response.msg
    }) ;
    // console.log(this.fileList)
    // console.log(222)
  })
}
/** 查询常见症状列表 */
function getList() {
  loading.value = true;
  listSymptom(queryParams.value).then(response => {
    symptomList.value = response.rows;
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
    name: null,
    imageUrl: null,
    description: null,
    cause: null,
    precautions: null,
    createdAt: null,
    updatedAt: null
  };
  proxy.resetForm("symptomRef");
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
  title.value = "添加常见症状";
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset();
  const _id = row.id || ids.value
  getSymptom(_id).then(response => {
    form.value = response.data;
    open.value = true;
    title.value = "修改常见症状";
  });
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["symptomRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateSymptom(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功");
          open.value = false;
          getList();
        });
      } else {
        addSymptom(form.value).then(response => {
          proxy.$modal.msgSuccess("新增成功");
          open.value = false;
          getList();
        });
      }
    }
  });
}

/** 删除按钮操作 */
function handleDelete(row) {
  const _ids = row.id || ids.value;
  proxy.$modal.confirm('是否确认删除常见症状编号为"' + _ids + '"的数据项？').then(function() {
    return delSymptom(_ids);
  }).then(() => {
    getList();
    proxy.$modal.msgSuccess("删除成功");
  }).catch(() => {});
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('system/symptom/export', {
    ...queryParams.value
  }, `symptom_${new Date().getTime()}.xlsx`)
}

getList();
</script>
