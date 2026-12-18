import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LockerRoom room = readRoom(sc);
        if (room == null) {
            sc.close();
            return;
        }
        printLockers(room, false);
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] words = line.split("\\s+");
            try {
                if (words[0].equals("put")) {
                    if (words.length != 3) {
                        System.out.println("Error: use put <name> <size>");
                        continue;
                    }
                    int size;
                    try {
                        size = Integer.parseInt(words[2]);
                    } catch (NumberFormatException e) {
                        System.out.println("Error: a bag must have 1-100 l");
                        continue;
                    }
                    Student student = new Student(words[1], size);
                    Locker locker = room.put(student);
                    System.out.println(student.getName() + " -> locker " + locker.getNumber()
                            + " (" + locker.getSize() + " l)");
                } else if (words[0].equals("take")) {
                    if (words.length != 2) {
                        System.out.println("Error: use take <name>");
                        continue;
                    }
                    Locker locker = room.take(words[1]);
                    System.out.println(words[1] + " took the bag from locker " + locker.getNumber());
                } else if (words[0].equals("where")) {
                    if (words.length != 2) {
                        System.out.println("Error: use where <name>");
                        continue;
                    }
                    Locker locker = room.where(words[1]);
                    System.out.println(words[1] + ": locker " + locker.getNumber());
                } else if (words[0].equals("status")) {
                    printLockers(room, false);
                } else if (words[0].equals("report")) {
                    printReport(room);
                } else if (words[0].equals("exit")) {
                    break;
                } else {
                    System.out.println("Error: unknown command");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }

    private static LockerRoom readRoom(Scanner sc) {
        if (!sc.hasNextInt()) {
            System.out.println("Error: a capacity must be an integer");
            return null;
        }
        int capacity = sc.nextInt();
        LockerRoom room;
        try {
            room = new LockerRoom(capacity);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
        for (int i = 0; i < capacity; i++) {
            if (!sc.hasNext()) {
                break;
            }
            String token = sc.next();
            try {
                room.addLocker(Integer.parseInt(token));
            } catch (NumberFormatException e) {
                System.out.println("Error: a locker size must be 1-100");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        if (sc.hasNextLine()) {
            sc.nextLine();
        }
        return room;
    }

    private static void printLockers(LockerRoom room, boolean report) {
        for (int i = 0; i < room.getCount(); i++) {
            Locker locker = room.getLocker(i);
            String line = "Locker " + locker.getNumber() + " (" + locker.getSize() + " l): ";
            if (locker.isFree()) {
                line += "free";
            } else {
                line += locker.getOwner().getName() + ", bag " + locker.getOwner().getBagSize() + " l";
                if (report) {
                    line += ", empty " + locker.getEmptySpace() + " l";
                }
            }
            System.out.println(line);
        }
    }

    private static void printReport(LockerRoom room) {
        printLockers(room, true);
        int occ = room.getOccupiedCount();
        int occVol = room.getOccupiedVolume();
        int bagVol = room.getBagVolume();
        System.out.println("Occupied lockers: " + occ + " of " + room.getCount());
        System.out.println("Free volume: " + room.getFreeVolume() + " l");
        System.out.println("Occupied volume: " + occVol + " l (bags " + bagVol
                + " l, empty " + (occVol - bagVol) + " l)");
    }
}