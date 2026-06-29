# 🍅 番茄钟 - Pomodoro Timer

基于番茄工作法的 Android 专注计时应用，帮助提高学习与工作效率。

## 功能

- ⏱ **番茄计时**：25 分钟专注 + 5/15 分钟休息循环
- 📋 **任务管理**：创建、编辑、删除、搜索待办任务
- 📊 **历史统计**：查看完成的番茄数、专注时长
- 💬 **励志格言**：在线获取励志格言激励
- ⚙ **自定义设置**：时长调整、自动切换
- 🌙 **深色模式**：自动跟随系统主题

## 技术栈

Jetpack Compose + Material 3 + Room + DataStore + Retrofit + ViewModel + Navigation + Kotlin Coroutines

## 运行要求

- Android 7.0 (API 24) 及以上
- Android Studio Ladybug 或更新版本
- Gradle 8.11.1

## 快速开始

1. `git clone <仓库地址>`
2. 用 Android Studio 打开项目
3. 等待 Gradle 同步
4. 连接模拟器或真机，点击 Run ▶

## 项目结构

```
app/src/main/java/com/yxyn/myfinalproject/
├── MainActivity.kt
├── data/
│   ├── entity/        # Room Entity
│   ├── dao/           # Room DAO
│   ├── database/      # Database 实例
│   ├── network/       # Retrofit API
│   └── repository/    # 数据仓库
├── datastore/         # DataStore 偏好
├── navigation/        # 路由导航
├── ui/
│   ├── screens/       # 4 个页面
│   └── theme/         # 主题色/字体
└── viewmodel/         # ViewModel + UiState
```
