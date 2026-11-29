plugins {
    id("insistor.feature")
}

android {
    namespace = "com.insistor.design"
}

dependencies {
    implementation(projects.shared.base)
    implementation(projects.shared.ui.core)

    implementation(projects.shared.domain)
}