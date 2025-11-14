# Zoo-Management-System

Dieses Projekt ist ein Java-Konsolenprogramm, das im Rahmen des Ausbildungsblocks **Programmierung III** entwickelt wurde. Es ermöglicht dem Benutzer, Tiere zu einem Zoo hinzuzufügen und deren Eigenschaften festzulegen. Nach jedem hinzugefügten Tier kann der Benutzer sich die aktuelle Liste aller Tiere anzeigen lassen.

## Projektstruktur

Das Projekt besteht aus folgenden Klassen:

- **Main**: Einstiegspunkt des Programms, steuert die Benutzerinteraktion.
- **Animal**: Abstrakte Basisklasse für alle Tiere.
- **Cat**: Repräsentiert eine Katze, erbt von `Animal`.
- **Dog**: Repräsentiert einen Hund, erbt von `Animal`.
- **Zoo**: Verwaltet die Sammlung aller Tiere.

## Funktionsweise

1. Der Benutzer gibt an, welches Tier er hinzufügen möchte (Katze oder Hund).
2. Danach werden die Attribute des Tieres abgefragt:
    - Name
    - Alter
    - Farbe
3. Das Tier wird dem Zoo hinzugefügt.
4. Optional kann der Benutzer die aktuelle Liste aller Tiere ausgeben lassen.

## Technologien

- Programmiersprache: Java
- Build-Tool: Maven
- Testing: JUnit Jupiter (als Dependency in der `pom.xml`)

### Maven Dependency für JUnit Jupiter

```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.9.3</version>
    <scope>test</scope>
</dependency>
```

## Warum die Java-Version als Property in der `pom.xml`?

In der `pom.xml` wird die Java-Version als Property festgelegt, z. B.:

```xml
<properties>
    <maven.compiler.source>17</maven.compiler.source>
    <maven.compiler.target>17</maven.compiler.target>
</properties>
```

Sinn und Zweck:

- Portabilität: Stellt sicher, dass alle Entwickler und Build-Umgebungen dieselbe Java-Version verwenden.
- Konsistenz: Verhindert Probleme durch unterschiedliche Sprachfeatures oder inkompatible Bytecode-Versionen.
- Automatisierung: CI/CD-Pipelines können sich darauf verlassen, dass die korrekte Version genutzt wird.



***Autorin: Aurora Lux Pruß***

