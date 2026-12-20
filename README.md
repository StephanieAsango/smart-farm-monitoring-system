# Smart Farm Monitoring and Management System (SFMMS)

A modular Java console application built with Object-Oriented Programming (OOP) principles to simulate soil and weather monitoring, irrigation control, crop and weed checks, pest/animal alerts, and farm record tracking.

How to Compile and Run
From the repository root:
  macOS / Linux / Git Bash
    mkdir -p out
    javac -d out $(find src/main/java -name "*.java")
    java -cp out com.smartfarm.app.Main

  Windows (PowerShell)
    New-Item -ItemType Directory -Force -Path out | Out-Null
    $files = Get-ChildItem -Path src\main\java -Filter *.java -Recurse | ForEach-Object FullName
    javac -d out $files
    java -cp out com.smartfarm.app.Main


## Project Structure

```text
src/main/java/com/smartfarm/
├── app/
│   ├── Main.java
│   ├── SmartFarmSystem.java
│   └── AlertSystem.java
├── control/
│   ├── IrrigationControl.java
│   ├── CropMonitoring.java
│   └── PestMonitoring.java
├── model/
│   ├── Sensor.java
│   ├── SoilMonitoring.java
│   └── WeatherMonitoring.java
└── storage/
    └── FarmDatabase.java
