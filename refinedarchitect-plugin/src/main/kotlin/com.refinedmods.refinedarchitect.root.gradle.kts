plugins {
    id("com.refinedmods.refinedarchitect")
}

tasks.register<JacocoReport>("codeCoverageReportAggregate") {
    subprojects.forEach { proj ->
        sourceSets(proj.extensions.getByType<JavaPluginExtension>().sourceSets["main"])
        proj.tasks.withType<Test>().forEach {
            dependsOn(it)
            executionData(it)
        }
    }
    reports {
        html.required.set(true)
        xml.required.set(true)
    }
}
