Xbox One / One X - Minecraft Java 1.21.11 Performance Kit
=========================================================
Works on the normal BBC Launcher Xbox One build (1.0.57.0, v623-public). No patched launcher needed.
Do NOT use the 1.0.623.0 builds; those are Series X|S only.
Needs: Xbox in Dev Mode, BBC Launcher, Device Portal on a PC.

Result on an Xbox One X at 1080p: about 36-39 FPS before, 65-85+ FPS after.

1) Profile
   - In BBC Launcher, install 1.21.11 with Fabric 0.20.1.
   - If it says "couldn't locate the game": in Device Portal open
     LocalState\profiles\1.21.11-fabric-0.20.1\minecraft-classpath.txt, add the line  client.jar  at the end, upload it back.

2) Mods (get them from the launcher's mod browser)
   Sodium 0.8.15, Lithium, FerriteCore, ModernFix, ImmediatelyFast, EntityCulling,
   MoreCulling + Cloth Config, Fabric API (plus Legacy4J + Factory API if you want the console look).

3) The fix mod (THIS IS THE IMPORTANT ONE)
   - Upload xbox-provoking-fix-0.1.0.jar to
     LocalState\profiles\1.21.11-fabric-0.20.1\mods-library\My mods\
   - Tick it in the launcher's Mods screen. Hand-added mods only load if they are in "My mods" AND ticked.
   - Without it, Sodium runs at 6-11 FPS on Xbox One. With it, Sodium is the fastest option.
   - Check: logs\native-minecraft.log should contain  [XboxProvokingFix] glProvokingVertex set to FIRST_VERTEX_CONVENTION

4) Java settings
   - Upload minecraft-jvm-args.txt to LocalState\profiles\1.21.11-fabric-0.20.1\
   - Heap stays at 2 GB max. This makes memory-cleanup pauses ~24 ms instead of ~60 ms.

5) In-game settings
   - Sodium > Advanced: Use Persistent Mapping OFF
   - Sodium > Performance: Chunk update threads 2-4, Always defer chunk updates ON
   - If facing stuttering and lag turn Clouds off, biome blend off, entity shadows off. Max framerate: 60 (or 120 on a 120 Hz/VRR TV)
   - Legacy4J: Animated Character OFF (paper doll costs ~10 FPS)
   - Legacy4J: Save Cache OFF (stops lost builds when storage is full)

Storage: the app only gets about 3 GB. Keep worlds and mods small.

Why it works: BBC Launcher's Mesa (OpenGL on D3D12) emulates OpenGL's "last vertex" rule by
rewriting index buffers on the CPU and reading them back from the GPU on every draw that uses
flat shading. Sodium's terrain uses flat shading, so that ran thousands of times a second.
The mod switches OpenGL to "first vertex", which D3D12 does natively, so the rewrite is skipped.
Source code is in the source folder.

Thanks to BBCPrince (BBC Launcher), and the Sodium, Lithium and Legacy4J developers.
