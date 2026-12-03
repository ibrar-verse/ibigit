# Ibigit

A lightweight, Git-inspired Version Control System built from scratch in Java—featuring custom data structures, SHA-256 hashing, Merkle trees, both CLI and Swing GUI interfaces, and a standalone Windows installer (no Java installation required).

## Features

- **Core Version Control:** Initialize repositories, stage files, commit snapshots, inspect history, create/switch branches, and merge branches.
- **Custom Data Structures:** Built without relying on Java's built-in `HashMap`—uses a custom `CustomHashMap` (separate chaining), `MerkleTree` for commit integrity, and SHA-256 (`HashUtil`) for unique commit IDs.
- **Persistent CLI & Desktop GUI:** Run commands directly in any terminal (like Git) or launch the dark-mode Java Swing GUI.
- **Zero-Dependency Windows Installer:** Packaged with `jpackage` and Inno Setup so it runs on any Windows PC without installing the JDK.

## Installation (Windows)

1. Go to the [Releases](https://github.com/ibrar-verse/ibigit/releases) page and download **`IbigitSetup.exe`**.
2. Run **`IbigitSetup.exe`** and follow the setup wizard (if Windows SmartScreen appears, click **More info → Run anyway**).
3. Restart VS Code or your terminal so the updated `PATH` takes effect.
4. Verify the installation:
   ```powershell
   ibigit help
UsageTerminal (CLI)CommandDescriptionibigit initInitialize a new .ibigit repository in the current folderibigit add <file>Stage a file for the next commitibigit commit "message"Commit staged files with a messageibigit logView commit history on the current branchibigit branch <name>Create a new branchibigit checkout <name>Switch to an existing branchibigit merge <name>Merge another branch into the current branchibigit guiLaunch the desktop GUIQuick Example:PowerShellibigit init
ibigit add notes.txt
ibigit commit "Initial commit"
ibigit branch feature-1
ibigit checkout feature-1
ibigit log
Desktop GUIDouble-click the Ibigit Desktop shortcut or run ibigit (with no arguments) in your terminal.Project StructurePlaintextibigit/
├── src/
│   ├── dsa/        # CustomHashMap, MerkleTree, Commit, HashUtil
│   ├── core/       # Repository (VCS logic & .ibigit/state.ser persistence)
│   ├── ui/         # IbigitGUI (Java Swing interface)
│   └── Main.java   # CLI argument parser & GUI launcher
├── ibigit.ico
└── ibigit_installer.iss