plugins {
    id("insistor.feature")
}

android {
    namespace = "com.insistor.ui"
}

dependencies {
    implementation(projects.shared.base)
    implementation(projects.shared.domain)
}