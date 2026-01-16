# CodeSavanna+ — Zoo Management Console App (Java)

CodeSavanna+ is a **Java console application** that manages a zoo using **CSV files** as its data source.  
The system supports **Admin** and **Client** roles, offering statistics, rankings, sponsorship simulation, and a mini-game.

---

## Repository Name
code-savanna-plus-zoo-management

---

## Features

### Admin
- List contents of Animals, Clients, and Interactions files
- Interaction statistics by type
- Revenue totals by interaction type and overall
- Most popular animal (highest number of interactions)
- Top 3 most sponsored species (tie-breaker: higher total value)
- List sponsors of a specific animal with total monthly value
- Most profitable show
- Ranking of endangered animals by revenue
- Habitat statistics (animals, interactions, revenue)

### Client
- Animal catalog grouped by habitat
- View activities of an animal (shows and feedings)
- Simulate animal sponsorship (Simple / Gold / Diamond plans)
- Mini-game: guess the species using hints

---

## Project Structure
├── src/
│   └── codesavanna/
│       ├── FileUtils.java
│       ├── Menus.java
│       └── Zoo.java
├── files/
│   ├── animais.csv
│   ├── clientes.csv
│   └── interacoes.csv
└── README.md

> Important: the program expects the CSV files inside a **`files/`** folder (relative to the project root).

---

## Data Files (CSV)

The application reads 3 CSV files:

- `files/animais.csv`
- `files/clientes.csv`
- `files/interacoes.csv`

### CSV rules
- Separator: `;`
- The **first line is a header** and will be skipped.
- Data is loaded into `String[][]` matrices.

---

## How it Works (high level)

### `Zoo.java`
- Loads the 3 CSV files into memory using `FileUtils.fileToMatrix(...)`
- Opens the login menu (`Menus.loginMenu(...)`)

### `FileUtils.java`
- Maps logical names → file paths (`getFilePath`)
- Prints files to console (`printFile`)
- Counts lines/columns and converts CSV data into a matrix (`fileToMatrix`)

### `Menus.java`
- Contains all menus and statistics logic
- Uses helper methods to:
  - find animals by ID
  - count interactions
  - sum revenues
  - group by habitat/species
  - rank by sponsorships or revenue

---

## Running the Project

### Requirements
- Java 8+ (recommended: Java 17)
- A terminal / console

### Run
1) Make sure the CSV files exist in:
   - `files/animais.csv`
   - `files/clientes.csv`
   - `files/interacoes.csv`
  
2) run `Zoo.main()` directly from your IDE.


## Login

### Admin
- Username: `admin`
- Password: `code`

### Client
- No login required (select CLIENTE in the menu)

---

## Notes
- CSV parsing assumes valid and complete data
- Sponsorship simulation does not write back to CSV files

---

## Author
José (Gorila) Pinho  
CodeSavanna+ — 2025
