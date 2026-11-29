plugins {
    id("insistor.script")
    application
}

application {
    mainClass = "insistor.automate.issue.MainKt"
}

dependencies {
    implementation(projects.ciActions.base)
}
