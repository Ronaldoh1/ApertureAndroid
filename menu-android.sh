#!/usr/bin/env zsh

set -euo pipefail

RESET='\033[0m'
BOLD='\033[1m'
CYAN='\033[36m'
GREEN='\033[32m'
YELLOW='\033[33m'
RED='\033[31m'
MAGENTA='\033[35m'
BLUE='\033[34m'

# Logs folder
mkdir -p logs
echo "logs/" >> .gitignore 2>/dev/null || true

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
  local log="logs/$(date +%Y%m%d-%H%M%S)-$title.log"

  echo -e "\n${MAGENTA}══════════════════════════════════════════════════════════════${RESET}"
  echo -e "${YELLOW}→ $title${RESET} (log → $log)"
  echo -e "${MAGENTA}══════════════════════════════════════════════════════════════${RESET}\n"

  eval "$cmd" 2>&1 | tee "$log" || error "Command failed — check log"
  echo -e "\n${GREEN}Press Enter to return...${RESET}"
  read -r
}

quick_commit() {
  echo -e "${YELLOW}Quick Commit${RESET}"
  echo -e "──────────────────────────────────────────────────────────────"

  read -r "title?${BLUE}Commit title (required): ${RESET}"
  if [[ -z "$title" ]]; then
    error "Title is required."
    echo -e "\n${GREEN}Press Enter...${RESET}"
    read -r
    return
  fi

  echo -e "${DIM}Enter description (optional). Press Enter twice to finish.${RESET}"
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

  success "Committed: $title"
  echo -e "\n${GREEN}Press Enter...${RESET}"
  read -r
}

show_menu() {
  clear
  echo -e "${CYAN}${BOLD}══════════════════════════════════════════════════════════════${RESET}"
  echo -e "          ${CYAN}${BOLD}ApertureDroid – Staff Engineer Menu${RESET}"
  echo -e "${CYAN}${BOLD}══════════════════════════════════════════════════════════════${RESET}"
  echo -e "Root: ${YELLOW}$ROOT${RESET}\n"

  printf "  ${GREEN}1)${RESET} Run on Emulator (fresh launch)\n"
  printf "  ${GREEN}2)${RESET} Run on Device\n"
  printf "  ${GREEN}3)${RESET} Build Debug APK\n"
  printf "  ${GREEN}4)${RESET} Build Debug APK LOUD (debug)\n"
  printf "  ${GREEN}5)${RESET} Run Unit Tests\n"
  printf "  ${GREEN}6)${RESET} Run Instrumented Tests\n"
  printf "  ${GREEN}7)${RESET} Run All Tests + Coverage\n"
  printf "  ${GREEN}8)${RESET} Clean project (full nuke)\n"
  printf "  ${GREEN}9)${RESET} Quick Git Commit\n"
  printf " ${GREEN}10)${RESET} Live Logcat (filter: Aperture)\n"
  printf " ${GREEN}11)${RESET} Open in Android Studio\n"
  printf "  ${RED}0)${RESET} Exit (terminal stays open)\n\n"

  printf "${BLUE}Choice [0-11]: ${RESET}"
}

while true; do
  show_menu
  read -r c

  case $c in
    0)
      echo -e "\n${CYAN}Thanks!${RESET} Terminal stays open — type ${YELLOW}exit${RESET} when ready."
      exec $SHELL -l
      ;;
    1) 
      echo -e "${YELLOW}Killing old emulator...${RESET}"
      pkill -f "emulator -avd" 2>/dev/null || true
      sleep 2
      echo -e "${YELLOW}Launching emulator visibly...${RESET}"
      emulator -avd test_avd & 
      sleep 8
      run "./gradlew assembleDebug installDebug && adb shell am force-stop com.ronaldoh1.aperture && adb shell am start -n com.ronaldoh1.aperture/.MainActivity" "Run on Emulator (fresh launch)"
      ;;
    2) run "./gradlew assembleDebug installDebug" "Run on Device" ;;
    3) run "./gradlew assembleDebug" "Build Debug APK" ;;
    4) run "./gradlew assembleDebug --stacktrace --info --debug --warning-mode all --console=plain" "Build Debug APK LOUD" ;;
    5) run "./gradlew testDebugUnitTest" "Run Unit Tests" ;;
    6) run "./gradlew connectedDebugAndroidTest" "Run Instrumented Tests" ;;
    7) run "./gradlew testDebugUnitTest connectedDebugAndroidTest" "Run All Tests" ;;
    8) run "./gradlew clean && rm -rf .gradle/caches build app/build 2>/dev/null || true" "Clean project (full nuke)" ;;
    9) quick_commit ;;
    10) 
      echo -e "${YELLOW}Live Logcat (filter: Aperture) — Ctrl+C to stop${RESET}"
      echo -e "──────────────────────────────────────────────────────────────"
      adb logcat | grep -i --color=always Aperture || true
      echo -e "\n${GREEN}Logcat stopped. Press Enter...${RESET}"
      read -r
      ;;
    11) run "open -a 'Android Studio' ." "Open in Android Studio" ;;
    *) echo -e "${YELLOW}Invalid${RESET}"; sleep 1 ;;
  esac
done
