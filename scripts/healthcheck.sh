#!/usr/bin/env bash
set -euo pipefail
curl -fsS --max-time 3 "http://127.0.0.1:${SERVER_PORT:-18015}/actuator/health/readiness"
