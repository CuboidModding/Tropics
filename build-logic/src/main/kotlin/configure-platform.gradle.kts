plugins {
    id("configure-common")
}

// configurations used to include common code in built artifacts
val commonJava = configurations.dependencyScope("commonJava").get()
val commonResources = configurations.dependencyScope("commonResources").get()

val compileOnly = configurations["compileOnly"]

dependencies {
    val commonPath = ":${parent!!.name}-common"
    compileOnly(project(commonPath))
    commonJava(project(path = commonPath, configuration = "commonJava"))
    commonResources(project(path = commonPath, configuration = "commonResources"))
}

// include common stuff in assembly tasks

val resolvableCommonJava = configurations.resolvable("resolvableCommonJava") {
    extendsFrom(commonJava)
}
val resolvableCommonResources = configurations.resolvable("resolvableCommonResources") {
    extendsFrom(commonResources)
}

tasks.named<JavaCompile>("compileJava") {
    dependsOn(resolvableCommonJava)
    source(resolvableCommonJava)
}

tasks.named<ProcessResources>("processResources") {
    dependsOn(resolvableCommonResources)
    from(resolvableCommonResources)
}

tasks.named<Jar>("sourcesJar") {
    dependsOn(resolvableCommonJava)
    from(resolvableCommonJava)
    dependsOn(resolvableCommonResources)
    from(resolvableCommonResources)
}
