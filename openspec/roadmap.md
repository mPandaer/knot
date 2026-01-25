# Roadmap & Development Plan

### Phase 1: 基础架构与数据层 (Foundation & Data) ✅ [已完成大部分]
**目标**：构建稳固的地基，确保数据能持久化存储，依赖注入框架就位。
- [x] **1.1 项目基建**
    - [x] 引入 Room, Hilt, Navigation 等核心依赖。
    - [x] 配置 Hilt (`@HiltAndroidApp`, `DatabaseModule`, `RepositoryModule`).
- [x] **1.2 数据模型 (Data Modeling)**
    - [x] 定义 `NoteItemEntity` (统一存储 Note 和 Todo).
    - [x] 定义 `TagEntity` (存储标签元数据如颜色).
    - [x] 实现 `NoteDao` 和 `TagDao` (CRUD, 分页查询).
- [x] **1.3 仓库层 (Repository)**
    - [x] 实现 `NoteRepository` & `TagRepository`.
    - [x] 完成 Entity 到 Domain Model 的映射 (Mappers).

### Phase 2: 领域层与核心业务逻辑 (Domain & Business Logic) 🚧 [进行中 - 33%]
**目标**：剥离 UI 与 数据，定义 App "能做什么"。纯 Kotlin 代码，不依赖 Android UI。
- [x] **2.1 笔记核心逻辑**
    - [x] 实现 `CreateNoteUseCase` (处理创建时间、默认状态、输入校验).
    - [x] 实现 `GetTimelineItemsUseCase` (核心：混合流的分页获取、Flow 观察).
- [x] **2.2 待办核心逻辑**
    - [x] 实现 `CreateTodoUseCase`.
    - [x] 实现 `ToggleTodoStatusUseCase` (完成/取消完成).
    - [x] 实现 `UpdateTodoReminderUseCase` (仅更新数据，尚未触发系统闹钟).
- [x] **2.3 标签逻辑**
    - [x] 实现 `CreateTagUseCase` 和 `UpdateTagColorUseCase`.

### Phase 3: 界面原型与核心交互 (UI Prototype & Core Interaction)
**目标**：实现“输入优先”的核心体验，让 App 可运行、可交互。
- [ ] **3.1 状态管理 (ViewModel)**
    - [ ] 创建 `InputViewModel` (处理输入框状态、类型切换).
    - [ ] 创建 `TimelineViewModel` (加载数据列表、处理分页状态).
- [ ] **3.2 核心 UI 组件**
    - [ ] 实现 `InputBar` (底部输入栏，支持文本和类型切换).
    - [ ] 实现 `TimelineScreen` (使用 LazyColumn 显示列表).
    - [ ] 实现 `NoteCard` 和 `TodoCard` (基础样式，区分待办和笔记).
- [ ] **3.3 导航 (Navigation)**
    - [ ] 设置 `NavHost` 和基础路由 (Home, Settings/Tags).

### Phase 4: 标签系统与组织整理 (Tags & Organization)
**目标**：解决“记多了找不到”的问题，引入色彩和筛选。
- [ ] **4.1 标签管理 UI**
    - [ ] 实现 `TagManagementScreen` (增删改查标签).
    - [ ] 实现颜色选择器 (`ColorPicker`).
- [ ] **4.2 标签与输入联动**
    - [ ] 输入框增加“标签选择面板” (`TagSelector`).
    - [ ] 支持输入时快速选择/创建标签.
- [ ] **4.3 筛选功能**
    - [ ] 在主页顶部增加 `FilterBar`.
    - [ ] 联调 `GetTimelineItemsUseCase` 支持按标签过滤.

### Phase 5: 通知与系统集成 (Notifications & System Integration)
**目标**：让 Todo 具备真正的“提醒”能力。
- [ ] **5.1 基础设施**
    - [ ] 配置 `AlarmManager` 权限 (精确闹钟).
    - [ ] 实现 `AlarmReceiver` 和 `NotificationHelper`.
- [ ] **5.2 提醒交互**
    - [ ] 输入框增加“日期时间选择器” (`DateTimePicker`).
    - [ ] 联调业务逻辑：创建带提醒的 Todo -> 写入 DB -> 注册系统闹钟.
    - [ ] 处理点击通知跳转到 App 的逻辑.

### Phase 6: 视觉打磨与发布准备 (Polish & Launch)
**目标**：从“可用”升级为“好用、好看”。
- [ ] **6.1 Material Design 3 深度适配**
    - [ ] 完善 `Theme.kt` (支持动态取色 Dynamic Colors).
    - [ ] 优化字体排版 (Typography) 和圆角.
- [ ] **6.2 细节优化**
    - [ ] 增加列表项动画 (`animateItemPlacement`).
    - [ ] 增加空状态页 (Empty State).
    - [ ] 增加侧滑删除/编辑功能.
- [ ] **6.3 质量保证**
    - [ ] 编写关键路径的 UI 测试.
    - [ ] 配置 ProGuard/R8 混淆规则.
    - [ ] 准备应用图标 (Adaptive Icon).
