pluginManagement {
    repositories {
        // Locally pre-fetched artifacts (e.g. the Kotlin compiler) to work
        // around this machine's unreliable connection to public Maven CDNs.
        maven("file:///E:/mc/maven-local")
        maven("https://maven.fabricmc.net/")
        maven("https://maven.terraformersmc.com/releases/")
        gradlePluginPortal()
        mavenCentral()
        mavenLocal()
    }
}

dependencyResolutionManagement {
    repositories {
        maven("file:///E:/mc/maven-local")
        maven("https://maven.fabricmc.net/")
        mavenCentral()
    }
}

rootProject.name = "create-jetpack"
