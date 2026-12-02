#!/usr/bin/env bash
# Build the mod jar directly against a local Mindustry jar.
# Usage: ./build-direct.sh /path/to/Mindustry.jar   (or export MINDUSTRY_JAR=...)
set -euo pipefail
JAR="${1:-${MINDUSTRY_JAR:-}}"
if [ -z "${JAR}" ]; then
  echo "usage: ./build-direct.sh /path/to/Mindustry.jar  (or set MINDUSTRY_JAR)" >&2
  exit 1
fi

rm -rf build/classes build/jarroot
mkdir -p build/classes
javac --release 8 -encoding UTF-8 -cp "${JAR}" -d build/classes src/dogshitSounds/DogShitSounds.java

mkdir -p build/jarroot
cp mod.hjson build/jarroot/
cp -r assets/* build/jarroot/
cp -r build/classes/dogshitSounds build/jarroot/
jar --create --file DogShitSounds.jar -C build/jarroot .
echo "Built DogShitSounds.jar"
