# Vanilla Switcher

A client-side Fabric mod for **Minecraft 26.4** that switches your game between plain vanilla and a
crystal-PvP visual preset with a single key.

Everything it changes is a client-side rendering or option setting. It never touches gameplay,
packets or the server.

## What the preset does

While the mod is **on**:

| Feature | Effect |
| --- | --- |
| **Particles** | Blocks particles from spawning, explosions included (vanilla's "Minimal" setting still shows those). Firework sparks are the one exception: vanilla crashes if they are blocked, so they stay visible. |
| **No Fog** | Removes all fog: atmospheric, water, lava, powder snow, blindness and darkness. |
| **Accessibility Settings** | Five separate switches: View Bobbing is turned off, and Distortion Effects, FOV Effects, Darkness Pulsing and Damage Tilt are set from their current value to 0%. Your own values come back when the preset is switched off. A switch that is off leaves that vanilla setting alone. All five are on by default. |
| **Weather Blocker** | Hides falling rain and snow, plus rain splashes. Only your view changes: the weather still happens in the world and rain can still be heard. |
| **Fire/Shield Offsets** | Lowers the first-person fire overlay and the shield. |
| **Armor HUD** | Shows your worn armor next to the hotbar. It steps aside for the offhand slot and the attack indicator, and dims together with the hotbar when a menu is open. |
| **Smooth Lighting Switch** | When on, activating the preset turns vanilla's "Smooth Lighting" off (sharper blocks for PvP), and deactivating turns it back on. When off, the mod never touches it. |
| **Smooth Fullbright** | Raises the light level with a smooth fade in *and* out. Strength 1-15 (1 = vanilla), fade time 1-5 s. Switching back mid-fade turns around smoothly from wherever the brightness currently is. |
| **Render Distance Switch** | Uses one render distance while the mod is on and another while it is off (2-32 chunks each). |
| **Totem Resize** | Resizes the totem in your hands (**Totem Size**) and the pop animation (**Totem Pop Size**). `1.00` is vanilla, `0.40` is 40% of vanilla. The pop is also kept in the centre of the screen. |
| **Alert Toast** | Small on-screen message when the mode changes. |

Every feature has its own on/off switch, so the preset does exactly what you want and nothing else.

## On every launch

View Bobbing is set back to on, and Distortion Effects, FOV Effects, Darkness Pulsing and Damage
Tilt are set back to 100%. This happens whether or not the preset is used.

## Usage

1. Open the settings with the command `/vanillaswitcher`.
2. Click **Activate bind** and press the key that should toggle the preset.
3. Click **Open menu bind** and press the key that should open the settings from now on.

While a bind button says "Press a key...", press **Esc** to clear that bind.
Binding a key that the other bind already uses moves it to the new bind.

Both binds work only while no menu is open.

## Settings screen

The settings are grouped into seven sections, each with a plain text header like the ones on
vanilla's own Video Settings screen (e.g. "Display", "Quality & Performance"):

1. **Visuals**: Particles, No Fog, Fire/Shield Offsets, Armor HUD, Smooth Lighting Switch, Weather Blocker - the
   short-labeled toggles sit two to a row, like vanilla's own Quality & Performance grid
2. **Accessibility Settings**: View Bobbing, Distortion Effects, FOV Effects, Darkness Pulsing, Damage Tilt
3. **Brightness**: Smooth Fullbright, Fullbright Strength, Brightness Transition
4. **Render Distance**: Render Distance Switch, Render Distance (mod ON), Render Distance (mod OFF)
5. **Totem**: Totem Resize, Totem Size, Totem Pop Size
6. **Others**: Alert Toast, Language
7. **Binds**: Activate bind, Open menu bind

### Languages

The **Language** button cycles through **English** (default), **Russian** and **Mixed Russian**.
All text lives in one file, [`Text.java`](src/main/java/net/vanillaswitcher/lang/Text.java), one
line per label with one column per language, so translations are easy to adjust.

## Configuration

Settings are saved to `config/vanillaswitcher.json` when the settings screen is closed.

Brightness, render-distance and accessibility settings are applied when the preset is switched on or off;
everything else takes effect immediately.

## Installation

Requires Minecraft 26.4, [Fabric Loader](https://fabricmc.net/use/) 0.20.1 or newer and
[Fabric API](https://modrinth.com/mod/fabric-api).

Put the mod jar into your `mods` folder.

## Building

Requires JDK 25.

```
gradle build
```

The jar is written to `build/libs/` (named like `vanillaswitcher-2.6.0+mc26.4.jar`).

## Credits

- Armor HUD layout and its offhand / attack indicator behaviour follow
  [uku's Armor HUD](https://github.com/uku3lig/armor-hud).
- The fullbright multiplier, fog and offset techniques follow
  [BactroMod](https://github.com/Bactrosaurus/bactromod).
- The totem-pop resize technique follows [Totem Tweaks](https://github.com/eleqz/totem-tweaks).
- Particle blocking hooks the same method as
  [ParticleCulling](https://github.com/Fix85/ParticleCulling).

## License

[CC0 1.0 Universal](LICENSE)
