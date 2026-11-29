plugins {
    id("insistor.script")
    application
}

application {
    mainClass = "insistor.automate.issue.create.MainKt"
}

dependencies {
    implementation(projects.ciActions.base)
}
