-keep class dev.ByeDu.HookEntry { *; }
-keep class dev.ByeDu.MainActivity { *; }
-keep class dev.ByeDu.HookSettingsApplication { *; }
-keep class dev.ByeDu.HookSettingsProvider { *; }
-keep class dev.ByeDu.HookSettingsContract { *; }
-keep class dev.ByeDu.TargetIdentityVerifier { *; }
-keep enum dev.ByeDu.HookFeature { *; }
-keep class dev.ByeDu.FeatureSnapshot { *; }

-keep class io.github.libxposed.service.SecureXposedProvider { *; }
-keep class io.github.libxposed.service.XposedServiceHelper { *; }

-dontwarn io.github.libxposed.**
-dontwarn io.github.libxposed.annotation.**
-dontwarn androidx.annotation.**
