# Divya Bhakti - ProGuard / R8 Rules
# Keep Room database entities and generated implementations
-keep class com.example.data.local.** { *; }
-keep class * extends androidx.room.RoomDatabase
-dontwarn androidx.room.paging.**

# Keep domain models used across Compose UI
-keep class com.example.data.model.** { *; }
-keep class com.example.data.preferences.** { *; }
-keep class com.example.domain.panchang.** { *; }
