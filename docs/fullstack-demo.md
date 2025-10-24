# 全栈联调演示指南

本文档说明如何在同一台开发机器上同时运行 `main` 分支（后端）与 `qianduan` 分支（前端），完成若依框架的全栈演示。

## 目录结构与 Git 准备

为了在本地同时启用两个分支，推荐使用 `git worktree`：

```bash
# 克隆仓库作为后端目录
git clone https://github.com/3145522960-code/zy.git zy-backend
cd zy-backend

# 检出 main 分支（默认即 main）并创建前端工作树
git worktree add ../zy-frontend qianduan
```

上述命令完成后：

- `zy-backend/` 保存 `main` 分支代码，用于启动 Spring Boot 后端；
- `zy-frontend/` 是 `qianduan` 分支快照，用于启动 Vite + Vue3 前端。

> 也可以选择克隆两次仓库，效果等同，但 `worktree` 能节省磁盘空间。

## 启动后端（`main` 分支）

1. **安装依赖环境**：`JDK 8+`、`Maven 3.6+`、`MySQL 5.7/8.0`、`Redis`。
2. **初始化数据库**：在 `zy-backend/sql/` 目录中找到最新的 `ry_*.sql`，导入到 MySQL 创建的数据库（默认库名 `ry-vue`）。
3. **修改配置**：按照本地数据库与 Redis 的实际地址，编辑 `zy-backend/src/main/resources/application-druid.yml` 与 `application.yml`。
4. **构建并运行**：

```bash
cd zy-backend
mvn clean package -DskipTests
java -jar target/ruoyi-admin.jar
```

后端默认监听 `http://localhost:8080`，并暴露 REST 接口供前端调用。

## 启动前端（`qianduan` 分支）

1. 打开 `zy-frontend` 工作树目录并安装依赖：

```bash
cd ../zy-frontend
npm install  # 或 pnpm install / yarn
```

2. 根据后端真实地址调整接口代理。开发环境中，`VITE_APP_BASE_API` 默认指向 `/dev-api`，并通过 `vite.config.js` 将其转发至 `http://localhost:8080`，与后端默认端口一致。如需修改，可同步调整环境变量与代理目标。  
3. 启动 Vite 本地服务：

```bash
npm run dev
```

Vite 会在 `http://localhost:80`（或命令行提示的端口）提供前端页面，并把 API 请求代理到后端。

## 联调验证

1. 在浏览器访问前端地址，使用内置账号（如 `admin/admin123`）登录。
2. 登录成功后即可浏览菜单、发起 CRUD 请求、体验若依平台能力。
3. 如遇接口报错，可检查：
   - 后端是否启动成功，8080 端口可达；
   - 数据库、Redis 配置是否正确；
   - `.env.development` 与 `vite.config.js` 是否指向了正确的后端地址。

## 常见问题排查

- **登录页提示“后端接口连接异常”**：通常是后端服务未启动或端口不一致，确认代理目标与实际地址一致。
- **静态资源 404**：确认前端依赖安装完整，并在 `npm run dev` 后保持终端进程运行。
- **跨域或 Cookie 问题**：开发模式下由 Vite 代理处理跨域，若自定义域名/端口请同步修改后端 `cors` 配置。

完成以上步骤，即可在本地实现 `main` 与 `qianduan` 分支的前后端联调演示。
