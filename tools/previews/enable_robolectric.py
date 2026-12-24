"""Turn on Robolectric (the real app code on the JVM, with taps) for the tests named *TapTest, in the CI checkout only.
Nothing here is committed back, and the app's own build never sees it.

    python3 tools/previews/enable_robolectric.py
"""
import sys


def patch(path, old, new):
    s = open(path, encoding="utf-8").read()
    if s.count(old) != 1:
        sys.exit(f"{path}: expected exactly one «{old}»")
    open(path, "w", encoding="utf-8").write(s.replace(old, new))


patch("app/build.gradle.kts", "    buildFeatures {\n        compose = true\n    }",
      "    buildFeatures {\n        compose = true\n    }\n"
      "    testOptions { unitTests { isIncludeAndroidResources = true; all { it.maxHeapSize = \"3g\" } } }")
patch("app/build.gradle.kts", 'implementation("androidx.media3:media3-session:1.6.1")',
      'implementation("androidx.media3:media3-session:1.6.1")\n'
      '    testImplementation("junit:junit:4.13.2")\n'
      '    testImplementation("org.robolectric:robolectric:4.14.1")\n'
      '    testImplementation(composeBom)\n'
      '    testImplementation("androidx.compose.ui:ui-test-junit4")\n'
      '    debugImplementation("androidx.compose.ui:ui-test-manifest")')
print("Robolectric enabled for this checkout")
