#!/usr/bin/env bash
set -euo pipefail

# Bootstraps a Minecraft 26.2 Fabric server with:
# - Fabric Loader
# - Fabric API
# - WorldEdit 7.4.4 Fabric/NeoForge mod
# - this hybrid compatibility mod
#
# This is the currently runnable WorldEdit path. The Bukkit WorldEdit plugin
# path is intentionally not claimed as supported until the CraftBukkit bridge is real.

MC_VERSION="${MC_VERSION:-26.2}"
FABRIC_INSTALLER_VERSION="${FABRIC_INSTALLER_VERSION:-1.1.1}"
FABRIC_API_URL="${FABRIC_API_URL:-https://cdn.modrinth.com/data/P7dR8mSH/versions/Cpy2Px2f/fabric-api-0.154.0%2B26.2.jar}"
WORLDEDIT_URL="${WORLDEDIT_URL:-https://cdn.modrinth.com/data/1u6JkXh5/versions/j2w3GmPv/worldedit-mod-7.4.4.jar}"
SERVER_DIR="${SERVER_DIR:-run/worldedit-fabric-26.2}"
HYBRID_JAR="${HYBRID_JAR:-target/fabric-paper-hybrid-26-0.1.0-SNAPSHOT.jar}"

mkdir -p "$SERVER_DIR/mods"

if [[ ! -f "$HYBRID_JAR" ]]; then
  echo "Hybrid jar not found at $HYBRID_JAR; building it first..."
  mvn -q test package
fi

INSTALLER="$SERVER_DIR/fabric-installer-${FABRIC_INSTALLER_VERSION}.jar"
if [[ ! -f "$INSTALLER" ]]; then
  curl -L -o "$INSTALLER" "https://maven.fabricmc.net/net/fabricmc/fabric-installer/${FABRIC_INSTALLER_VERSION}/fabric-installer-${FABRIC_INSTALLER_VERSION}.jar"
fi

java -jar "$INSTALLER" server -mcversion "$MC_VERSION" -downloadMinecraft -dir "$SERVER_DIR"

curl -L -o "$SERVER_DIR/mods/fabric-api-0.154.0+26.2.jar" "$FABRIC_API_URL"
curl -L -o "$SERVER_DIR/mods/worldedit-mod-7.4.4.jar" "$WORLDEDIT_URL"
cp "$HYBRID_JAR" "$SERVER_DIR/mods/"

echo "eula=true" > "$SERVER_DIR/eula.txt"
cat > "$SERVER_DIR/server.properties" <<'PROPS'
online-mode=false
motd=Fabric Paper Hybrid 26 + WorldEdit smoke server
server-port=25565
view-distance=6
simulation-distance=4
spawn-protection=0
PROPS

cat <<EOF
Prepared Fabric $MC_VERSION server in: $SERVER_DIR
Mods installed:
  - Fabric API 0.154.0+26.2
  - WorldEdit 7.4.4 Fabric
  - $(basename "$HYBRID_JAR")

Run it with:
  cd "$SERVER_DIR"
  java -Xms1G -Xmx2G -jar fabric-server-launch.jar nogui
EOF
