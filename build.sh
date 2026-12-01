#!/usr/bin/env bash
# Compile everything into ./out
set -e
cd "$(dirname "$0")"
mkdir -p out
javac -d out $(find src -name '*.java')
echo "Built into ./out"
