@echo off
chcp 65001
echo 设置JDK 1.8环境...
set JAVA_HOME=E:\Software_Download\jdk1.8
set PATH=%JAVA_HOME%\bin;%PATH%

echo 验证Java版本...
java -version

echo.
echo 启动后端服务...
cd 源代码\photovoltaic\photovoltaic-information
mvn spring-boot:run

pause
