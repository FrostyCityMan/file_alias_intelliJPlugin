# File Alias IntelliJ Plugin

This project contains a proof‑of‑concept IntelliJ IDEA plugin that allows you to attach custom aliases to files in the Project view.  The plugin decorates file nodes in the Project tree by appending an alias in brackets (e.g. `MainController.java [AUTH‑MAIN]`) and provides context menu actions to set, edit, or remove these aliases.

The plugin is implemented in Kotlin and uses the IntelliJ Platform SDK.  It defines a persistent `AliasService` to store aliases on a per‑project basis, a `ProjectViewNodeDecorator` to render the aliases in the Project view, and three `AnAction` classes for user interactions.

This repository currently contains the initial skeleton of the plugin source code.  To build and test the plugin, you can import the project into IntelliJ IDEA and set up a Gradle build script based on the IntelliJ Platform Plugin template.