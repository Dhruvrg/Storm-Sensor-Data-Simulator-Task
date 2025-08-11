ThisBuild / version := "0.1.0-SNAPSHOT"
ThisBuild / scalaVersion := "2.13.15"

lazy val root = (project in file("."))
  .settings(
    name := "StormTask"
  )

resolvers ++= Seq(
  "clojars-repository" at "https://clojars.org/repo",
  "twttr" at "https://maven.twttr.com",
  "Maven Central" at "https://repo1.maven.org/maven2"
 )

libraryDependencies ++= Seq(
  "org.apache.storm" % "storm-core" % "2.6.0",
  "org.apache.storm" % "storm-client" % "2.6.0",
  "org.scala-lang" % "scala-library" % scalaVersion.value,
  //"org.slf4j" % "slf4j-simple" % "2.0.17",

  "org.apache.logging.log4j" % "log4j-core" % "2.25.1",
  "org.apache.logging.log4j" % "log4j-api" % "2.25.1",
  "org.apache.logging.log4j" % "log4j-slf4j-impl" % "2.25.1",
  "com.typesafe.scala-logging" %% "scala-logging" % "3.9.5",

  "org.elasticsearch" % "elasticsearch" % "9.1.0"
)

