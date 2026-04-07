# CS4474_Group Project



# Spelling Adventure – HCI Redesign Project

## Overview
Spelling Adventure is a redesigned educational spelling game created as part of an HCI (Human-Computer Interaction) course project.  
The goal of this redesign is to improve **learnability, feedback, engagement, and usability** compared to the original "Spelling Central" application.

This application allows children to practice spelling through multiple interactive game modes while receiving real-time feedback and rewards.



## Features

### Core Gameplay
- Multiple spelling game modes:
  - Classic (type the correct spelling)
  - Unscramble (reorder letters)
  - Missing Letters (fill in blanks)
  - Multiple Choice (select correct answer)

### Word Sources
- Built-in word bank
- Custom word list support
- Ability to add your own words via UI

### Learning & Feedback
- Real-time correctness feedback
- Hint system for assistance
- Streak tracking for motivation

### Rewards System
- Stars earned per correct answers
- Badges unlocked based on performance
- Progress tracking dashboard

### Customization
- Sound toggle (on/off)
- Theme selection
- Clean and modern UI design



## Screens Included

- Main Menu
- Word Source Selection
- Level Selection
- Game Mode Selection
- Gameplay Screen
- Progress Dashboard
- Rewards & Badges
- Custom Word Input
- Settings Panel
- Help / Tutorial Screens



## Project Structure
src/

├── app/

│ └── Main.java

│ 
├── model/
 
│ ├── GameSession.java
 
│ ├── Word.java
 
│ └── WordRepository.java

│
├── ui/

│ ├── MainFrame.java

│ ├── GamePanel.java

│ ├── MainMenuPanel.java

│ ├── LevelSelectPanel.java

│ ├── ModeSelectPanel.java

│ ├── WordSourceSelectPanel.java

│ ├── ProgressPanel.java

│ ├── RewardsPanel.java

│ ├── SettingsPanel.java

│ ├── HelpPanel.java

│ ├── TutorialPanel.java

│ ├── CustomWordsPanel.java

│ ├── SessionSummaryPanel.java

│ ├── ConfettiOverlay.java

│ ├── UITheme.java

│ └── SoundPlayer.java

│

assets/

├── sounds/

│ ├── correct.wav

│ ├── wrong.wav

│ ├── hint.wav

│ └── celebrate.wav

│
└── wordlists/

├── built_in_words.csv

└── custom_words.csv


## How to Run

### Requirements
- Java 17 or higher 

### Steps
1. Open project in Eclipse / IntelliJ
2. Ensure assets folder is in project root
3. Run: Main.java

## CSV Format (Custom Words)

The custom word file must follow this format:


prompt,answer,hint,level


## Notes

- All data is stored locally
- No external libraries used
- Designed for educational use (children)


*Designed to make learning spelling fun, interactive, and engaging!*