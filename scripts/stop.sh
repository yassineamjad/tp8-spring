#!/usr/bin/env bash
set -euo pipefail
source "$(dirname "$0")/common.sh"
lock_state
if ! tracked_process; then
    rm -f -- "$state"
    printf 'Application arrêtée.\n'
    exit 0
fi
kill -TERM "$pid"
for ((i = 0; i < 30; i++)); do
    if ! tracked_process; then
        rm -f -- "$state"
        printf 'Application arrêtée.\n'
        exit 0
    fi
    sleep 1
done
printf 'Le processus %s est encore actif.\n' "$pid" >&2
exit 1
