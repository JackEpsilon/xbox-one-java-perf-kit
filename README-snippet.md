### Optional: hide the "Warning! Low disk space!" screen

`xbox-no-disk-warning-0.1.0.jar` skips the screen Minecraft shows every time you open a world when it thinks the app storage is almost full. The Xbox app storage is only about 3 GB, so you will see that screen a lot.

1. Put the jar in `profiles\1.21.11-fabric-0.20.1\mods-library\My mods\` and tick it in the launcher.
2. **Turn off Legacy4J "Save Cache" first** (Legacy4J settings, or `"saveCache": false` in `config\legacy\client_options.json`). With Save Cache on, running out of space really can stop your world from saving.

The in-game "Low disk space!" popup still works, so you still get warned when space really runs out. Source is in `source/`.
