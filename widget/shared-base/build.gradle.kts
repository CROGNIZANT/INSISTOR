plugins {
    id("insistor.widget")
}

android {
    namespace = "com.insistor.widget"
}

dependencies {
    implementation(projects.shared.base)
    implementation(projects.shared.domain)
}
