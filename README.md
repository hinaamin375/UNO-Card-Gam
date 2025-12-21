# UNO Card Game 🎮

A Java implementation of the classic UNO card game with a graphical user interface.

## 📋 Description

This is a fully functional UNO card game built with Java Swing. Players can enjoy the classic card game experience with special action cards, color selection, and AI opponents.

## ✨ Features

- **Complete UNO gameplay** with all standard rules
- **Graphical User Interface** using Java Swing
- **Special Cards**: Skip, Reverse, Draw Two, Wild, and Wild Draw Four
- **AI Opponents** for single-player mode
- **Color Selection** for Wild cards
- **Win Detection** and game state management
- **Card Animation** and visual feedback

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- NetBeans IDE (optional, but recommended)

### Installation

1. Clone the repository:
```bash
git clone https://github.com/hinaamin375/UNO-Card-Game.git
cd UNO-Card-Game
```

2. Compile the project:
```bash
javac -d bin src/**/*.java
```

3. Run the game:
```bash
java -cp bin Main
```

Or open the project in NetBeans and click Run.

## 🎯 How to Play

1. Launch the game
2. Each player starts with 7 cards
3. Match the top card by color or number
4. Use special cards strategically:
   - **Skip**: Skip the next player's turn
   - **Reverse**: Reverse the direction of play
   - **Draw Two**: Next player draws 2 cards
   - **Wild**: Change the current color
   - **Wild Draw Four**: Change color and next player draws 4 cards
5. Call "UNO" when you have one card left
6. First player to empty their hand wins!

## 🛠️ Technologies Used

- **Java SE**
- **Swing** for GUI
- **Object-Oriented Programming** principles

## 📁 Project Structure

```
UNO/
├── src/           # Source files
├── nbproject/     # NetBeans project files
└── README.md      # This file
```

## 🔮 Future Enhancements

- [ ] Multiplayer network support
- [ ] Sound effects and music
- [ ] Player statistics and leaderboards
- [ ] Custom house rules
- [ ] Mobile version

## 📝 License

This project is open source and available under the [MIT License](LICENSE).

## 👤 Author

**Your Name**
- GitHub: [@hinaamin375](https://github.com/hinaamin375)

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!



### Recent Improvements
- Fixed string comparison issues in `Card` logic for reliable gameplay
- Added helper methods (`isActionCard`, `toString`) to improve card behavior and debugging


