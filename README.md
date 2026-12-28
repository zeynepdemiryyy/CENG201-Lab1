# CENG 201 - Lab 1

**Name:** SAFİYE ZEYNEP DEMİRYÜLEK  
**Student ID:** 240440010  
**Date:** 5/10/2026

## Project structure

```text
Lab1/
├── Track.java
├── PlaylistDemo.java
├── GameShop.java
├── .gitignore
├── README.md
└── game/
    └── inventory/
        ├── Item.java
        └── Inventory.java
```

## Exercise 1 - Playlist Track

`Track` encapsulates four private fields: `title`, `artist`, `durationSeconds`,
and `isExplicit`. Its four constructors use constructor chaining, with each
shorter constructor delegating to the full constructor. A negative duration
prints the required warning and is stored as zero.

`getDurationFormatted()` returns `m:ss`, and `toString()` appends
`[EXPLICIT]` only when the track is explicit.

The assignment's sample output reportedly contains the typo `Unknowm Title`.
This implementation intentionally uses the correct value, `Unknown Title`.

## Exercise 2 - Game Shop Inventory

`Item` encapsulates its fields. `serialCode` has no public getter:
`getSerialCode()` has package-private access. `isAvailable(int)` is private,
and `sell(int)` is public so the shop demonstration can request sales.

`Inventory` owns a private array with capacity 10 and a private item count.
It supports adding items, displaying them, and auditing serial codes.
Because `Inventory` and `Item` are in `game.inventory`, the audit method can
call the package-private getter.

`GameShop` is outside `game.inventory`. Calling `item.getSerialCode()` there
is a compile-time access error because package-private members are accessible
only from classes in the same package (subject to Java's package access rules).
The attempted call is therefore kept as a comment, not executable code.

## Access matrix

| Member | `Item` | `Inventory` (same package) | `GameShop` (other package) |
|---|---|---|---|
| `name`, `genre`, `stockCount`, `serialCode` (`private`) | Yes | No | No |
| `getName()`, `getGenre()`, `getStockCount()` (`public`) | Yes | Yes | Yes |
| `getSerialCode()` (package-private) | Yes | Yes | No |
| `isAvailable(int)` (`private`) | Yes | No | No |
| `sell(int)` (`public`) | Yes | Yes | Yes |

`Inventory`'s `items` and `count` fields are private; only its public methods
form the interface used by `GameShop`.

## Compile and run

Run these commands from the `Lab1` directory:

```bash
javac Track.java PlaylistDemo.java GameShop.java game/inventory/Item.java game/inventory/Inventory.java
java PlaylistDemo
java GameShop
```

To compile into a separate output directory:

```bash
mkdir -p out
javac -d out Track.java PlaylistDemo.java GameShop.java game/inventory/Item.java game/inventory/Inventory.java
java -cp out PlaylistDemo
java -cp out GameShop
```

## Output notes

- `PlaylistDemo` exercises all four constructors, all getters, formatted
  duration, `toString()`, and the negative-duration warning.
- `GameShop` adds the three required games, performs two successful sales and
  one insufficient-stock sale, displays the inventory, and audits serial codes.
- The precise output is deterministic for the sample data in the source files.
- `Unknown Title` is used intentionally; `Unknowm Title` in the supplied
  reference output is treated as a typographical error.

## Git / GitHub submission

Replace the placeholders in the JavaDoc headers and this README before
submitting. From the parent directory of `Lab1`, run:

```bash
cd Lab1
git init
git checkout -b main
git add .
git commit -m "feat: implement CENG 201 Lab 1 exercises"
git remote add origin https://github.com/zeynepdemiryyy/ceng201_lab1.git
git push -u origin main
```

If your course requires a branch named `master` or a different feature branch,
use the branch name required by the instructor. If you need a separate
development branch, create it with `git checkout -b feature/lab1-solution`
before committing, then push that branch with `git push -u origin
feature/lab1-solution`.
