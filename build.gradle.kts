plugins {
    id("fabric-loom") version "1.11.8"
    id("org.jetbrains.kotlin.jvm") version "2.1.21"
}

val mod_id: String by project
val mod_version: String by project
val mod_name: String by project
val mod_author: String by project
val maven_group: String by project
val mc_version: String by project
val parchment_mappings_version: String by project
val fabric_loader_version: String by project
val fabric_api_version: String by project
val java_version: String by project

base {
    archivesName = "${mod_id}-fabric"
}

version = mod_version
group = maven_group

loom {
    accessWidenerPath = file("src/main/resources/create_jetpack.accesswidener")
}

java {
    sourceCompatibility = JavaVersion.toVersion(java_version)
    targetCompatibility = JavaVersion.toVersion(java_version)
}

sourceSets {
    main {
        // Blockstates, item models, loot tables, tags and generated language
        // files produced by Registrate live in this directory.
        resources.srcDir("src/generated/resources")
    }
}

repositories {
    maven("https://mvn.devos.one/snapshots/") {
        content {
            includeGroup("com.simibubi.create")
            includeGroup("com.tterrag.registrate_fabric")
        }
    }

    maven("https://maven.createmod.net") {
        content {
            includeGroup("net.createmod.ponder")
            includeGroup("dev.engine-room.flywheel")
        }
    }

    maven("https://raw.githubusercontent.com/Fuzss/modresources/main/maven/") {
        content {
            includeGroup("net.minecraftforge")
            includeGroup("fuzs.forgeconfigapiport")
        }
    }

    maven("https://maven.terraformersmc.com/") {
        content {
            includeGroup("dev.emi")
        }
    }

    maven("https://registry.somethingcatchy.net/repository/maven-public/") {
        content {
            includeGroup("com.possible-triangle")
        }
    }

    maven("https://maven.parchmentmc.org/") {
        content {
            includeGroup("org.parchmentmc.data")
            includeGroup("org.parchmentmc")
        }
    }
}

dependencies {
    minecraft("com.mojang:minecraft:${mc_version}")
    mappings(loom.layered {
        officialMojangMappings()
        parchment("org.parchmentmc.data:parchment-${mc_version}:${parchment_mappings_version}@zip")
    })

    modImplementation("net.fabricmc:fabric-loader:${fabric_loader_version}")
    modImplementation("net.fabricmc.fabric-api:fabric-api:${fabric_api_version}")

    // Target the Create Reforged build installed in the user's modpack.
    modImplementation(files("libs/create-reforged-6.0.10.3+1.21.1.jar"))

    // These libraries are embedded in Create Reforged at runtime. Plain file
    // dependencies are not flattened by Loom, so expose the same nested jars
    // to the compiler explicitly.
    modCompileOnly(files("libs/create-porting_lib_ufo-6.0.10+1.21.1.jar"))
    modCompileOnly(files("libs/create-registrate_fabric-6.0.10+1.21.1.jar"))
    modCompileOnly(files("libs/create-flywheel-6.0.10+1.21.1.jar"))
    modCompileOnly(files("libs/create-milk-6.0.10+1.21.1.jar"))

    // FlightLib Fabric already contains the API classes.
    modImplementation(files("libs/flightlib-1.21.1-fabric-4.0.36.jar"))

    // Config port (ForgeConfigSpec-style API on Fabric)
    modImplementation(files("libs/forgeconfigapiport-fabric-21.1.6.jar"))

    // Kotlin runtime provided at runtime by these
    modImplementation("net.fabricmc:fabric-language-kotlin:1.13.3+kotlin.2.1.21")
}

tasks.processResources {
    val props = mapOf(
        "mod_id" to mod_id,
        "mod_version" to mod_version,
        "mod_name" to mod_name,
        "mod_author" to mod_author,
        "repository" to "PssbleTrngle/CreateJetpack",
    )

    inputs.properties(props)

    filesMatching("fabric.mod.json") {
        expand(props)
    }

    // FlightLib is a mandatory dependency and upstream ships it as a Jar-in-Jar.
    from("libs/flightlib-1.21.1-fabric-4.0.36.jar") {
        into("META-INF/jars")
    }
}

tasks.withType<Jar> {
    exclude("screenshots")
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    kotlinOptions {
        jvmTarget = java_version
    }
}
