# 智慧校园管理系统 - 部署指南

## 部署到 Railway/Render

### 前置准备

1. **GitHub 账号** - 用于托管代码
2. **Railway/Render 账号** - 推荐使用 Railway (https://railway.app)

### 步骤一:推送到 GitHub

```bash
# 初始化 Git 仓库(如果还没有)
git init
git add .
git commit -m "Initial commit"

# 关联远程仓库
git remote add origin https://github.com/你的用户名/student-manager.git
git push -u origin main
```

### 步骤二:在 Railway 上部署

#### 方案 A:使用 Railway(推荐)

1. 访问 https://railway.app 并登录
2. 点击 "New Project" -> "Deploy from GitHub repo"
3. 选择你的 `student-manager` 仓库
4. 配置环境变量:
   - `DATABASE_URL`: MySQL 连接地址
   - `DB_USERNAME`: 数据库用户名
   - `DB_PASSWORD`: 数据库密码
   - `PORT`: 8080
5. 点击 "Deploy"

#### 添加 MySQL 数据库

1. 在 Railway 项目中点击 "New" -> "Database" -> "Add MySQL"
2. 等待数据库创建完成
3. Railway 会自动提供以下环境变量:
   - `MYSQLHOST`
   - `MYSQLPORT`
   - `MYSQLUSER`
   - `MYSQLPASSWORD`
   - `MYSQLDATABASE`

4. 更新应用的环境变量,使用 Railway 提供的数据库信息

### 步骤三:验证部署

部署完成后,Railway 会提供一个公网 URL,例如:
```
https://student-manager-production.up.railway.app
```

访问该 URL 即可看到你的智慧校园管理系统!

---

## 本地运行

```bash
./gradlew bootRun
```

访问 http://localhost:8080

---

## 注意事项

1. **数据库**:确保 MySQL 数据库已创建并执行了初始化脚本
2. **端口**:云端部署时使用环境变量 `PORT`,本地默认 8080
3. **静态资源**:所有 HTML 文件位于 `src/main/resources/static/`
