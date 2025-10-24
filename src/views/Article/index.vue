<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
<!--      <el-form-item label="分类ID" prop="categoryId">-->
<!--        <el-input-->
<!--          v-model="queryParams.categoryId"-->
<!--          placeholder="请输入分类ID"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
      <el-form-item label="文章标题" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入文章标题"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
<!--      <el-form-item label="文章图片URL" prop="imageUrl">-->
<!--        <el-input-->
<!--          v-model="queryParams.imageUrl"-->
<!--          placeholder="请输入文章图片URL"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
<!--      <el-form-item label="文章视频URL" prop="videoUrl">-->
<!--        <el-input-->
<!--          v-model="queryParams.videoUrl"-->
<!--          placeholder="请输入文章视频URL"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
      <el-form-item label="作者ID" prop="authorId">
        <el-input
          v-model="queryParams.authorId"
          placeholder="请输入作者ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
<!--      <el-form-item label="点赞数量" prop="likeCount">-->
<!--        <el-input-->
<!--          v-model="queryParams.likeCount"-->
<!--          placeholder="请输入点赞数量"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
<!--      <el-form-item label="收藏数量" prop="favoriteCount">-->
<!--        <el-input-->
<!--          v-model="queryParams.favoriteCount"-->
<!--          placeholder="请输入收藏数量"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
<!--      -->
<!--      <el-form-item label="浏览次数" prop="views">-->
<!--        <el-input-->
<!--          v-model="queryParams.views"-->
<!--          placeholder="请输入浏览次数"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="ArticleList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="文章ID" align="center" prop="id" />
      <el-table-column label="分类ID" align="center" prop="categoryId" >
        <template #default="{ row }">
          <span v-if="row.categoryId === 1">资讯</span>
          <span v-else-if="row.categoryId === 2">中医</span>
          <span v-else-if="row.categoryId === 3">药材</span>
          <span v-else-if="row.categoryId === 4">食谱</span>
          <span v-else>健康小常识</span>
        </template>
      </el-table-column>
      <el-table-column label="文章标题" align="center" prop="title" />
      <el-table-column label="文章内容" align="center" prop="content" >
        <template #default="{ row }">
          <span>{{ row.content.length > 20 ? row.content.substring(0, 20) + '...' : row.content }}</span>
        </template>
      </el-table-column>
      <el-table-column label="文章图片URL" align="center" prop="imageUrl" >
        <template #default="{ row }">
          <img :src="row.imageUrl" alt="Image" style="width: 100px; height: auto;"/>
        </template>
      </el-table-column>
      <el-table-column label="文章视频URL" align="center" prop="videoUrl" >
        <template #default="{ row }">
          <video
              :src="row.videoUrl"
          controls
          width="100"
          height="100"
          >
          </video>
        </template>
      </el-table-column>
      <el-table-column label="作者ID" align="center" prop="authorId" />
<!--      <el-table-column label="点赞数量" align="center" prop="likeCount" />-->
<!--      <el-table-column label="收藏数量" align="center" prop="favoriteCount" />-->
      <el-table-column label="发布日期" align="center" prop="publishDate" width="180">
        <template v-slot="scope">
          <span>{{ parseTime(scope.row.publishDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
<!--      <el-table-column label="浏览次数" align="center" prop="views" />-->
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template v-slot="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:Article:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:Article:remove']"
          >删除</el-button>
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

    <!-- 添加或修改文章对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <!-- 分类ID 下拉框 -->
        <el-form-item label="分类ID" prop="categoryId">
          <el-select v-model="form.categoryId" placeholder="请选择分类ID">
            <!-- 遍历 options 数组 -->
            <el-option
                v-for="item in categoryOptions"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="文章标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入文章标题" />
        </el-form-item>
        <el-form-item label="文章内容">
          <editor v-model="form.content" :min-height="192"/>
        </el-form-item>
        <el-form-item label="文章图片URL" prop="imageUrl">
<!--          <el-input v-model="form.imageUrl" placeholder="请输入文章图片URL" />-->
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
        <el-form-item label="文章视频URL" prop="videoUrl">
<!--          <el-input v-model="form.videoUrl" placeholder="请输入文章视频URL" >-->
<!--            -->
<!--          </el-input>-->
          <el-upload
              action=""
              name="file"
              list-type="text"
              v-model:file-list="fileListVideo"
              class="upload-demo"
              :before-upload="beforeUploadVideo"

          >
            <el-button type="primary">上传视频</el-button>
          </el-upload>
        </el-form-item>
        <el-form-item label="作者ID" prop="authorId">
          <el-input v-model="this.userId" placeholder="请输入作者ID" />
        </el-form-item>
<!--        <el-form-item label="点赞数量" prop="likeCount">-->
<!--          <el-input v-model="form.likeCount" placeholder="请输入点赞数量" />-->
<!--        </el-form-item>-->
<!--        <el-form-item label="收藏数量" prop="favoriteCount">-->
<!--          <el-input v-model="form.favoriteCount" placeholder="请输入收藏数量" />-->
<!--        </el-form-item>-->
        <el-form-item label="发布日期" prop="publishDate">
          <el-date-picker clearable
            v-model="form.publishDate"
            type="date"

            placeholder="请选择发布日期">
          </el-date-picker>
        </el-form-item>
<!--        <el-form-item label="浏览次数" prop="views">-->
<!--          <el-input v-model="form.views" placeholder="请输入浏览次数" />-->
<!--        </el-form-item>-->
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listArticle, getArticle, delArticle, addArticle, updateArticle, uploadFile,uploadFileVideo ,categoryData} from "@/api/Article";
import store from "../../store/index.js";
import useUserStore from "../../store/modules/user.js";
export default {
  name: "Article",
  data() {
    return {
      categoryOptions:[],
      userId:null,
      fileListVideo: [],
      fileList:[

      ],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 文章表格数据
      ArticleList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        categoryId: null,
        title: null,
        content: null,
        imageUrl: null,
        videoUrl: null,
        authorId: null,
        likeCount: null,
        favoriteCount: null,
        publishDate: null,
        views: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        categoryId: [
          { required: true, message: "分类ID不能为空", trigger: "blur" }
        ],
        title: [
          { required: true, message: "文章标题不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
    this.userIdMethod();
    this.categoryList();
  },
  methods: {
    /** 获取分类列表 */
    categoryList(){
      categoryData().then(response => {
        console.log("123")
        console.log( response.rows)
        this.categoryOptions = response.rows
      })
    },




    userIdMethod() {
      const user = useUserStore()
      console.log(user.id) // 假设后端返回的字段是 userId
      this.userId = user.id
    },
    /** 上传视频文件 */
    beforeUploadVideo(file){
      console.log("选择的视频文件：", file);
      const formData = new FormData();
      formData.append("file", file); // 将视频文件添加到 formData

      uploadFileVideo(formData).then(response => {
        // 假设后端返回的 msg 字段为视频 URL
        this.form.videoUrl = response.msg;

        // 将上传的视频文件信息添加到视频列表中
        this.fileListVideo.push({
          name: file.name,
          videoUrl: response.msg // 这里使用视频文件的 URL
        });

        console.log("视频文件列表：", this.fileListVideo);
      }).catch(error => {
        console.error("视频上传失败：", error);
      });
    },
    /** 上传文件 */
    beforeUpload(file){
      console.log(file)
      console.log("123")
      const formData = new FormData();
      formData.append("file", file);
      uploadFile(formData).then(response => {
        this.form.imageUrl = response.msg;
        this.fileList.push({
          'name': file.name,
          'imageUrl': response.msg
        }) ;
        console.log(this.fileList)
      })
    },

    /** 查询文章列表 */
    getList() {
      this.loading = true;
      listArticle(this.queryParams).then(response => {
        this.ArticleList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        categoryId: null,
        title: null,
        content: null,
        imageUrl: null,
        videoUrl: null,
        authorId: null,
        likeCount: null,
        favoriteCount: null,
        publishDate: null,
        views: null
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加文章";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getArticle(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改文章";
      });
    },
    /** 提交按钮 */
    submitForm() {
      if (this.form.startTime) {
        this.form.startTime = this.formatDate(this.form.startTime); // 转换为 yyyy-MM-dd 格式
      }
      if (this.form.endTime) {
        this.form.endTime = this.formatDate(this.form.endTime); // 转换为 yyyy-MM-dd 格式
      }
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateArticle(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addArticle(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除文章编号为"' + ids + '"的数据项？').then(function() {
        return delArticle(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/Article/export', {
        ...this.queryParams
      }, `Article_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
