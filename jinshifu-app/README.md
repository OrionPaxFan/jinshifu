# 金师傅（JinShiFu）Android 工程

这个项目已完成以下改造：

- 将你的 `gold_coeff_dashboard.html` 迁移为 Capacitor Web 应用首页。
- 页面品牌升级为 `金师傅 · 黄金系数助手`。
- 首页增加广告状态区（广告位预留，当前未启用 SDK）。

环境搭建请看：`/Users/jayzhao/Documents/Playground/jinshifu-app/ANDROID_ENV_SETUP.md`

## 目录说明

- Web 页面：`/Users/jayzhao/Documents/Playground/jinshifu-app/src/index.html`
- Android 工程：`/Users/jayzhao/Documents/Playground/jinshifu-app/android`

## 本地运行与打包

1. 安装前端依赖并构建网页资源

```bash
cd /Users/jayzhao/Documents/Playground/jinshifu-app
npm install
npm run build
```

2. 同步到 Android 工程

```bash
npx cap sync android
```

3. 在 Android Studio 打开并打包

- 打开目录：`/Users/jayzhao/Documents/Playground/jinshifu-app/android`
- 调试 APK：`Build > Build APK(s)`
- 上架 AAB：`Build > Generate Signed Bundle / APK > Android App Bundle`
- 正式签名可参考：`/Users/jayzhao/Documents/Playground/jinshifu-app/android/keystore.properties.sample`

## 国内安卓市场上线前必做

1. 隐私政策与用户协议（在应用内可访问）。
2. 权限说明与用途（当前主要为网络权限）。
3. 应用备案/资质材料（按投放市场要求准备）。
4. 若后续启用广告 SDK，再补广告标识与未成年人保护说明。

## 常用命令

```bash
# 预览网页
npm start

# 构建网页
npm run build

# 同步 Android
npx cap sync android
```
