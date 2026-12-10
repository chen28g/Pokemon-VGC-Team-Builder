# Pokemon VGC Team Builder

**Class:** Fundamentals of Object Oriented Design (B block)
**Programmer:** Gavin Chen  
**Teacher:** Mr. Nijhout-Rowe

## Program Overview
This program, the pokemon VGC Team Builder, reads a CSV with a roster of pokemon and their base stats and most used moves. It scores each move to suggest four for each pokemon, then evaluates possible groups of six and recommends the highest scoring team that meets the program’s role requirements. If no team meets those requirements, it returns the highest scoring team overall. It is intended as a starting point for players who want help building a _usable_ competitive team.

## Features
- Loads the given CSV file
- Can display each pokemon's stats and moves loaded from the CSV file
- Scores moves using scorer objects
- Uses recursion to search and compare teams of 6 pokemon
- Scores team balance and displays roles such as offense, support, defense, and speed control
- Displays a team with 6 pokemon, each with up to 4 moves and the role(s) that they fill
- Displays a message if the selected CSV cannot be opened or read

### Left out or modified from the proposal
- The terminal runs once per launch instead of repeating until the user exits
- The program uses fixed CSVs, meaning that they don't automatically update usage data
- The current version does not take into account additional things such as types, abilities, held items, EVs, or natures
- The proposal said the program would display a team score or explanation, however, this version displays roles and suggested moves, but it does not provide a team score or detailed explanation

## Known Limitations
- The program uses base stats and arbitrary scoring rules, the program will not guarantee a winning team
- The current version does not account for types, abilities, held items, EVs, or natures
- Each CSV is essentially a "snapshot" of the top 30 pokemon for its regulation, not every pokemon that is legal
- The regulation M-D data in this is very early in the format so the rankings and moves will change fairly drastically fairly quickly, which may make the team it recommends ineffective
- The CSV reader only works for a specific formatted CSV: a header followed by rows with eight columns in this order: name, HP, Atk, Def, SpA, SpD, Spe, and moves. Stats must be integers and moves must be separated by semicolons. The reader does not fully check other formatted CSVs, leading to potential errors involving missing columns and rows
- An invalid regulation choice leads to an error, but the program continues. Enter exactly 1, 2, 3, or 4
- The move scorer does not recognize *all* moves, just the most common ones so certain moves may receive 0 points, altering the recommended team 

## Step-by-Step User Guide
1. Open the project in an IDE
2. Check that the Java files are inside `src` and the CSV files are in the project folder beside `src`
3. Then run the program
4. In the terminal, enter `1`, `2`, `3`, or `4` to select regulation M-A, M-B, M-C, or M-D
5. Choose an action from the next menu in the terminal:
   - `1` build and display a recommended team
   - `2` will display the pokemon in the selected CSV
   - `3` exits the program
6. The menu will run only run once per program launch, if the user wants to use the program again, run the program again to choose another regulation or action

## How the program works
The `PokemonCsvReader` class reads each CSV row and creates a pokemon object in the `Pokemon` class. `Pokemon` stores the name, stats, and moves. The superclass `MoveScorer` holds the helper methods and arraylists to then help the subclasses `OffensiveMoveScorer` and `UtilityMoveScorer` to do the scoring for each move on utility and offensive potential, these extend MoveScorer. The class `TeamBuilder` then recommends moves and uses recursion to check for possible groups of six and eventually returns the best team with 6 pokemon and their highest scoring 4 moves. The `Main` class connects these classes and prints the results. The program is also capable of just displaying all pokemon, along with their top 10 most used moves and their 6 base stats.

## Sources and Acknowledgments
- Baeldung: https://www.baeldung.com/java-csv-file-array. Helped with reading a CSV file into an array, used as a reference for reading CSV rows with BufferedReader and FileReader, then splitting rows into columns
- Raspberry Pi Foundation / Ada Computer Science: https://github.com/raspberrypilearning/ada-code-samples/blob/main/file-handling/handling-csv-files/java/csv_file_read.java. Used as reference code for using FileReader, BufferedReader, readLine, split, and handling IOException, similar to Baeldung
- My father helped me think through the recursive search logic for the searchTeams and helped me implement an efficient way of doing so
