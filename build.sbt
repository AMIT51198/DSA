import sbt.Keys.libraryDependencies

version := "0.1.0-SNAPSHOT"

scalaVersion := "3.3.3"


lazy val root = (project in file("."))
  .settings(
    name := "DSA",
    libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.19" % Test
)
