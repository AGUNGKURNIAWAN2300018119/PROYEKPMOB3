// File Level Project (Induk)
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false

    // Kita DAFTARKAN versi plugin di sini:
    id("com.google.gms.google-services") version "4.4.1" apply false
}