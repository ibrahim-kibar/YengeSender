plugins { id("com.android.application") }
android {
    namespace = "com.yenge.gonder"
    compileSdk = 35
    defaultConfig { minSdk = 26; targetSdk = 34; versionCode = 16; versionName = "2.5" }
    signingConfigs { getByName("debug") { storeFile = file("gonder.p12"); storeType = "pkcs12"; storePassword = "gonder123"; keyAlias = "gonder"; keyPassword = "gonder123" } }
    buildTypes { getByName("release") { signingConfig = signingConfigs.getByName("debug") } }
}
