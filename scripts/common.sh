#!/usr/bin/env bash

project=$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)
runtime=${LAB_RUN_DIR:-"$project/run"}
state="$runtime/student-api.pid"
log="$runtime/student-api.log"
jar="$project/target/student-api.jar"

process_start() {
    local stat
    local -a fields
    [[ $1 =~ ^[1-9][0-9]*$ ]] || return 1
    [[ -r /proc/$1/stat ]] || return 1
    stat=$(<"/proc/$1/stat")
    read -r -a fields <<< "${stat##*) }"
    [[ ${fields[0]:-Z} != Z && -n ${fields[19]:-} ]] || return 1
    printf '%s\n' "${fields[19]}"
}

tracked_process() {
    [[ -f $state ]] || return 1
    read -r pid birth < "$state" || return 1
    [[ $(process_start "$pid") == "$birth" && -n $birth ]]
}

lock_state() {
    mkdir -p "$runtime"
    exec 9>"$runtime/.lock"
    flock 9
}
