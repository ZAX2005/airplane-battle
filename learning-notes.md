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


## 2026-12-16　Linux 进程、网络与日志

### 进程
- `ps aux` 只看四列：PID、%CPU、%MEM、STAT、COMMAND
- STAT 里 S 是睡眠（正常），T 是暂停（Ctrl+Z），Z 是僵尸
- 作业号（`%1`）只在当前窗口有效，PID 全机器通用
- `Ctrl+Z` 是暂停不是结束，用 `bg` 放回后台、`fg` 拉回前台
- `kill` 默认 -15（请求退出），`-9` 是强杀，只在卡死时用

### 网络
- `ss -tlnp`：t=TCP，l=监听，n=数字，p=进程
- `ss` 属于 iproute2 包，精简系统默认没装
- `0.0.0.0` 对外可访问，`127.0.0.1` 只有本机能连
- 同一端口只能被一个进程占用，冲突报 `Errno 98 Address already in use`
- `curl -I` 只取响应头，`after 0 ms` 立刻失败说明端口没人听

### 看日志与改文件
- 大文件不用 cat，用 less 或 grep
- `tail -f` 实时跟踪，配合另一个窗口发请求
- `grep -n` 定位行号，`less +行号` 看上下文
- vim：普通模式（默认）/ 插入模式（i）/ 命令行模式（:）
- 慌了就 Esc 两下 → `:q!` 不保存退出
- `:%s/旧/新/g` 全文批量替换

### 今天踩的坑
1. `python` 在 Ubuntu 不存在，只有 `python3`（退出码 127 = 命令找不到）
2. `kill %1` 的百分号在前，写成 `kill 1%` 报 arguments must be process or job IDs
3. `kill 8080` 是拿端口号当 PID，报 No such process，必须先用 ss 查出 PID
4. `nohup` 只忽略挂断信号，不会脱离作业表
5. `>` 覆盖写，`>>` 追加写，日志追加必须用两个
6. 退出码 143 = 128+15（被 SIGTERM 杀），137 = 128+9（被强杀）





