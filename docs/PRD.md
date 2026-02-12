# 🧶 Knot 产品需求文档

| 项目 | 内容 |
| :--- | :--- |
| **产品名称** | Knot (Android) |
| **版本** | v1.0 MVP (Minimum Viable Product) |
| **核心价值** | **Action meets Insight.** 消除“执行”与“记录”的上下文切换成本。 |
| **目标用户** | 开发者、产品经理、创作者等高认知负荷的知识工作者。 |
| **关键形态** | 极简桌面挂件 (Entry) + 双向链接流 (App) |

---

## 1. 产品核心逻辑 (The Core Loop)

Knot 不做复杂的项目管理，只做 **“结 (The Knot)”**：
1.  **Capture (捕捉)**：通过桌面挂件，毫秒级录入 Action 或 Insight。
2.  **Link (缝合)**：
    *   **Post-Action Reflection**：完成 Task $\to$ 触发 Memo 录入（自动关联）。
    *   **Insight-driven Action**：录入 Memo $\to$ 衍生 Task（自动关联）。
3.  **Review (回响)**：在信息流中，看到行动与思考的互文关系。

---

## 2. 功能详细说明 (Functional Specs)

### 2.1 模块一：桌面“一行式”挂件 (The Anchor Widget)
**定位**：系统的“虫洞”，极简的 I/O 接口。

*   **UI 交互**：
    *   **形态**：类似 Google Search Bar 的单行胶囊设计（1x4 或 1x5 尺寸）。
    *   **默认态**：显示 Hint 文字 "Capture thought or task..."。
    *   **输入态**：点击唤起键盘，背景轻微变暗聚焦。
*   **输入逻辑 (Smart Parsing)**：
    *   **默认逻辑**：若无前缀，系统根据内容长度和关键词（如“明天”、“待办”）智能判断。
    *   **强制指令 (Command Mode)**：
        *   输入 `[]` 或 `t ` (t+空格) $\to$ **强制存为 TODO**。
        *   输入 `>` 或 `m ` (m+空格) $\to$ **强制存为 MEMO**。
*   **反馈**：
    *   输入完成后，挂件显示 1秒 的 "Saved" 动画，随即恢复默认态。不跳转进 App。

### 2.2 模块二：自动化缝合机制 (The Knotting Engine)
**定位**：产品的灵魂，后台运行的关联逻辑。

#### 场景 A：完成任务后的“余晖效应” (Action $\to$ Insight)
1.  **触发动作**：用户在 App 列表或（后续版本）通知栏中点击 Checkbox 完成一个 TODO。
2.  **交互表现**：
    *   底部弹出一个非模态的 **SnackBar/Toast 增强版**（或是一个轻量级 BottomSheet）。
    *   **文案**：“任务完成。有值得记录的复盘吗？”
    *   **倒计时**：该弹窗停留 5-8 秒。若用户无操作，自动消失。
3.  **数据处理**：
    *   若用户点击并输入内容，系统创建一条新 MEMO。
    *   **关键逻辑**：该 MEMO 的 `parent_id` 自动写入刚才那个 TODO 的 ID。

#### 场景 B：灵感孵化行动 (Insight $\to$ Action)
1.  **触发动作**：在 App 信息流中，长按一条 MEMO（或左滑）。
2.  **交互表现**：选择 "Make Action" (生成待办)。
3.  **数据处理**：
    *   系统创建一个新 TODO。
    *   **关键逻辑**：该 TODO 的 `parent_id` 自动写入那条 MEMO 的 ID。
    *   UI 上，新 TODO 下方会显示一个小小的“来源引用”图标。

### 2.3 模块三：混合时间轴视图 (The Stream View)
**定位**：App 主界面，不是文件夹，而是“认知流”。

*   **布局**：`RecyclerView` 实现的单列流式布局。
*   **排序**：按 `created_at` 倒序排列（最新的在最上面）。
*   **Item 样式**：
    *   **Type TODO**：左侧 Checkbox，中间标题。完成状态下变灰并带删除线。
    *   **Type MEMO**：左侧竖线装饰（Quote style），中间多行文本。
    *   **关联标识 (The Knot Icon)**：如果一个 Item 有 `parent_id`，在它右下角显示一个小小的“结”图标（🔗），点击可跳转到父节点位置（或弹窗显示父节点内容）。

---

## 3. 数据库设计 (Schema Strategy)

为了保证 Android 端极致的读写速度，采用 **Room (SQLite)**。核心只有一张表。

**Table Name: `entries`**

| 字段名 | 类型 | 说明 |
| :--- | :--- | :--- |
| `uuid` | TEXT (PK) | 唯一主键 |
| `content` | TEXT | 任务标题 或 笔记内容 |
| `type` | INTEGER | 0: TODO, 1: MEMO |
| `status` | INTEGER | 0: Pending, 1: Done (仅对 TODO 有效) |
| `parent_id` | TEXT | **关键字段**：指向关联的父级 UUID (可为空) |
| `created_at` | LONG | 创建时间戳 |
| `completed_at` | LONG | 完成时间戳 |
| `is_pinned` | BOOLEAN | (可选) 是否置顶 |

---

## 4. 交互体验细节 (UX Polish)

1.  **Haptic Feedback (触感反馈)**：
    *   在挂件输入完成时，给予轻微的震动反馈。
    *   **重点**：在勾选完成 TODO 的瞬间，给予一次明显的“成功震动”，紧接着弹出复盘框时，给予一次极轻微的“提示震动”。
2.  **Animation (动效)**：
    *   TODO 完成时，不要直接消失，而是慢慢淡出或划掉，给用户“撤销”和“复盘”的反应时间。

---

## 5. 开发路线图 (Dev Roadmap)

### Phase 1: 骨架构建 (Week 1)
*   搭建 Room 数据库环境。
*   实现 App 主界面的混合流 (`RecyclerView` with Multiple ViewTypes)。
*   实现基础的 CRUD 操作。

### Phase 2: 挂件与解析 (Week 2)
*   开发 `AppWidgetProvider`。
*   实现“前缀解析逻辑” (`[]` vs `>`)。
*   打通挂件写入数据库的链路。

### Phase 3: 缝合逻辑 (Week 3)
*   实现“完成任务 $\to$ 弹出复盘框”的监听逻辑。
*   实现 `parent_id` 的关联写入和 UI 上的“关联图标”展示。

---

## 6. 差异化自检 (Pre-mortem)

*   **Q: 如果用户觉得弹窗烦怎么办？**
    *   A: 设置“静默模式”。或者弹窗只存在 5 秒，不阻塞用户操作，不强制输入。
*   **Q: 为什么要用 App 而不是记事本？**
    *   A: 记事本无法建立 Task 和 Note 的**可跳转链接**。Knot 的核心资产就是这些链接。

---

### version
- 1.0.0(mvp) 2026-02-12