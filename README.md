# 🎮 AFK Plugin für Minecraft Paper/Spigot

Ein umfassendes AFK-Plugin für **Minecraft Java Edition** (Paper/Spigot Server 1.21.10)

## ✨ Features

Mit `/afk` aktivierst du den AFK-Modus. Während du AFK bist:

- ✅ **Kein Schaden** - Du bist komplett unverwundbar
- ✅ **Kein Hunger** - Dein Food-Level bleibt konstant
- ✅ **Kein PvP** - Andere Spieler können dich nicht angreifen
- ✅ **Keine Bewegung** - Du bleibst an deiner Position
- ✅ **Mobs ignorieren dich** - Keine Mob-Angriffe
- ✅ **Einfacher Toggle** - `/afk` zum An/Ausschalten

## 🛠️ Installation

### 1️⃣ Plugin bauen

**Voraussetzungen:**
- Java 17 oder höher
- Maven

**Bauen mit Maven:**
```powershell
mvn clean package
```

Das fertige Plugin findest du in: `target/afk-plugin-1.0.0.jar`

### 2️⃣ Auf Server installieren

1. Kopiere `afk-plugin-1.0.0.jar` in den `plugins` Ordner deines Paper/Spigot Servers
2. Starte den Server neu oder nutze `/reload` (nicht empfohlen)
3. Fertig! ✅

## 📝 Befehle

| Befehl | Beschreibung | Permission |
|--------|--------------|------------|
| `/afk` | Toggle AFK-Modus an/aus | `afk.use` |

## 🔧 Permissions

- `afk.use` - Erlaubt die Nutzung von `/afk` (Standard: **true** für alle Spieler)

## 📂 Projekt-Struktur

```
afk-plugin/
├── src/main/java/de/example/afk/
│   ├── AfkPlugin.java              # Hauptklasse
│   ├── commands/
│   │   └── AfkCommand.java         # /afk Befehl
│   └── listeners/
│       └── AfkListener.java        # Event Listener
├── src/main/resources/
│   └── plugin.yml                  # Plugin Konfiguration
├── pom.xml                         # Maven Build
└── README.md
```

## 🎯 Kompatibilität

- **Minecraft Version:** 1.21.10 (Java Edition)
- **Server Software:** Paper / Spigot
- **Java Version:** 17+

## 📜 Lizenz

Dieses Projekt ist für Test- und Lernzwecke erstellt.

## 🐛 Bug Reports & Feature Requests

Öffne ein Issue auf GitHub falls du Bugs findest oder neue Features möchtest!

---

## 📊 Grafana Homelab Dashboard

Im Ordner `grafana/dashboards/` befindet sich ein importierbares Grafana-Dashboard für das Homelab.

### Wo liegt die Datei?

```
grafana/
└── dashboards/
    └── meine-dienste.json
```

### Import in Grafana

1. Grafana öffnen → **Dashboards** → **Import**
2. Auf **"Upload dashboard JSON file"** klicken
3. Datei `grafana/dashboards/meine-dienste.json` auswählen
4. Auf **Import** klicken – fertig! ✅

> **Hinweis:** Das Dashboard nutzt ausschließlich Text-Panels (kein Datasource nötig).  
> Die Monitoring-Panels (CPU/RAM/Disk/Network) sind Platzhalter und werden aktiv, sobald Prometheus + Node Exporter konfiguriert sind.

### Dashboard-Inhalt

| Abschnitt | Beschreibung |
|-----------|-------------|
| 📋 Übersicht | Netzwerk-Infos, Proxmox, Grafana-URL, WireGuard-Hinweis |
| 🔗 Quick Links | Direktlinks zu allen 12 Diensten (Infrastruktur / Smart Home & KI / Server & Web) |
| 📋 VM / IP Übersicht | Alle VMs SRV_HA_01–SRV_VPN_01 + NAS mit OS, IP, Zweck |
| 🔌 Ports & Extern | Alle relevanten Ports mit Protokoll und Erreichbarkeit |
| 📊 Monitoring | Platzhalter für CPU, RAM, Disk, Network (PromQL vorbereitet) |
| 🟢 Service-Status | Platzhalter für Uptime Kuma Integration |
| 📝 Notizen & ToDo | Fehlende Backups/USV, nächste Schritte |

---

**Entwickelt mit ❤️ für Minecraft Server**
