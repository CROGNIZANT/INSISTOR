plugins {
    id("insistor.feature")
    id("insistor.room")
}

android {
    namespace = "com.insistor.data.testing"
}

dependencies {
    implementation(projects.shared.data.core)
}
