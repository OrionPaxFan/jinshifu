# 金师傅 Android 环境搭建（macOS）

适用目录：`/Users/jayzhao/Documents/Playground/jinshifu-app`

当前工程（Capacitor 模板）编译链路需要 Java 21。  
若本机是 Java 11/17，会在 Gradle 编译阶段失败；先完成第 1 节再继续。

## 1. 安装并切换到 JDK 21（必须）

### 1.1 安装（Homebrew）

```bash
brew install openjdk@21
```

### 1.2 配置环境变量（zsh）

把下面内容追加到 `~/.zshrc`：

```bash
export JAVA_HOME=/opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home
export PATH="$JAVA_HOME/bin:$PATH"
```

生效：

```bash
source ~/.zshrc
```

### 1.3 验证

```bash
java -version
echo $JAVA_HOME
```

期望：`java -version` 显示 `21.x`。

## 2. 安装 Android Studio 与 SDK

1. 安装最新版 Android Studio。  
2. 打开 `SDK Manager`，确保安装：
- Android SDK Platform（建议 API 36）
- Android SDK Build-Tools
- Android SDK Platform-Tools
- Android SDK Command-line Tools

> 工程的 `compileSdk/targetSdk` 已配置为 36。

## 3. 配置 `local.properties`

在 `/Users/jayzhao/Documents/Playground/jinshifu-app/android/local.properties` 写入：

```properties
sdk.dir=/Users/<你的用户名>/Library/Android/sdk
```

说明：
- `sdk.dir` 必填，否则 Android 无法编译。
- 当前版本广告位只做预留，不需要填写广告参数。

## 4. 安装前端依赖并同步 Capacitor

```bash
cd /Users/jayzhao/Documents/Playground/jinshifu-app
npm install
npm run build
npx cap sync android
```

## 5. 命令行编译验证

```bash
cd /Users/jayzhao/Documents/Playground/jinshifu-app/android
./gradlew :app:assembleDebug -x lint
```

成功后 APK 路径：

`/Users/jayzhao/Documents/Playground/jinshifu-app/android/app/build/outputs/apk/debug/app-debug.apk`

## 6. Android Studio 打包上架包（AAB）

先准备签名配置文件（只需一次）：

```bash
cd /Users/jayzhao/Documents/Playground/jinshifu-app/android
cp keystore.properties.sample keystore.properties
```

然后把 `keystore.properties` 填成你的正式签名信息。

1. Android Studio 打开：
`/Users/jayzhao/Documents/Playground/jinshifu-app/android`
2. `Build > Generate Signed Bundle / APK`
3. 选择 `Android App Bundle (AAB)`，使用正式签名 keystore。

## 7. 常见问题排查

### 7.1 仍然使用 Java 11

执行：

```bash
cd /Users/jayzhao/Documents/Playground/jinshifu-app/android
./gradlew -version
```

看 `Daemon JVM` 是否为 Java 21。若不是，重开终端后重试，或在 Android Studio 的 Gradle JDK 改为 21。

### 7.2 广告位显示“预留未启用”

这是当前版本的预期行为。  
后续如需接入广告 SDK，再单独加平台依赖和广告参数。

### 7.3 真机能开但页面不更新

每次改网页后执行：

```bash
cd /Users/jayzhao/Documents/Playground/jinshifu-app
npm run build && npx cap sync android
```
