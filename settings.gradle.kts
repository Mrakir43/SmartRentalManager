pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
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

rootProject.name = "SmartRentalManager"
include(":app")
include(":core")
include(":domain")
include(":data")
include(":feature:auth")
include(":feature:dashboard")
include(":feature:tenant")
include(":feature:financial")
include(":feature:maintenance")
include(":feature:documents")
include(":feature:notifications")
include(":feature:support")
