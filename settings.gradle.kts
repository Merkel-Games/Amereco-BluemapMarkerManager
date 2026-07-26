
rootProject.name = "BlueMap-MarkerManager"

pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://repo.papermc.io/repository/maven-public/")
    }
}

// only the fabric side is backported to 1.20.1
//include("bmm-paper")
include("bmm-core")
include("bmm-fabric")
