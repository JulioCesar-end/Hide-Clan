# 🎮 Hide Clan - ClanHider Module

Modern Minecraft client module for hiding clan members with an intuitive GUI interface.

## ✨ Features

### 🔒 Hidden Category System
- **Secret Access**: Press `Ctrl + P` to unlock the HIDDEN category
- **Complete Protection**: Modules in HIDDEN category are invisible in search and sidebar
- **Exclusive Access**: Only accessible by users who know the secret key combination

### 🎨 Modern GUI Interface
- **Clean Design**: Modern dark theme with purple accents
- **Tag Management**: Save and manage multiple clan tags
- **Visual Feedback**: Active tags highlighted with purple border
- **Easy Editing**: Click to edit, Enter to save, Esc to cancel

### 🏷️ ClanTag System
- **Multiple Tags**: Save unlimited clan tags
- **Quick Switch**: Click any saved tag to activate it
- **Easy Removal**: Click the × button to remove tags
- **Visual Organization**: Tags displayed in a clean list format

### 👥 Clan Hiding Features
- **Hide Members**: Automatically hide players with matching clan tag
- **Ignore Attack**: Prevent attacking clan members
- **Invisible Mode**: Make clan members invisible
- **Real-time Updates**: Instant visual updates when tags change

## 🚀 Installation

1. Download the latest release
2. Place the mod file in your `.minecraft/mods` folder
3. Launch Minecraft with the appropriate mod loader
4. Press `Right Shift` to open the ClickGUI

## 🎯 Usage

### Accessing ClanHider
1. Open ClickGUI (`Right Shift`)
2. Press `Ctrl + P` to unlock HIDDEN category
3. Click on the HIDDEN category in the sidebar
4. Enable ClanHider module

### Managing Clan Tags
1. Click on "ClanTag (X)" field
2. Type your clan tag
3. Press `Enter` to save
4. Tag appears in "Tags Salvas" list below

### Using Saved Tags
- **Activate**: Click on any saved tag to activate it
- **Remove**: Click the red × button to remove a tag
- **Switch**: Click different tags to switch between them

## ⚙️ Module Settings

- **Hide**: Toggle clan member hiding
- **ClanTag**: Current active clan tag
- **Ignore Attack**: Prevent attacking clan members
- **Invisible**: Make clan members invisible

## 🎨 Interface Features

### Modern Design
- Dark theme with purple accents (#8A2BE2)
- Smooth animations and transitions
- Rounded corners and modern styling
- Intuitive layout and organization

### Tag List
- Visual section header "Tags Salvas (X)"
- Active tag highlighted with purple border
- Hover effects for better UX
- Compact and organized layout

## 🔧 Technical Details

### Built With
- Java
- Minecraft Forge/Fabric
- Custom GUI framework
- Event-driven architecture

### Key Components
- `ClanHider.java`: Main module logic
- `NewClickGuiScreen.java`: Modern GUI interface
- `CommandManager.java`: Command handling
- `TargetManager.java`: Target system

## 📝 Development

### Project Structure
```
OrangeX-Client-master/
├── OrangeX/
│   └── src/main/java/cn/xiaozhou233/orangex/
│       ├── module/impl/render/ClanHider.java
│       ├── ui/clickgui/NewClickGuiScreen.java
│       ├── manager/CommandManager.java
│       └── ...
└── README.md
```

### Building
```bash
./gradlew build
```

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🙏 Acknowledgments

- Modern GUI design inspired by contemporary UI/UX principles
- Built with focus on user experience and functionality
- Special thanks to the Minecraft modding community

## 📞 Support

For issues, questions, or suggestions:
- Open an issue on GitHub
- Contact: [Your Contact Info]

---

**Made with ❤️ for the Minecraft community**
