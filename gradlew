#!/usr/bin/env sh
#
# Minimal Gradle wrapper script (POSIX shell).
# Note: the gradle-wrapper.jar is intentionally not included in this repo snapshot.
# Generate it with: `gradle wrapper` (see README).
#

set -eu

DIR="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"

if [ ! -f "$DIR/gradle/wrapper/gradle-wrapper.jar" ]; then
  echo "ERROR: gradle/wrapper/gradle-wrapper.jar is missing."
  echo "Run: gradle wrapper --gradle-version 8.7"
  exit 1
fi

JAVA_CMD="${JAVA_HOME:-}/bin/java"
if [ ! -x "$JAVA_CMD" ]; then
  JAVA_CMD="java"
fi

exec "$JAVA_CMD" -classpath "$DIR/gradle/wrapper/gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain "$@"

