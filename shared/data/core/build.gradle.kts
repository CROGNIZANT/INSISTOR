plugins {
    id("insistor.feature")
    id("insistor.room")
    id("insistor.integration.testing")
}

android {
    namespace = "com.insistor.data"
}

dependencies {
    implementation(projects.shared.base)
    api(projects.shared.data.model)

    api(libs.datastore)
    implementation(libs.bundles.ktor)

    testImplementation(projects.shared.data.modelTesting)
    androidTestImplementation(libs.bundles.integration.testing)
}
