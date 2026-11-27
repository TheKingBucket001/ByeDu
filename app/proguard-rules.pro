-keep class dev.byedu.input.HookEntry { *; }
-keep class dev.byedu.input.MainActivity { *; }
-keep class dev.byedu.input.HookSettingsApplication { *; }
-keep class dev.byedu.input.HookSettingsProvider { *; }
-keep class dev.byedu.input.HookSettingsContract { *; }
-keep class dev.byedu.input.TargetIdentityVerifier { *; }
-keep enum dev.byedu.input.HookFeature { *; }
-keep class dev.byedu.input.FeatureSnapshot { *; }

-keep class io.github.libxposed.service.SecureXposedProvider { *; }
-keep class io.github.libxposed.service.XposedServiceHelper { *; }

-dontwarn io.github.libxposed.**
-dontwarn io.github.libxposed.annotation.**
-dontwarn androidx.annotation.**
