<div align="center">

<!-- Animated Neon Header Banner -->
<img src="https://capsule-render.vercel.app/api?type=waving&color=0:090d16,50:6a00f4,100:00f5d4&height=200&section=header&text=AURORA%20SUITES&fontSize=55&fontColor=00f5d4&fontAlignY=38&desc=Hotel%20Room%20Booking%20%26%20Live%20Countdown%20System&descAlignY=58&descColor=ff007f" width="100%" />

<!-- Neon Typing Tagline -->
<a href="https://github.com/Koerwen-Zullo/Aurora-Suite">
  <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=20&pause=1000&color=00F5D4&center=true&vCenter=true&width=650&lines=Java+Swing+Desktop+Application;Model-View-Controller+(MVC)+Architecture;Real-Time+Countdown+Timers+%26+Auto-Expiration;Built+with+Java+26+%26+Apache+Maven" alt="Typing SVG" />
</a>

<br/>

<!-- Neon Shields.io Badges -->
![Java](https://img.shields.io/badge/JAVA-26-090d16?style=for-the-badge&logo=openjdk&logoColor=00f5d4&labelColor=141b2d&color=00f5d4)
![GUI](https://img.shields.io/badge/GUI-JAVA%20SWING-090d16?style=for-the-badge&logo=java&logoColor=ff007f&labelColor=141b2d&color=ff007f)
![Build](https://img.shields.io/badge/BUILD-MAVEN-090d16?style=for-the-badge&logo=apachemaven&logoColor=9b5de5&labelColor=141b2d&color=9b5de5)
![Pattern](https://img.shields.io/badge/ARCHITECTURE-MVC-090d16?style=for-the-badge&logoColor=00bbf9&labelColor=141b2d&color=00bbf9)

</div>

---

## `⚡` Overview

**Aurora Suites** is a Java desktop hotel room booking and management system engineered with **Java Swing** and **Apache Maven** using the **Model-View-Controller (MVC)** design pattern. It enables front-desk operators to authenticate, monitor live room availability, issue or extend timed stays, cancel reservations, and audit timestamped session logs.

> [!TIP]
> **Default Admin Credentials:** Log in with username **`admin`** and password **`admin123`**.

---

## `✦` Core Features

| Module | Capability |
| :--- | :--- |
| **`🔐` Staff Authentication** | Modal login gate (`400x210`) validating operator credentials before unlocking the main dashboard. |
| **`🏨` Live Room Inventory** | Real-time `JTable` tracking 20 pre-seeded rooms (`100`–`119`) with live `HH:MM:SS` countdowns. |
| **`⏱️` Booking & Extensions** | Assigns rooms for custom durations (in seconds) or appends extra time onto an active guest's stay. |
| **`🚨` Auto-Expiration Engine** | Global 1-second Swing `Timer` (`RoomTimer`) decrements stays, frees expired rooms, and triggers popup alerts. |
| **`❌` Reservation Cancellation** | Verifies room number and guest name before resetting room state back to `Available`. |
| **`📜` Session Audit Logs** | Chronological activity feed capturing every booking, time extension, cancellation, and expiration. |

---

## `🧬` MVC System Architecture

```mermaid
flowchart LR
    Main([Main.java]) --> LoginCtrl[LoginController]
    LoginCtrl -->|Authenticated| Menu[MainMenuView<br/>CardLayout Shell]

    subgraph Views [Swing View Layer]
        V1[ViewAllRoomsView]
        V2[BookARoomView]
        V3[CancelARoomView]
        V4[ViewAllLogsView]
    end

    subgraph Controllers [Controller Layer]
        C1[BookARoomController]
        C2[CancelARoomController]
        C3[MainMenuController]
    end

    subgraph Model [Model & Live Timer Layer]
        DB[(RoomDatabase<br/>Rooms 100–119)]
        Timer((RoomTimer<br/>1s Swing Tick))
        Logs[(LogsList)]
    end

    Menu --> Views
    Views <--> Controllers
    Controllers <--> Model
    Timer -->|Auto-Expire & Repaint| DB
    Timer -->|Refresh JTable| Views
