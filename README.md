# TimeCityChaos — Minecraft Plugin

TimeCityChaos is a chaos plugin designed for a custom Minecraft world called `TimeCity`. It randomly alters the world’s time, weather, and entity behavior — creating an unpredictable and thrilling experience for players.

## 🌪️ Features

- ✅ Auto-creates/loads the `TimeCity` world on server start
- 🕓 Random time switching (day, noon, sunset, midnight)
- 🌧️ Random weather: clear, rain, thunderstorm
- 🚶‍♂️ Random walk speed changes for players
- 🧠 Toggle mob AI randomly (mobs freeze or move)
- 🧾 Simple `/timecity on|off` command to enable/disable chaos
- 🔁 Runs chaos effects every few seconds using scheduled tasks

## 🧠 Command Usage

| Command           | Description                     |
|------------------|---------------------------------|
| `/timecity on`   | Enable chaos in TimeCity world   |
| `/timecity off`  | Disable chaos in TimeCity world  |

## 🛠️ Installation

1. Drop the `TimeCityChaos.jar` into your `plugins` folder.
2. Make sure the [MultiversalCore](https://www.spigotmc.org/resources/multiversion-core.123456/) plugin is installed.
3. Start your server — the plugin will auto-create a `TimeCity` world if it doesn't exist.

## 💡 Notes

- The plugin only affects players inside the `TimeCity` world.
- All chaos effects run every **5 seconds** (100 ticks).
- Use this for **mini-games, events, or chaotic challenges**.

## 👨‍💻 Developer

Made with ❤️ by Artic Blue

---
