<p align="center">
  <img src="https://capsule-render.vercel.app/api?type=rect&color=0:0A0E16,60:1B2536,100:3A2F1B&height=170&section=header&text=GUESS%20WHO'S%20LYING&fontSize=46&fontColor=D8B25E&fontAlign=50&fontAlignY=42&desc=A%20level-based%20deduction%20game&descSize=18&descColor=8F9BAD&descAlignY=66" width="100%" alt="Guess Who's Lying">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/CASE%20FILES-100-D8B25E?style=flat-square" alt="100 case files">
  <img src="https://img.shields.io/badge/MYSTERIES-8-C24646?style=flat-square" alt="8 mysteries">
  <img src="https://img.shields.io/badge/SOLVABLE-100%25%20VERIFIED-52A86E?style=flat-square" alt="Verified solvable">
  <img src="https://img.shields.io/badge/DEPENDENCIES-NONE-5480B8?style=flat-square" alt="No dependencies">
  <img src="https://img.shields.io/badge/JAVA-SWING-ED8B00?style=flat-square&logo=openjdk&logoColor=white" alt="Java Swing">
</p>

```text
┌──────────────────────────────────────────────────────────────┐
│  CONFIDENTIAL                                    CASE 001-100 │
│                                                              │
│  SUBJECT : Many alibis, one lie.                             │
│  YOUR JOB: Find the liar before they walk free.              │
│  RULE #1 : Evidence never lies. Suspects do.                 │
└──────────────────────────────────────────────────────────────┘
```

<a id="case-index"></a>
## 🗂️ Case Index

| # | Section | What's inside |
|:-:|---|---|
| 01 | [Briefing](#briefing) | What the game is |
| 02 | [Standing Orders](#standing-orders) | The rules, scoring and lives |
| 03 | [Solve a Case](#solve-a-case) | A mini-case you can crack right here |
| 04 | [The Engine](#engine) | How every case is generated and proven fair |
| 05 | [Escalation Ladder](#escalation-ladder) | How difficulty grows across 100 levels |
| 06 | [Architecture](#architecture) | How the code fits together |
| 07 | [Open the Case](#open-the-case) | Compile and run in three commands |
| 08 | [Open Investigations](#open-investigations) | Roadmap |
| 09 | [Personnel](#personnel) | The team |

---

<a id="briefing"></a>
## 📂 Briefing

A sapphire vanishes from a museum gala. A merger memo leaks to a reporter. A wedding cake collapses an hour before the reception.

Every suspect hands you an alibi. **Exactly one of them is lying.**

You get a handful of questions, three lives and a case file that fills up as you dig. Cross-check who claims to be where against what the hard evidence and the other witnesses say. Somewhere, one story has a crack in it.

Guess Who's Lying is a desktop puzzle game written in plain Java Swing. It has **100 procedurally generated cases**, hand-drawn (well, code-drawn) suspects with changing expressions, a leaderboard, and a solver that guarantees you are never handed an unfair case.

---

<a id="standing-orders"></a>
## 📜 Standing Orders

> **Order 1. Every case has exactly one liar.**
> Everyone else is telling the truth, including about what they saw.

> **Order 2. Evidence is always true.**
> Footage, keycard logs and time-stamped photos never contradict reality.

> **Order 3. The liar's sightings may be false.**
> Do not trust a single witness blindly. Look for two independent people who agree.

> **Order 4. Questions are limited.**
> Each new answer costs 1 from your budget. Re-reading an answer you already have is free.

> **Order 5. Three lives per run.**
> A wrong accusation costs one. Out of lives, the liars walk.

### Scoring

```text
Correct accusation = 100 + (level × 5) + (unused questions × 20) + (lives left × 10)
```

Unused questions are worth money, so ask only what you need.

---

<a id="solve-a-case"></a>
## 🔍 Try It: Solve a Case on Paper

Here is a small case written the way the game would present it. You have everything you need, so try it before opening the envelope.

> **The Vanishing Sapphire**, 9:30 PM. Three suspects, one liar.

**Claimed alibis**

| Suspect | Claims to have been |
|---|---|
| Maya Collins, *Curator* | in the East Gallery, admiring the paintings |
| Marcus Bell, *Night Guard* | in the security office, watching the monitors |
| Priya Nair, *Caterer* | in the catering kitchen, plating desserts |

**Evidence on file**

- Security footage places Maya in the East Gallery at 9:30 PM.
- A keycard log confirms Priya was in the catering kitchen at 9:30 PM.

**Sightings gathered**

| Witness | Said |
|---|---|
| Maya | *"I'm fairly sure Marcus was at the loading dock at 9:30 PM."* |
| Priya | *"When I looked over, Marcus was at the loading dock."* |
| Marcus | *"I noticed Priya in the rooftop garden around 9:30 PM."* |

**Who is the liar?**

<details>
<summary><strong>🔒 Open the sealed envelope</strong></summary>
<br>

**It's Marcus.**

1. The evidence puts Maya and Priya exactly where they said they were, so their alibis are true. Neither can be the liar.
2. Maya and Priya, now known to be truthful, both place Marcus at the loading dock. He claimed the security office.
3. Marcus also placed Priya in the rooftop garden, which the keycard log disproves.

His alibi fails against two witnesses, and his own statement fails against the evidence.

</details>

This is the same chain of reasoning the game expects on every level, with more suspects and fewer clues as you climb.

---

<a id="engine"></a>
## ⚙️ The Engine

Cases are never hand-written. Each one is generated from a random seed, then **proven solvable** before you see it.

```mermaid
flowchart LR
    A([Pick level]) --> B[Choose a scenario and suspects]
    B --> C[Assign true locations]
    C --> D[Pick one liar and a false alibi]
    D --> E[Write sightings and evidence]
    E --> F{Solver: exactly one<br/>possible liar?}
    F -->|No| B
    F -->|Yes| G([Serve the case])
```

The check lives in `GameEngine.candidates()`. For every suspect, it asks: *if this person were the liar, and everyone else told the truth, could all the evidence and statements still hold?* A case is served only when the answer is yes for **one suspect and one suspect only**, and that suspect is the real liar.

Want proof? Run the built-in self-test. It generates 20 random cases for each of the 100 levels and reports any that are ambiguous or unsolvable.

```bash
java -cp out guesswholying.Main --selftest
```

---

<a id="escalation-ladder"></a>
## 📈 Escalation Ladder

| Levels | Suspects | Evidence | What changes |
|:-:|:-:|:-:|---|
| 1 – 25 | 3 | 2 | Every suspect is in a different place. |
| 26 – 50 | 4 | 2 | Suspects can now share locations. |
| 51 – 60 | 5 | 2 | A bigger suspect pool. |
| 61 – 75 | 5 | 1 | Less hard evidence to lean on. |
| 76 – 100 | 6 | 1 | The largest pool, with the leanest question budget. |

The question budget also tightens as levels rise, so later cases reward careful, efficient questioning.

### The Eight Mysteries

| 💎 The Vanishing Sapphire | 📄 The Leaked Merger Memo | 🎂 The Ruined Wedding Cake | 📝 The Stolen Exam Papers |
|:-:|:-:|:-:|:-:|
| 🌸 The Missing Orchid Seeds | 📿 The Penthouse Necklace | 🎭 The Sabotaged Premiere | 📜 The Rare Manuscript |

---

<a id="architecture"></a>
## 🏗️ Architecture

The code is split into packages by responsibility. Dependencies only point downward, so the engine never touches Swing screens.

```text
src/guesswholying/
├── Main.java                  entry point (--selftest runs the solver check)
├── engine/                    generate, verify and describe cases
│   ├── GameEngine.java
│   ├── Case.java
│   ├── Scenario.java
│   ├── ScenarioData.java
│   └── SelfTest.java
├── suspects/                  randomized faces drawn with Java2D
│   ├── Traits.java
│   ├── Mood.java
│   ├── Portrait.java
│   └── PortraitPainter.java
├── ui/                        colors, fonts and custom Swing components
│   ├── Theme.java
│   ├── UiKit.java
│   ├── Screen.java
│   ├── Paper.java
│   └── Btn.java
├── model/
│   └── PlayerScore.java       leaderboard row
└── screens/                   the game window and every screen
    ├── GameState.java
    ├── ProgressStore.java
    ├── MenuScreens.java
    ├── BriefingScreen.java
    ├── InterrogationScreen.java
    ├── ResultScreens.java
    ├── GameFlow.java
    └── GuessWhosLying.java
```

The screens package is a single inheritance stack, each layer adding one part of the game:

```text
GameState          shared state, navigation, HUD
  └─ ProgressStore       saved progress and leaderboard
      └─ MenuScreens         menu, how-to, settings, levels, leaderboard
          └─ BriefingScreen      case briefing
              └─ InterrogationScreen   suspects, questions, case file
                  └─ ResultScreens       verdict and game over
                      └─ GameFlow            start run, new case, quit
                          └─ GuessWhosLying      game window
```

Progress and the leaderboard are saved to `~/.guesswholying/`.

---

<a id="open-the-case"></a>
## 🚪 Open the Case

You only need a **JDK (11 or newer)** and **Git**. There is no database, server or external library.

```bash
git clone https://github.com/mthwgpt/Guess-Who-s-Lying-A-Level-Based-Deduction-Game.git
cd Guess-Who-s-Lying-A-Level-Based-Deduction-Game
./build.sh
./run.sh
```

The game opens in its own window. Enter a detective name, pick a level and start questioning.

<details>
<summary><strong>🛟 Troubleshooting</strong></summary>
<br>

| Problem | Fix |
|---|---|
| `Could not find or load main class` | Run from the project root with `./run.sh`, or `java -cp out guesswholying.Main`. |
| `javac` is not recognized | Install a JDK and add it to your `PATH`. |
| Window looks cramped | The minimum size is 1020 × 720. Maximize it or use a larger display. |

</details>

---

<a id="open-investigations"></a>
## 🧷 Open Investigations

- [ ] More mystery scenarios
- [ ] Sound effects and music
- [ ] New question and clue types
- [ ] A tutorial case for first-time players
- [ ] A daily challenge mode

---

<a id="personnel"></a>
## 🕴️ Personnel

| Agent | GitHub |
|---|---|
| Gupit, Mathew D. | [@mthwgpt](https://github.com/mthwgpt) |
| Ladea, Jenivie L. | [@evinejiji](https://github.com/evinejiji) |
| Ona, Rob Aldrin M. | [@robaldrinona-creator](https://github.com/robaldrinona-creator) |

### Special thanks

To our instructor, **Ms. Fatima Marie Agdon** of **Batangas State University, Alangilan Campus**, for the guidance behind this project, and to every classmate and friend who played a case and told us where the story fell apart.

---

<p align="center">
  <sub><b>CASE CLOSED.</b> Every alibi has a crack. Thanks for playing.</sub>
  <br>
  <sub>© Guess Who's Lying Team</sub>
</p>

<p align="center">
  <img src="https://capsule-render.vercel.app/api?type=rect&color=0:3A2F1B,60:1B2536,100:0A0E16&height=60&section=footer" width="100%" alt="">
</p>
