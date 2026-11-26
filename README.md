# fin-protoc-plugin

financial binary proto dsl 语言的 IntelliJ 平台插件(`.pdsl` / `.dsl`),功能对齐 [fin-proto-vscode](../fin-proto-vscode) 扩展,两者共用同一份 [fin-protoc/grammar/PacketDsl.g4](../fin-proto-vscode/submodules/fin-protoc/grammar) 语法与校验语义。

## 功能

- **语法高亮**:关键字 / 类型别名 / 数字 / 字符串 / 行注释 / `@属性标注` 着色,可在 Settings → Color Scheme 配置;
- **诊断**:语法错误(ANTLR)+ 语义校验(重复定义、未知类型、match 值、lengthOf 目标等,与 fin-protoc 对齐),带快速修复:
  - 上一行末尾插入逗号(漏逗号场景);
  - 生成 `MetaData X` / `packet X` 骨架;
- **补全**:上下文感知 — 顶层关键字、packet 内类型/MetaData/packet 名、match 分支 packet 名、`@lengthOf(...)` 字段参数、options 名称与允许值、代码片段(packet / root packet / MetaData / match / options);
- **导航**:跳转定义(Ctrl+B,含工作区其它 .pdsl 回退)、查找用法(Ctrl+F7)、高亮同词、Ctrl+N 全项目符号搜索;
- **重构**:重命名 packet / MetaData / 字段(含 match 分派值、`@lengthOf` 参数、`@calculatedFrom("...")` 单字段引用);
- **格式化**:Reformat Code / Tools → fin-proto → Format Packet DSL,基于 AST,语法错误时保持原文不动;支持选区(分段)格式化;
- **编辑辅助**:`//` 注释、`{}` `[]` 括号匹配与自动补齐、花括号折叠、Structure View 大纲(packet / MetaData / options 层级);
- **编译集成**:Tools → fin-proto → Compile Packet DSL,多目标(Go / Java / Rust / Lua / Python / C++)调用 `fin-protoc` CLI,输出在 "fin-proto" 工具窗口控制台,编译错误按行列定位到编辑器。

## 架构

```
src/main/kotlin/com/xinchentechnote/packetdsl/
├── core/        纯 Kotlin 核心层(不依赖平台 API,全部可单测)
│   ├── Model.kt              BinaryModel / Packet / Field / MetaData + 全部语义校验
│   ├── PacketDslModelParser  ANTLR parse tree → BinaryModel(位置 1-based 行 / 0-based 列)
│   ├── PacketDslFormatter    AST 全文/分段格式化(移植自 VSCode 版)
│   ├── PacketDslCompletion   上下文感知补全候选
│   ├── PacketDslNavigation   定义解析 / 引用收集 / 大纲 / 折叠 / 重命名
│   ├── PacketDslQuickFixes   快速修复(纯文本逻辑)
│   └── FinProtocOutput       fin-protoc CLI 错误输出解析
├── psi/         ANTLR ↔ IntelliJ 适配:元素类型、词法器适配、PsiBuilder 两阶段解析
├── highlight/   SyntaxHighlighter + 颜色配置页
├── editor/      Commenter / 括号匹配 / 折叠
├── annotator/   ExternalAnnotator 诊断 + 模型按版本缓存 + 快速修复意图
├── completion/  CompletionContributor
├── navigation/  引用 / 跳转 / 查找用法 / 工作区符号
├── structure/   Structure View
├── format/      ExternalFormatProcessor(Reformat Code)+ Format 动作
├── compile/     编译 Action / 设置 / 工具窗口控制台
└── native/      JNA 共享库加载(macOS 未分发 dylib,自动降级)
```

坐标约定(与 VSCode 版一致):模型层行 1-based、列 0-based(ANTLR 原始值);转换只发生在平台接线层。

校验语义对齐原则:编译器接受的代码插件不报错;编译器不查的引用目标存在性插件提前查(编辑期无误报)。多文件仅用于导航回退,校验保持单文件严格语义。

## 构建与测试

```bash
./gradlew test        # 核心层单测(含 szse_bin_v1.29 真实协议回归)
./gradlew buildPlugin # 产出 build/distributions/*.zip
./gradlew runIde      # 沙箱 IDE 手工验证
```

环境:JDK 17+,IDEA IC 2025.1+(sinceBuild 251)。gradle.properties 已配置本地代理,按需修改。

## 已知限制

- 编译依赖用户自备 `fin-protoc` 二进制(路径在 Settings → Other Settings → fin-proto 配置);
- `src/main/resources/lib` 中的 c-shared 库仅含 Windows `.dll` / Linux `.so`;macOS 未分发 `.dylib`,原生格式化在 macOS 自动降级为内置 ANTLR 格式化器(编译始终走 CLI);
- 诊断 end 列对跨行元素(match 块)为近似值,诊断只落在起始行;
- 重命名/引用为单文件语义(与编译器单文件编译约定一致),跨文件仅支持 goto 定义回退。
