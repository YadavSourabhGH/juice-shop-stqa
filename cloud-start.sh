#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
if [[ "${CODESPACES:-false}" != "true" ]]; then
  echo "Run this script in GitHub Codespaces. For your Mac use start-app.sh."
  exit 2
fi

# All image downloads and storage stay on GitHub's cloud machine.
for attempt in $(seq 1 30); do
  if docker info >/dev/null 2>&1; then break; fi
  sleep 2
done
docker info >/dev/null
container=juice-shop-exam
if docker container inspect "$container" >/dev/null 2>&1; then
  owner=$(docker inspect --format '{{index .Config.Labels "college.stqa.project"}}' "$container")
  if [[ "$owner" != "juice-shop-testing" ]]; then
    echo "A different container is already named $container; choose another name in cloud-start.sh."
    exit 2
  fi
  docker start "$container" >/dev/null
else
  docker run -d --name "$container" \
    --label college.stqa.project=juice-shop-testing \
    -p 127.0.0.1:3000:3000 bkimminich/juice-shop:v20.2.0 >/dev/null
fi
for attempt in $(seq 1 60); do
  if curl --fail --silent --max-time 3 'http://127.0.0.1:3000/rest/products/search?q=apple' >/dev/null; then
    echo "Juice Shop is ready: http://127.0.0.1:3000"
    echo "In the Ports tab, open port 3000 in your browser. Keep its visibility Private."
    echo "Run tests with: bash cloud-tests.sh"
    exit 0
  fi
  sleep 2
done
docker logs --tail 50 "$container"
echo "The app did not become ready. Read the container log above."
exit 1
