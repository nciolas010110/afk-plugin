AfkPlugin

Ein einfaches AFK-Plugin für Paper/Spigot (Minecraft 1.21.10)

Inhalt:
- `src/main/java/de/example/afk/AfkPlugin.java` - Hauptklasse
- `src/main/java/de/example/afk/commands/AfkCommand.java` - /afk Befehl
- `src/main/java/de/example/afk/listeners/AfkListener.java` - Listener
- `src/main/resources/plugin.yml`
- `pom.xml` - Maven Build

Bauen (PowerShell):
```powershell
cd "c:/Users/evoli/OneDrive - gibb Berufsfachschule Bern/Dokumente/discword bot mienecraft/afk-plugin"
mvn clean package
```

Installieren: JAR in den `plugins`-Ordner eines Paper/Spigot Servers kopieren und Server neu starten.
