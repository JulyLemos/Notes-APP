// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
    repositories {
        google()
    }

    //para navegação
    dependencies {
        val navVersion = "2.7.5"
        classpath("androidx.navigation:navigation-safe-args-gradle-plugin:$navVersion")
    }
}

plugins {
//    id ("com.android.application") version "7.4.2" apply false
//    id ("com.android.library") version "7.4.2" apply false
//    id ("org.jetbrains.kotlin.android") version "1.7.20" apply false
//    id("com.google.devtools.ksp") version "1.9.0-1.0.13" apply false
    // Use a versão 8.6.0 ou superior para AGP
    id("com.android.application") version "8.13.0" apply false
    id("com.android.library") version "8.13.0" apply false
    // Use a versão mais recente do Kotlin (por exemplo, 2.0.0, mas verifique a versão estável)
    id("org.jetbrains.kotlin.android") version "1.9.22" apply false
    id("com.google.devtools.ksp") version "1.9.22-1.0.17" apply false
    // ...
}