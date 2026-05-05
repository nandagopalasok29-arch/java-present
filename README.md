# Parking Lot Management System

A JavaFX-based application for managing parking lot operations, including vehicle entry, exit, fee calculation, and real-time status monitoring.

## Features
- **Dashboard**: Real-time view of total and available slots.
- **Park Vehicle**: Assign slots to vehicles and generate entry tokens.
- **Release Vehicle**: Process vehicle exits, calculate parking fees based on time, and free up slots.

## Prerequisites
1. **Java JDK**: Version 11 or higher installed.
2. **JavaFX SDK**: Downloaded and extracted (e.g., to `C:\javafx-sdk`).

## How to Run

### Via Terminal
Navigate to the project root directory and run the following command. 

> **Note**: Update the `--module-path` if your JavaFX SDK is located elsewhere.

```powershell
java --module-path "C:\javafx-sdk\lib" --add-modules javafx.controls,javafx.fxml -cp "out/production/nandu-java-present;C:\javafx-sdk\lib\*" casest.gui.Launcher
```

*Note: If you haven't compiled the project yet, compile it using IntelliJ or the following command:*
```powershell
javac --module-path "C:\javafx-sdk\lib" --add-modules javafx.controls,javafx.fxml -d out/production/nandu-java-present src/casest/*.java src/gui/*.java
```

### Via IntelliJ IDEA
1. Open **Project Structure** (`Ctrl+Alt+Shift+S`) -> **Libraries**.
2. Add the JavaFX `lib` folder.
3. Edit your **Run Configuration** for `casest.gui.Launcher`.
4. Add the following to **VM Options**:
   ```text
   --module-path "C:\javafx-sdk\lib" --add-modules javafx.controls,javafx.fxml
   ```
5. Click **Run**.

## Project Structure
- `src/casest/`: Backend logic (ParkingLot, Vehicle, Token, etc.)
- `src/gui/`: JavaFX UI components (FXML and Controllers)
