
plugins {
    `core-script`
    `adventure-script`
    id("net.fabricmc.fabric-loom-remap")
}

dependencies {
    val gameVersion: String by properties

    minecraft("com.mojang", "minecraft", gameVersion)
    mappings(loom.officialMojangMappings())
}
