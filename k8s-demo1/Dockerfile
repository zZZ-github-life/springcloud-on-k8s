FROM eclipse-temurin:8-jre
WORKDIR /k8s-demo1

# 从构建阶段复制 jar 文件
COPY  ./k8s-demo1.jar  k8s-demo1.jar



# 设置 JVM 参数
ENV JAVA_OPTS="-Xmx256m -Xms256m"


# 启动应用
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar k8s-demo1.jar"]