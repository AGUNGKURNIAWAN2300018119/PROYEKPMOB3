pluginManagement {
    repositories {
        google() // <--- INI PENTING BIAR FIREBASE KETEMU
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "PROYEKPMOB"
include(":app")