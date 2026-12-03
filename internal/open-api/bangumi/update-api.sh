#!/bin/zsh
curl -fsSL 'https://next.bgm.tv/p1/openapi.json' | jq . > ./openapi.json
