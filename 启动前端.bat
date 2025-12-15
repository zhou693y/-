@echo off
chcp 65001
echo 启动前端服务...
cd 源代码\solarweb
node node_modules\@vue\cli-service\bin\vue-cli-service.js serve

pause
