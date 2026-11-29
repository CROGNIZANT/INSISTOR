plugins {
  id("insistor.feature")
}

android {
  namespace = "com.insistor.poll"
}

dependencies {
  implementation(projects.shared.domain)
}