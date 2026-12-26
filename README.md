![banner](https://cdn.modrinth.com/data/cached_images/e7a4607f4708290340eca82e345ece311399d99f_0.webp)

**DLib** is a Minecraft library mod, which I plan to use in all of my mods (some of which include: (i) PVP Essentials (ii) Lifesteal, and many more)

## **Features**
- -- v1.0.2 --
- A easy to use config system


## **Minecraft Compatibility**
- 1.20 – 26.4.1 (Fabric, all stable releases in between)


## **Building**
All supported Minecraft versions are built from this single branch using
[Stonecutter](https://stonecutter.kikugie.dev/). Run `./gradlew build` to build every
version, or target one with `./gradlew :26.4.1:build`. Each jar is written to
`versions/<minecraft-version>/build/libs/`. Version-specific API differences are isolated
in the `ClientCompat`/`RenderUtil` helpers and Stonecutter conditional blocks.


## **Usage**
The documentation for this mod is not yet available.
