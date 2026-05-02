@echo off
chcp 65001 >nul
set PROJECT_DIR=%~dp0
set TOMCAT_HOME=D:\SoftWare\Tomcat\apache-tomcat-9.0.115-windows-x64\apache-tomcat-9.0.115
set WAR_FILE=%PROJECT_DIR%backend\target\hospital.war

echo ========================================
echo 医院挂号预约系统 - 后端服务重启脚本
echo ========================================

echo [1/6] 正在检查并停止Tomcat服务...
for /f "tokens=5" %%a in ('netstat -ano ^| findstr :8080') do (
    echo 发现运行中的Tomcat进程，正在停止...
    taskkill /F /PID %%a 2>nul
)

echo [2/6] 等待Tomcat完全停止...
timeout /t 3 /nobreak >nul

echo [3/6] 正在清理旧的编译文件...
if exist "%PROJECT_DIR%backend\target" (
    echo 正在删除target目录...
    rd /s /q "%PROJECT_DIR%backend\target" 2>nul
    if exist "%PROJECT_DIR%backend\target" (
        echo 警告：无法删除target目录，可能有文件被占用。
        echo 请尝试手动关闭可能占用文件的应用程序后重试。
        pause
        exit /b 1
    )
)

echo [4/6] 正在编译后端项目...
cd /d "%PROJECT_DIR%backend"
call mvn clean package
if errorlevel 1 (
    echo 错误：后端编译失败！请检查Maven配置。
    pause
    exit /b 1
)

echo [5/6] 正在部署WAR包到Tomcat...
if exist "%WAR_FILE%" (
    copy /Y "%WAR_FILE%" "%TOMCAT_HOME%\webapps\hospital.war"
) else (
    echo 错误：找不到编译后的WAR文件！
    pause
    exit /b 1
)

echo [6/6] 正在启动Tomcat服务...
cd /d "%TOMCAT_HOME%\bin"
call startup.bat

echo 等待服务启动...
timeout /t 5 /nobreak >nul
echo 正在打开前端页面...
start http://localhost:8081

echo ========================================
echo 后端服务已重启完成！
echo 前端地址: http://localhost:8081
echo 后端API: http://localhost:8080/api
echo ========================================
pause