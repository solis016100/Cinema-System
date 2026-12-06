# Cinema System

Cinema System is a Java Swing desktop app for booking cinema tickets and managing cinema operations. It uses local text files for storage and opens on a role-based login screen.

## Features

- Customers can browse movies and showtimes, select seats, pay for bookings, and view booking history.
- Ticketing clerks can make, modify, and cancel bookings.
- Managers can add, edit, and delete movies and showtimes and generate PDF revenue reports with charts.
- Gmail SMTP supports one-time codes for signup and password reset, booking receipts, and emailed reports.

## Run locally

1. Install JDK 25. Open the repository folder in Apache NetBeans, or install Apache Ant to build from the command line.
2. Download the following JARs and put them next to `build.xml`. Keep the filenames as listed so NetBeans can find them.

   | Dependency | JAR |
   | --- | --- |
   | iText | `itextpdf-5.5.13.jar` |
   | Jakarta Activation | `jakarta.activation-2.0.1.jar` |
   | Jakarta Mail | `jakarta.mail-2.0.1.jar` |
   | JCalendar | `jcalendar-1.4.jar` |
   | JFreeChart | `jfreechart-1.5.6.jar` |

3. From the project root, initialize the local data files. This PowerShell command preserves existing files.

   ```powershell
   foreach ($file in 'user.txt', 'booking.txt', 'information.txt', 'seating.txt') {
       if (-not (Test-Path -LiteralPath $file)) {
           New-Item -ItemType File -Path $file | Out-Null
       }
   }
   ```

4. Add a disposable local account to `user.txt` to try the app without email setup. Each line contains `id,username,password,email,role`. This app stores passwords as plain text, so use a throwaway password.

   ```text
   U001,demo_manager,LocalDemo123!,manager@example.com,manager
   U002,demo_clerk,LocalDemo123!,clerk@example.com,clerk
   U003,demo_customer,LocalDemo123!,customer@example.com,customer
   ```

5. Select **Run Project** in NetBeans or run `ant run` from the project root. The entry point is `finallll.FINALLLL`. Some included showtimes are historical. Sign in as the demo manager and create a future showtime to try the customer booking flow.

## Build or run the app package

With JDK 25 on your PATH or set as `JAVA_HOME` and the five dependencies in the project root, run `./package.ps1` in PowerShell. The script writes `dist/cinema-system-app.zip`. To use dependencies from another folder, pass `-LibrariesPath`.

Extract the ZIP, open a terminal in the extracted `cinema-system` folder, and run `java -jar cinema-system.jar` with Java 25. Keep the `lib` folder alongside the JAR. Add a local demo account as described above, or configure email and register through the app.

### Enable email

Set these environment variables before starting Ant or NetBeans if you want to test Gmail-backed features.

| Variable | Value |
| --- | --- |
| `CINEMA_SMTP_EMAIL` | Gmail address used as the sender |
| `CINEMA_SMTP_APP_PASSWORD` | App password for the sender account |

Start the app from the same environment so it can read both variables. If you configured them after opening NetBeans, restart NetBeans. Without these settings, email operations report a configuration error and local demo accounts can still sign in.

## Project structure

- `src/finallll/` contains Java sources and NetBeans Swing form definitions.
- `nbproject/` and `build.xml` define the NetBeans and Ant build.
- `movie.txt` and `showtime.txt` contain the initial movie catalog and schedule.
- `user.txt`, `booking.txt`, `information.txt`, and `seating.txt` are local runtime data and are ignored by Git.
