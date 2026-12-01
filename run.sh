#!/usr/bin/env bash
# Build (if needed) and launch the game.  Use ./run.sh --selftest to verify the case generator.
cd "$(dirname "$0")"
[ -d out ] || ./build.sh
java -cp out guesswholying.Main "$@"
