val scala3Version = "3.8.3"

lazy val root = project
  .in(file("."))
  .settings(
    name := "math-game",
    version := "1.0",

    scalaVersion := scala3Version,

    libraryDependencies += "org.scalameta" %% "munit" % "1.3.2" % Test,
    )
