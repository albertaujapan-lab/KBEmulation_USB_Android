# Change01 — Fix Gradle `jlink.exe` Missing Error & Enable Deployment

## 1. Issue Summary

When attempting to build and deploy `KBEmulation_USB` (`:app:assembleDebug`) to a Samsung Galaxy Tab (`SM-T220`), the build failed during `:app:compileDebugJavaWithJavac` (`JdkImageTransform`) with:

```text
Execution failed for task ':app:compileDebugJavaWithJavac'.
> Could not resolve all files for configuration ':app:androidJdkImage'.
   > Failed to transform core-for-system-modules.jar to match attributes {artifactType=_internal_android_jdk_image, org.gradle.libraryelements=jar, org.gradle.usage=java-runtime}.
      > Execution failed for JdkImageTransform: C:\Users\albertau123\AppData\Local\Android\Sdk\platforms\android-36\core-for-system-modules.jar.
         > jlink executable C:\Users\albertau123\.antigravity-ide\extensions\redhat.java-1.58.0-win32-x64\jre\25.0.4.1-win32-x86_64\bin\jlink.exe does not exist.
```

### Root Cause
- Android Gradle Plugin (`9.1.0`) requires a **full JDK** (containing `jlink.exe`) to run `JdkImageTransform` against `core-for-system-modules.jar`.
- `gradle/gradle-daemon-jvm.properties` requested `toolchainVersion=25`, and no `JAVA_HOME` environment variable was set.
- Gradle auto-discovered the Java 25 runtime bundled inside Antigravity IDE's Red Hat Java extension (`C:\Users\albertau123\.antigravity-ide\extensions\redhat.java-1.58.0-win32-x64\jre\25.0.4.1-win32-x86_64`), which is a **JRE-only** distribution missing `jlink.exe`.
- Meanwhile, Android Studio's bundled JetBrains Runtime (`C:\Program Files\Android\Android Studio\jbr`, OpenJDK `25.0.4.1`) and `C:\Program Files\Android\openjdk\jdk-21.0.8` are full JDKs that include `javac.exe` and `jlink.exe`.

---

## 2. Changes Made

### A. Modified `gradle.properties`
Explicitly pointed Gradle to Android Studio's bundled full JDK (JBR):

```properties
org.gradle.jvmargs=-Xmx2048m -Dfile.encoding=UTF-8
org.gradle.java.home=C\:/Program Files/Android/Android Studio/jbr
android.useAndroidX=true
android.nonTransitiveRClass=true
```

### B. Removed `gradle/gradle-daemon-jvm.properties`
- Deleted `gradle/gradle-daemon-jvm.properties` (which pinned `toolchainVersion=25` via Foojay daemon JVM criteria and conflicted with using the configured JDK / IDE Gradle JVM).

### C. Updated `.idea/gradle.xml` (Android Studio IDE setting)
- Added `<option name="gradleJvm" value="#JAVA_INTERNAL" />` under `GradleProjectSettings` so Android Studio uses its embedded JBR (`25.0.4.1`) as the Gradle JDK.

### D. Windows User Environment Variable
- Set User environment variable `JAVA_HOME` to:
  ```text
  C:\Program Files\Android\Android Studio\jbr
  ```

---

## 3. Verification

- **Gradle Sync:** Succeeded.
- **Build (`:app:assembleDebug`):** Succeeded with zero errors.
- **Device Deployment:** Deployed and launched `com.acs.kbemulation_usb` (`MainActivity`) on connected **Samsung Galaxy Tab A7 Lite** (`SM-T220`, serial `R83W50FA7FH`).

---

## 4. Notes & Next Steps for Antigravity IDE

1. **Avoid the Red Hat JRE for Gradle builds:** Ensure Antigravity IDE (and its Java/Gradle extensions) uses a full JDK (`C:\Program Files\Android\Android Studio\jbr` or `C:\Program Files\Android\openjdk\jdk-21.0.8`) rather than the JRE inside `.antigravity-ide\extensions\redhat.java-*\jre\...`.
2. **Machine-specific path in `gradle.properties`:**
   - `org.gradle.java.home=C\:/Program Files/Android/Android Studio/jbr` works locally on this Windows machine, but is a machine-specific absolute path.
   - If this repo will be shared across machines or built from CI, consider moving `org.gradle.java.home` to the user-level `~/.gradle/gradle.properties` (i.e., `C:\Users\albertau123\.gradle\gradle.properties`) or relying on `JAVA_HOME` + IDE JDK settings instead of committing a hardcoded Windows path in project `gradle.properties`.
3. **If regenerating `gradle/gradle-daemon-jvm.properties`:** Do not let Gradle auto-discover the Red Hat extension JRE as a JDK toolchain; if Gradle Daemon JVM criteria are re-enabled later, ensure a full JDK matching the requested version is discovered first (or set `org.gradle.java.installations.auto-detect=false` and configure `org.gradle.java.installations.paths`).
