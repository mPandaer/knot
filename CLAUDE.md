# 当前运行环境
1. 你运行在WSL2中，而当前项目处于Windows中，所以如果要访问文件，你需要利用带挂载格式的路径，比如/mnt/c/xxx。
2. 执行非构建命令的时候可是使用Linux中的命令，比如git,grep,cat等等
3. 但是在执行构建任务的时候，比如使用Windows中的构建脚本，比如./gradlew.bat,像这样** cmd.exe /c "gradlew.bat assembleDebug" **来执行程序的构建



<!-- OPENSPEC:START -->
# OpenSpec Instructions

These instructions are for AI assistants working in this project.

Always open `@/openspec/AGENTS.md` when the request:
- Mentions planning or proposals (words like proposal, spec, change, plan)
- Introduces new capabilities, breaking changes, architecture shifts, or big performance/security work
- Sounds ambiguous and you need the authoritative spec before coding

Use `@/openspec/AGENTS.md` to learn:
- How to create and apply change proposals
- Spec format and conventions
- Project structure and guidelines

Keep this managed block so 'openspec update' can refresh the instructions.

<!-- OPENSPEC:END -->
