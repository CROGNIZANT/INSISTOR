plugins {
    id("insistor.script")
    application
}

application {
    mainClass = "insistor.automate.pr.MainKt"
}

dependencies {
    implementation(projects.ciActions.base)
}
