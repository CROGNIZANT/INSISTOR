plugins {
    id("insistor.feature")
}

android {
    namespace = "com.insistor.data.model.testing"
}

dependencies {
    implementation(projects.shared.data.model)

    implementation(libs.bundles.testing)
}