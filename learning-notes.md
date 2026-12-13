# 学习笔记

## 2026-12-13

### 1. GitHub 创建仓库时提示 Couldn't check availability
- 现象：仓库名下方红字提示，按钮像点不了
- 原因：github.com 网页加载超时，前端校验请求没返回，不是名字重复
- 解决：直接点 Create 按钮，或刷新页面，或换网络（手机热点）

### 2. git push 报 Recv failure: Connection was reset
- 现象：HTTPS 推送连接被重置
- 原因：国内网络下 GitHub 的 HTTPS 通道不稳定
- 解决：改用 SSH，配置 id_ed25519 密钥并加到 GitHub

### 3. git add. 报 'add.' is not a git command
- 现象：把 add 和点连写成一个词
- 原因：git 把 "add." 当成了完整命令名
- 解决：点和 add 之间必须有空格，写 git add .

### 4. README 里的图片显示成一行代码
- 现象：图片位置显示的是一串 ![](...) 文字
- 原因：那一行被三个反引号包住了，Markdown 当成代码块不渲染
- 解决：删掉上下两行反引号，图片语法要独立成行

## 待解决
- WSL 安装包下载中
