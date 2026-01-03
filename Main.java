import java.util.*;

public class Main {

    public static class process {
        int id;
        char type;
        int priority;  
        int burst;
        int left;  
        int ran;
        int arrival;
        int signals;
        boolean came = false;

        process(int id, char type, int arr) {
            this.id = id;
            this.type = type;
            this.arrival = arr;

            if (type == 'A') { burst = 10; priority = 2; }
            else if (type == 'B') { burst = 7; priority = 3; } 
            else if (type == 'C') { burst = 5; priority = 1; }

            left = burst;
        }
    }

    public static class Run {
        int pid, start, end;

        Run(int pid, int s, int e) {
            this.pid = pid;
            this.start = s;
            this.end = e;
        }
    }

    static int pickProcess(ArrayList<Integer> ready, ArrayList<process> all, boolean remove) {
        if (ready.isEmpty()) {
            if (remove) {
                return -1;
            } else {
                return 10;
            }
        }

        ArrayList<Integer> temp = new ArrayList<>();
        while (!ready.isEmpty())
            temp.add(ready.remove(0));

        int highestpriority = 10;

        // finding the process with highest priority
        for (int i = 0; i < temp.size(); i++) {
            int procIndex = temp.get(i);
            int pr = all.get(procIndex).priority;

            if (pr < highestpriority) {
                highestpriority = pr;
                }
        }

        //  picking the proc which came first when all have same priority
        int priorityIndex = -1;
        for (int i = 0; i < temp.size(); i++) {
            int procIndex = temp.get(i);
            if (all.get(procIndex).priority == highestpriority) {
                priorityIndex = procIndex;
                break;
            }
        }

         if (!remove) {
            for (int i = 0; i < temp.size(); i++) {
                ready.add(temp.get(i));  
            }
            return highestpriority;
        }

        for (int i = 0; i < temp.size(); i++) {
                int procIndex = temp.get(i);
                if (procIndex != priorityIndex) {
                    ready.add(procIndex);    
                }
        }

        return priorityIndex;
    }

    public static void main(String[] args) {

        int Timequantum = 4;
        int t = 0;

        ArrayList<process> all = new ArrayList<>();
        all.add(new process(1, 'A', 0));
        all.add(new process(2, 'B', 0));
        int nextId = 3;

        ArrayList<Integer> ready = new ArrayList<>();
        ArrayList<Run> runs = new ArrayList<>();

        int currentProc = -1;
        int used = 0;
        int finished = 0;

        while (true) {
            for (int i = 0; i < all.size(); i++) {
                process p = all.get(i);
                if (!p.came && p.arrival <= t) {
                    p.came = true;
                    ready.add(i);
                }
            }

            if (finished == all.size())
                break;

            if (currentProc == -1 || used == Timequantum || all.get(currentProc).left == 0) {

                if (currentProc != -1 && used == Timequantum && all.get(currentProc).left > 0)
                    ready.add(0, currentProc);

                currentProc = pickProcess(ready, all, true);
                used = 0;
            }

            if (currentProc == -1)
                break;

            process run = all.get(currentProc);

            int sliceStart = t;
            int ticks = 0;

            while (ticks < Timequantum && run.left > 0) {
                if (t > 0 && t % 3 == 0)
                    run.signals++;

                run.ran++;
                run.left--;
                t++;
                ticks++;
                used++;

                if (run.left == 0) {
                    finished++;
                    break;
                }

                // fork new process, PA will fork PB and PB will fork PC at every 3 seconds
                if ((run.type == 'A' || run.type == 'B') && run.ran % 3 == 0) {

                    char childType;
                    if (run.type == 'A') {
                        childType = 'B';
                    }

                    else {
                        childType = 'C';
                    }

                    process child = new process(nextId, childType, t + 1);
                    all.add(child);
                    nextId++;
                }

                for (int i = 0; i < all.size(); i++) {
                    process p = all.get(i);
                    if (!p.came && p.arrival <= t) {
                        p.came = true;
                        ready.add(i);
                    }
                }

                int highestpriority = pickProcess(ready, all, false);
                if (highestpriority < run.priority) {
                    ready.add(0, currentProc);
                    currentProc = -1;
                    used = 0;
                    break;
                }
            }

            runs.add(new Run(run.id, sliceStart, t));
        }

        ArrayList<Run> boxes = new ArrayList<>();
        for (int i = 0; i < runs.size(); i++) {
            Run r = runs.get(i);
            int pos = r.start;
            while (pos < r.end) {
                int end = pos + Timequantum;
                if (end > r.end)
                    end = r.end;
                boxes.add(new Run(r.pid, pos, end));
                pos = end;
            }
        }

        System.out.println("\nGantt Chart:\n");

        System.out.print("|");
        for (int i = 0; i < boxes.size(); i++)
            System.out.print("---|");
        System.out.println();

        System.out.print("|");
        for (int i = 0; i < boxes.size(); i++)
            System.out.printf("P%-2d|", boxes.get(i).pid);
        System.out.println();

        System.out.print("|");
        for (int i = 0; i < boxes.size(); i++)
            System.out.print("---|");
        System.out.println();

        for (int i = 0; i < boxes.size(); i++)
            System.out.printf("%-4d", boxes.get(i).start);
        System.out.println(boxes.get(boxes.size() - 1).end);

        System.out.println("\nSignals Received:");
        for (int i = 0; i < all.size(); i++)
            System.out.println("Signal Count for P" + all.get(i).id + " (" + all.get(i).type + "): " + all.get(i).signals);
    }
}