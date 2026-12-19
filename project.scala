//> using scala 2.13
//> using jvm 21

//> using dep org.apache.spark::spark-core:4.1.1
//> using dep org.apache.spark::spark-sql:4.1.1
//> using dep org.postgresql:postgresql:42.7.7
//> using dep org.apache.spark::spark-sql-kafka-0-10:4.1.1
//> using dep org.apache.kafka:kafka-clients:3.9.0

//> using javaOpt -Djava.library.path=/Users/theri/.local/hadoop-native

//> using javaOpt -XX:+IgnoreUnrecognizedVMOptions
//> using javaOpt --add-modules=jdk.incubator.vector
//> using javaOpt --add-opens=java.base/java.lang=ALL-UNNAMED
//> using javaOpt --add-opens=java.base/java.lang.invoke=ALL-UNNAMED
//> using javaOpt --add-opens=java.base/java.lang.reflect=ALL-UNNAMED
//> using javaOpt --add-opens=java.base/java.io=ALL-UNNAMED
//> using javaOpt --add-opens=java.base/java.net=ALL-UNNAMED
//> using javaOpt --add-opens=java.base/java.nio=ALL-UNNAMED
//> using javaOpt --add-opens=java.base/java.util=ALL-UNNAMED
//> using javaOpt --add-opens=java.base/java.util.concurrent=ALL-UNNAMED
//> using javaOpt --add-opens=java.base/java.util.concurrent.atomic=ALL-UNNAMED
//> using javaOpt --add-opens=java.base/jdk.internal.ref=ALL-UNNAMED
//> using javaOpt --add-opens=java.base/sun.nio.ch=ALL-UNNAMED
//> using javaOpt --add-opens=java.base/sun.nio.cs=ALL-UNNAMED
//> using javaOpt --add-opens=java.base/sun.security.action=ALL-UNNAMED
//> using javaOpt --add-opens=java.base/sun.util.calendar=ALL-UNNAMED
//> using javaOpt --add-opens=java.security.jgss/sun.security.krb5=ALL-UNNAMED
//> using javaOpt -Djdk.reflect.useDirectMethodHandle=false
//> using javaOpt -Dio.netty.tryReflectionSetAccessible=true
//> using javaOpt -Dio.netty.allocator.type=pooled
//> using javaOpt -Dio.netty.handler.ssl.defaultEndpointVerificationAlgorithm=NONE
//> using javaOpt --enable-native-access=ALL-UNNAMED

