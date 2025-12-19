#!/bin/bash

LOG_FILE="/opt/devops-project/scripts/setup.log"

echo "=== DevOps environment setup started ===" | tee -a "$LOG_FILE"

echo "[1/4] Updating system..." | tee -a "$LOG_FILE"
sudo apt update && sudo apt upgrade -y | tee -a "$LOG_FILE"

echo "[2/4] Installing Java 17, Gradle, Git..." | tee -a "$LOG_FILE"
sudo apt install -y openjdk-17-jdk gradle git | tee -a "$LOG_FILE"

echo "[3/4] Verifying installed versions..." | tee -a "$LOG_FILE"

echo "--- Java version ---" | tee -a "$LOG_FILE"
java -version 2>&1 | tee -a "$LOG_FILE"

echo "--- Gradle version ---" | tee -a "$LOG_FILE"
gradle -v | tee -a "$LOG_FILE"

echo "--- Git version ---" | tee -a "$LOG_FILE"
git --version | tee -a "$LOG_FILE"

echo "=== DevOps environment setup finished ===" | tee -a "$LOG_FILE"

