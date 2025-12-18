#!/bin/sh

set -euo pipefail

if [ -z "${JAVA_HOME:-}" ]; then
  JAVA_EXE="$(command -v java || true)"
  if [ -z "$JAVA_EXE" ]; then
    echo "Error: JAVA_HOME is not set and no 'java' command could be found in your PATH." >&2
    exit 1
  fi
else
  JAVA_HOME="${JAVA_HOME%/}"
  JAVA_EXE="$JAVA_HOME/bin/java"
  if [ ! -x "$JAVA_EXE" ]; then
    echo "Error: JAVA_HOME is set to an invalid directory: $JAVA_HOME" >&2
    echo "Please set the JAVA_HOME environment variable to match your Java installation." >&2
    exit 1
  fi
fi

WRAPPER_JAR="$(cd "$(dirname "$0")" && pwd -P)/.mvn/wrapper/maven-wrapper.jar"
WRAPPER_LAUNCHER=org.apache.maven.wrapper.MavenWrapperMain
WRAPPER_URL="https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.3.2/maven-wrapper-3.3.2.jar"

if [ ! -r "$WRAPPER_JAR" ]; then
  if [ -n "${MVNW_REPOURL:-}" ]; then
    WRAPPER_URL="$MVNW_REPOURL/org/apache/maven/wrapper/maven-wrapper/3.3.2/maven-wrapper-3.3.2.jar"
  fi
  if [ "${MVNW_VERBOSE:-false}" = "true" ]; then
    echo "Couldn't find $WRAPPER_JAR, downloading it ..."
    echo "Downloading from: $WRAPPER_URL"
  fi
  download() {
    if command -v curl >/dev/null 2>&1; then
      curl -fsSL "$WRAPPER_URL" -o "$WRAPPER_JAR"
    elif command -v wget >/dev/null 2>&1; then
      wget -q "$WRAPPER_URL" -O "$WRAPPER_JAR"
    else
      return 1
    fi
  }
  if ! download; then
    echo "Error: Failed to download $WRAPPER_URL" >&2
    exit 1
  fi
fi

exec "$JAVA_EXE" -cp "$WRAPPER_JAR" $WRAPPER_LAUNCHER "$@"
