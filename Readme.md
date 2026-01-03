# OS Scheduling Mini-Project

## Overview
This project simulates process scheduling in an operating system using a **Priority-based Round Robin scheduling algorithm**. The goal is to illustrate how processes are scheduled, forked, and interrupted under specific constraints such as priorities, time quantum, and hardware signals.

## Problem Statement
Assume three distinguished programs: **PA, PB, and PC**.

- **Priorities**
  - PA → Priority 2  
  - PB → Priority 3  
  - PC → Priority 1  
  *(Lower number indicates higher priority)*

- **CPU Burst Requirements**
  - PA → 10 ticks  
  - PB → 7 ticks  
  - PC → 5 ticks  

- **Process Forking**
  - Processes executing **PA** fork a new process executing **PB** every 3 ticks.
  - Processes executing **PB** fork a new process executing **PC** every 3 ticks.

- **Initial Processes**
  - At time **t = 0**:
    - P1 starts executing **PA**
    - P2 starts executing **PB**

- **Hardware Signal**
  - A periodic hardware signal is sent to the currently running process every 3 ticks.
  - The first signal arrives at **t = 3**.

- **Scheduling Policy**
  - Priority Scheduling with Round Robin
  - Time Quantum = 4 ticks

This project implements and illustrates the complete scheduling behavior based on the above assumptions.

## Output
The program outputs the scheduling sequence and Hardware Signal count:

![Output Screenshot](output.png)

## Conclusion
This project demonstrates how operating systems manage multiple processes using priority scheduling combined with round-robin execution, while handling interrupts and dynamic process creation.
