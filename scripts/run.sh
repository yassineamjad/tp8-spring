#!/usr/bin/env bash
set -euo pipefail
source "$(dirname "$0")/common.sh"
lock_state
if tracked_process; then
    printf 'Déjà démarré (PID %s).\n' "$pid"
    exit 0
fi
[[ -f $jar ]] || { printf 'JAR introuvable. Lancez scripts/deploy.sh.\n' >&2; exit 1; }
java_bin=${JAVA_HOME:+"${JAVA_HOME}/bin/"}java
nohup "$java_bin" -jar "$jar" >>"$log" 2>&1 < /dev/null 9>&- &
pid=$!
birth=$(process_start "$pid") || { printf 'Échec du démarrage. Consultez %s.\n' "$log" >&2; exit 1; }
printf '%s %s\n' "$pid" "$birth" > "$state"
for ((i = 0; i < 45; i++)); do
    tracked_process || break
    if bash "$project/scripts/healthcheck.sh" >/dev/null 2>&1; then
        printf 'Application prête (PID %s).\n' "$pid"
        exit 0
    fi
    sleep 1
done
if tracked_process; then
    kill -TERM "$pid"
fi
printf 'Le service ne répond pas. Consultez %s.\n' "$log" >&2
exit 1
