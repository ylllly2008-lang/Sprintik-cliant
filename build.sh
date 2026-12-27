#!/usr/bin/env bash
set -e
if ! command -v gradle >/dev/null 2>&1; then
    echo "Gradle not found in PATH. Install Gradle 8.13+ or open build.gradle in IntelliJ IDEA."
    exit 1
fi
gradle wrapper --gradle-version 8.13
./gradlew build
echo "Done! Copy build/libs/sprintikclient-1.0.0.jar to .minecraft/mods/"
