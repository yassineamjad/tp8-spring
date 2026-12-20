#!/usr/bin/env bash
set -euo pipefail
source "$(dirname "$0")/common.sh"
tail -n "${LAB_LOG_LINES:-40}" "$@" -- "$log"
