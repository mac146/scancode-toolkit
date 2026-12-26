plugins {
    java
}

dependencies {
    implementation("com.google.guava:guava:33.0.0-jre")
    implementation("org.lwjgl:lwjgl:3.3.3:natives-linux")
    implementation("com.example:widget:1.2.3@aar")
    runtimeOnly("org.lwjgl:lwjgl-opengl:3.3.3:natives-windows@jar")
    implementation(project(":feature:home:ui"))
    implementation(project(":core"))
}
