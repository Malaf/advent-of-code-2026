# Advent of Code 2026

My solutions to [Advent of Code 2026](https://adventofcode.com/2026), written in Java.

## About

Advent of Code is an annual Advent calendar of small programming puzzles, one per day in December. Each puzzle has two parts and can be solved in any programming language. More details: [About Advent of Code](https://adventofcode.com/2026/about).

## No AI

All solutions here were written by me without AI. Where I couldn't solve a puzzle (or a part of it), I left it unsolved (☆ in the table below) instead of adding a solution produced by AI.

## Puzzle inputs

Puzzle inputs are not included in this repository, because the [Advent of Code rules](https://adventofcode.com/2026/about) ask people not to publish them. To run a solution, put your own input into `inputs/day_N`.

## Progress

| Day | Link to description | Solution | Part 1 | Part 2 | Notes |
|-----|-------------------------------------------------------|-----------------------|--------|--------|---------------------------------------|
|1   |[Dusty Shed](https://adventofcode.com/2026/day/1)|[day1](src/Day1.java) |⭐ |⭐ |min-heap of size 3 to get the top 3 in O(n) instead of sorting O(n log n)|
|2 |[Fulminating Farmland](https://adventofcode.com/2026/day/2)|[day2](src/Day2.java) |⭐|⭐||
|3|[Foggy Forest](https://adventofcode.com/2026/day/3)|[day3](src/Day3.java)|⭐|⭐|brute force|
|4|[Perilous Pier](https://adventofcode.com/2026/day/4)|[day4](src/Day4.java)|⭐|⭐|brute force|
|5|[Rhythmic Factory](https://adventofcode.com/2026/day/5)|[day5](src/Day5.java)|⭐|⭐|BFS over reachable numbers with a visited set|
|6|[Obscured Airfield](https://adventofcode.com/2026/day/6)|[day6](src/Day6.java)|⭐|☆|multi-source BFS from the nodes on the border|
|7|[Lava Flows](https://adventofcode.com/2026/day/7)|[day7](src/Day7.java)|⭐|☆||
|8|[Word Pass](https://adventofcode.com/2026/day/8)|[day8](src/Day8.java)|⭐|⭐||
|9|[Peaceful Parlor](https://adventofcode.com/2026/day/9)|[day9](src/Day9.java)|⭐|☆|brute force|
|10|[Icy Expanse](https://adventofcode.com/2026/day/10)|[day10](src/Day10.java)|⭐|☆|BFS from each robot to the target|
|11|[Sprawling Warehouse](https://adventofcode.com/2026/day/11)|[day11](src/Day11.java)|⭐|☆|parse lines into expressions and apply them to the accumulator in order|
|12|[Unfathomable Workshop](https://adventofcode.com/2026/day/12)|[day12](src/Day12.java)|☆|||