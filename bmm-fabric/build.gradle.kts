plugins {
    `core-script`
    `fabric-script`
    `adventure-script`
    `publish-script`
}

dependencies {
    // "namedElements" so the nested bmm-core is the mojmap variant loom can remap
    implementation(include(project(":bmm-core", configuration = "namedElements"))!!)
}

sourceSets {
    main {
        resources.srcDirs("$rootDir/data/")
    }
}
