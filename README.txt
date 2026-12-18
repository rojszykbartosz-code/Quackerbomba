QUACKERBOMBA - Gradle repackaging project

AUTOMATIC BUILD ON GITHUB:
- Upload the contents of this folder to the root of your GitHub repository.
- Keep the .github/workflows/build.yml file.
- Push/commit to main or master, or open Actions and run "Build QuackerBomba".
- Download the generated JAR from the workflow run's Artifacts section.

LOCAL BUILD:
- Requires Java 21 and Gradle 8.10.2 (or compatible Gradle 8.x).
- Run: gradle clean build
- Output: build/libs/quackerbomba-2.6.0.jar

IMPORTANT LIMITATION:
This project repackages the compiled .class files and resources from the supplied
JAR. It does not reconstruct the original Java source files and does not compile
edited Java source. To change the mod's code, original sources or a decompiled
and properly configured Fabric Loom project are still needed.

Original metadata and license notices from the supplied archive are retained.
This project does not replace the licenses of bundled components.
