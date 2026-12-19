name := "doc-similarity"
version := "0.1.0"
scalaVersion := "2.12.18"

val sparkVersion = "3.5.3"

libraryDependencies ++= Seq(
  "org.apache.spark" %% "spark-core" % sparkVersion % "provided"
)

// Useful if you fork tests/runs locally on newer JVMs
fork := true
