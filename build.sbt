name := "spark-streaming"

version := "0.1"

scalaVersion := "2.13.17"

val sparkVersion = "3.5.10"
val postgresVersion = "42.7.4"
val cassandraConnectorVersion = "3.5.1" // matches Spark 3.5.x
val akkaVersion = "2.5.32" // last 2.5.x; still bundles the Aeron transport that IntegratingAkka's Artery config uses
val akkaHttpVersion = "10.1.15" // last 10.1.x; works with Akka 2.5, has Scala 2.13 builds
val twitter4jVersion = "4.0.7"
val kafkaVersion = "3.4.1" // same kafka-clients version Spark 3.5 brings in
val log4jVersion = "2.20.0" // same as Spark 3.5
val nlpLibVersion = "3.5.1"

// all dependencies are on Maven Central (Bintray was shut down in 2021)

/*
  Beware that if you're working on this repository from a work computer,
  corporate firewalls might block the IDE from downloading the libraries and/or the Docker images in this project.
 */
libraryDependencies ++= Seq(
  "org.apache.spark" %% "spark-core" % sparkVersion,
  "org.apache.spark" %% "spark-sql" % sparkVersion,

  // streaming
  "org.apache.spark" %% "spark-streaming" % sparkVersion,
  
  // streaming-kafka
  "org.apache.spark" %% "spark-sql-kafka-0-10" % sparkVersion,

  // low-level integrations
  "org.apache.spark" %% "spark-streaming-kafka-0-10" % sparkVersion,
  
  // akka
  "com.typesafe.akka" %% "akka-remote" % akkaVersion,
  "com.typesafe.akka" %% "akka-stream" % akkaVersion,
  "com.typesafe.akka" %% "akka-http" % akkaHttpVersion,

  "com.datastax.spark" %% "spark-cassandra-connector" % cassandraConnectorVersion,

  // postgres
  "org.postgresql" % "postgresql" % postgresVersion,

  // twitter
  "org.twitter4j" % "twitter4j-core" % twitter4jVersion,
  "org.twitter4j" % "twitter4j-stream" % twitter4jVersion,

  // logging
  "org.apache.logging.log4j" % "log4j-api" % log4jVersion,
  "org.apache.logging.log4j" % "log4j-core" % log4jVersion,

  "edu.stanford.nlp" % "stanford-corenlp" % nlpLibVersion,
  "edu.stanford.nlp" % "stanford-corenlp" % nlpLibVersion classifier "models",

  // kafka
  "org.apache.kafka" %% "kafka" % kafkaVersion,
  "org.apache.kafka" % "kafka-streams" % kafkaVersion
)

// Spark 3.5 and Kafka pull in newer Scala modules than Akka 2.5 / ssl-config were built against.
// scala-java8-compat 1.0.x is binary compatible with 0.9.x; ssl-config only uses parser-combinators
// when parsing TLS settings, which these examples never do (plain HTTP and Artery without TLS).
ThisBuild / libraryDependencySchemes ++= Seq(
  "org.scala-lang.modules" %% "scala-java8-compat" % VersionScheme.Always,
  "org.scala-lang.modules" %% "scala-parser-combinators" % VersionScheme.Always
)
