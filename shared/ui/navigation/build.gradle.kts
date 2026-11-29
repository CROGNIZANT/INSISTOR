plugins {
    id("insistor.feature")
}

android {
    namespace = "com.insistor.navigation"
}

dependencies {
    implementation(projects.shared.base)
    implementation(projects.shared.domain)
    implementation(projects.shared.ui.core)
}
