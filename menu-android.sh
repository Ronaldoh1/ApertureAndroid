#!/usr/bin/env zsh

set -euo pipefail

# Clean ANSI colors - freshly defined
RESET='\033[0m'
BOLD='\033[1m'
CYAN='\033[36m'
GREEN='\033[32m'
YELLOW='\033[33m'
RED='\033[31m'
MAGENTA='\033[35m'
BLUE='\033[34m'

find_root() {
  local dir="$PWD"
  while [[ "$dir" != "/" ]]; do
    if [[ -f "$dir/gradlew" ]]; then
      echo "$dir"
      return 0
    fi
    dir="$(dirname "$dir")"
  done
  echo -e "${RED}Error: No gradlew found${RESET}" >&2
  exit 1
}

ROOT=$(find_root)
cd "$ROOT" || exit 1

success() { echo -e "${GREEN}✓ $1${RESET}"; }
error()   { echo -e "${RED}✗ $1${RESET}"; }

run() {
  local cmd="$1"
  local title="$2"
  echo -e "\n${MAGENTA}══════════════════════════════════════════════════════════════${RESET}"
  echo -e "${YELLOW}→ $title${RESET}"
  echo -e "${MAGENTA}══════════════════════════════════════════════════════════════${RESET}\n"
  eval "$cmd" || error "Command failed"
  echo -e "\n${GREEN}Press Enter to return...${RESET}"
  read -r
}

quick_commit() {
  echo -e "${YELLOW}Quick Commit${RESET}"
  echo -e "──────────────────────────────────────────────────────────────"

  # Title
  read -r "title?${BLUE}Commit title (required): ${RESET}"
  if [[ -z "$title" ]]; then
    error "Title is required. Aborting."
    echo -e "\n${GREEN}Press Enter...${RESET}"
    read -r
    return
  fi

  # Optional body
  echo -e "${DIM}Enter description (optional). Press Enter on empty line to finish.${RESET}"
  body=""
  while IFS= read -r line; do
    [[ -z "$line" ]] && break
    body+="$line\n"
  done

  git add . || { error "git add failed"; return; }

  if [[ -n "$body" ]]; then
    git commit -m "$title" -m "$body" || { error "Commit failed"; return; }
  else
    git commit -m "$title" || { error "Commit failed"; return; }
  fi

  success "Committed successfully: $title"
  echo -e "\n${GREEN}Press Enter to return to menu...${RESET}"
  read -r
}

show_menu() {
  clear
  echo -e "${CYAN}${BOLD}══════════════════════════════════════════════════════════════${RESET}"
  echo -e "          ${CYAN}${BOLD}ApertureDroid Menu${RESET}"
  echo -e "${CYAN}${BOLD}══════════════════════════════════════════════════════════════${RESET}"
  echo -e "Root: ${YELLOW}$ROOT${RESET}\n"

  printf "  ${GREEN}1)${RESET} Run on Emulator\n"
  printf "  ${GREEN}2)${RESET} Run on Device\n"
  printf "  ${GREEN}3)${RESET} Build Debug APK\n"
  printf "  ${GREEN}4)${RESET} Build Debug APK LOUD (debug)\n"
  printf "  ${GREEN}5)${RESET} Clean project\n"
  printf "  ${GREEN}6)${RESET} Quick Git Commit\n"
  printf "  ${GREEN}7)${RESET} Open in Android Studio\n"
  printf "  ${RED}0)${RESET} Exit (terminal stays open)\n\n"

  printf "${BLUE}Choice [0-7]: ${RESET}"
}

while true; do
  show_menu
  read -r c

  case $c in
    0)
      echo -e "\n${CYAN}Thanks!${RESET} Terminal stays open — type ${YELLOW}exit${RESET} when ready."
      exec $SHELL -l
      ;;
    1) run "./gradlew assembleDebug installDebug && adb shell am start -n com.ronaldoh1.aperture/.MainActivity" "Run on Emulator" ;;
    2) run "./gradlew assembleDebug installDebug" "Run on Device" ;;
    3) run "./gradlew assembleDebug" "Build Debug APK" ;;
    4) run "./gradlew assembleDebug --stacktrace --info --debug --warning-mode all --console=plain" "Build Debug APK LOUD" ;;
    5) run "./gradlew clean && rm -rf .gradle/caches build app/build 2>/dev/null || true" "Clean project" ;;
    6) quick_commit ;;
    7) run "open -a 'Android Studio' ." "Open in Android Studio" ;;
    *) echo -e "${YELLOW}Invalid${RESET}"; sleep 1 ;;
  esac
done
