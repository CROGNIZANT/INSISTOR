plugins {
    id("insistor.script")
    application
}

application {
    mainClass = "insistor.automate.compose.stability.MainKt"
}

dependencies {
    implementation(projects.ciActions.base)
}
