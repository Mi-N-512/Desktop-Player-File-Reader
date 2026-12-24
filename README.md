<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/images/banner-dark.png">
    <img src="docs/images/banner-light.png" width="820" alt="Player File Reader: Reads hash-delimited player records and appends an entered name.">
  </picture>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-e76f00?logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Swing%20dialogs-6e7681" alt="Swing dialogs">
</p>

<p align="center">
  <a href="#see-it-in-action">See it in action</a> ·
  <a href="#build-and-run">Build and run</a> ·
  <a href="#known-limitations">Known limitations</a>
</p>

Reads hash-delimited player records and appends an entered name. It asks its questions in small pop-up windows and prints the answer to the console.

This is a revision exercise.

## See it in action

<p align="center">
  <img src="docs/images/demo.webp" width="622" alt="Animated walkthrough: one window and the printed result. The same steps are shown below.">
</p>

<table>
  <tr>
    <td align="center" width="100%"><img src="docs/screenshots/step-01.png" width="360" alt="Input window asking &quot;Enter name&quot; with &quot;Kim#Naidoo#61&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 1.</b> It asks “Enter name” Sample answer: <code>Kim#Naidoo#61</code></td>
  </tr>
</table>

What it prints:

```text
Player1
Example
23

Player2
Example
26

Player3
Example
29

Player4
Example
32

Player5
Example
35

Player6
Example
38

Player7
Example
…
```

<details>
<summary><b>About these pictures</b></summary>

- The pictures come from the real program, run on a separate hidden desktop with sample input.
- The answers typed in are made up.

</details>

## Build and run

Use JDK 21 and Apache Ant 1.10+. Run from this repository root.

```text
ant jar
```

Run a selected entrypoint after a successful build (PowerShell/Windows):

```text
java -cp "build/classes;lib/*" readandwritetextfiles.ReadandWriteTextFiles
```

On Linux/macOS replace the classpath semicolon with a colon. Swing applications need a graphical desktop.

Entrypoints:

- `readandwritetextfiles.ReadandWriteTextFiles`

No meaningful original automated test suite was found. A successful build is not proof that every feature works.

## Known limitations

- Append format does not match three-field reader schema, breaking future reads; requires existing file.

<details>
<summary><b>Technical notes</b></summary>

### Stack and structure

Java SE; Java SE Swing/AWT. Build system: Ant. Verified with JDK 21.0.1. Original configured Java level: 1.8.

`src/` contains application source where present; Maven projects use `src/main/java` and `src/test/java`. `nbproject/` and `build.xml` preserve portable NetBeans Ant build definitions.

### Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

Dataset layouts and preparation:

- PlayerInfo.txt: Three hash-delimited fields: first name, surname, integer score; one record per line.

Bundled text records are synthetic examples replacing original records; they are not real people or production data. Some exercises write to these files, so use a disposable local copy for runs.

### Verification

Build passed.

### Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.

</details>
