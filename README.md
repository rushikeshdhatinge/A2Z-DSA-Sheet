# Striver's A2Z DSA Sheet (455 Questions) — Java + Neovim

A clean, minimal Java DSA practice environment for Neovim.

## Folder Structure

```text
A2Z Sheet/
├── README.md                  # This guide
├── tracker.md                 # Single source of truth for all 455 problems
├── templates/
│   └── SolutionTemplate.java  # Minimal Scanner template
├── notes/                     # Topic-wise & revision notes
├── .build/                    # Compiled .class files (kept out of src/)
└── src/                       # Solutions grouped by Striver's 18 Steps
    ├── step01_basics/
    ├── ...
    └── step18_strings_advanced/
```

## Neovim Shortcuts

All shortcuts are scoped under `<leader>j` (`Space j`):

| Shortcut     | Action                                                                  |
| ------------ | ----------------------------------------------------------------------- |
| `<leader>jr` | Save, compile, and run current Java file in a left interactive terminal |
| `<leader>jc` | Compile current Java file only (opens Quickfix on errors)               |
| `<leader>jn` | Create/open an A2Z problem by number (1–455)                            |
| `<leader>jo` | Pick and open an existing A2Z problem (`:A2ZOpen <num>`)                |
| `<leader>jt` | Toggle project terminal in `A2Z Sheet/`                                 |
| `<leader>jp` | Open `tracker.md`                                                       |

## Daily Workflow

1. Press `SUPER + SHIFT + D` to open Neovim in `A2Z Sheet/`.
2. Press `Space j n`, enter a problem number (`1–455`), and press `Enter`.
3. Write your solution inside `main()`.
4. Press `Space j r` to compile and run in the left interactive terminal:
   - **Compile errors** open in Quickfix (`:copen`).
   - **Program I/O** runs interactively in the left split (`Ctrl + h` / `Ctrl + l` to switch splits, `:q` to close).
5. Mark `[x]` in `tracker.md` (`Space j p`).
