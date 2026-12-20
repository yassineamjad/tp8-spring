#!/usr/bin/env bash
set -euo pipefail
source "$(dirname "$0")/common.sh"
cd "$project"
mvn -B verify
bash scripts/stop.sh
bash scripts/run.sh
