pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/")
        mavenCentral()
        gradlePluginPortal()
    }
}

rootProject.name = "tropics"

enableFeaturePreview("STABLE_CONFIGURATION_CACHE")

includeBuild("build-logic")

for (platform in listOf("common", "fabric", "neoforge")) {
    val name = "${rootProject.name}-$platform"
    include(name)
    project(":$name").projectDir = file(platform)
}
