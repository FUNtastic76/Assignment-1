import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String isFree;
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        LockerRoom room = new LockerRoom(number);
        for(int i = 0; i < number; i++){
            try {
                room.addLocker(sc.nextInt());
                if(room.getLocker(i).isFree()) {isFree = "free";}
                else{isFree = "not free";}
                System.out.println("Locker " + room.getLocker(i).getNumber() + "(" + room.getLocker(i).getSize() + " l): " + isFree);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
                i--;
                number--;
            }
        }

        sc.nextLine();
        while (true) {
            try {
                String[] words = sc.nextLine().split(" ");
                if (words[0].equals("put")) {
                    int size = Integer.parseInt(words[2]);
                    Student s = new Student(words[1], size);
                    Locker l = room.put(s);
                    System.out.println(words[1] + "-> locker " + l.getNumber() + "(" + l.getSize() + " l)");
                }

                else if (words[0].equals("take")) {
                    Locker l = room.take(words[1]);
                    System.out.println(words[1] + " took the bag from locker " + l.getNumber());
                }

                else if (words[0].equals("status")) {
                    for(int i = 0; i < number; i++){
                        if(room.getLocker(i).isFree()) {isFree = "free";}
                        else{isFree = room.getLocker(i).getOwner().getName() + ", bag " + room.getLocker(i).getOwner().getBagSize();}
                        System.out.println("Locker " + room.getLocker(i).getNumber() + "(" + room.getLocker(i).getSize() + " l): " + isFree);
                    }
                }

                else if (words[0].equals("where")){
                    System.out.println(words[1] + ": locker " + room.where(words[1]).getNumber());
                }

                else if (words[0].equals("report")) {
                    int occupied = 0;
                    int freeVol = 0;
                    int occupiedVol = 0;
                    int bagsVol = 0;

                    for (int i = 0; i < number; i++) {
                        Locker l = room.getLocker(i);
                        if (l.isFree()) {
                            freeVol += l.getSize();
                            System.out.println("Locker " + l.getNumber() + "(" + l.getSize() + " l): free");
                        } else {
                            occupied++;
                            int bag = l.getOwner().getBagSize();
                            int empty = l.getEmptySpace();
                            occupiedVol += l.getSize();
                            bagsVol += bag;
                            System.out.println("Locker " + l.getNumber() + "(" + l.getSize() + " l): " + l.getOwner().getName() + ", bag " + bag + " l, empty " + empty + " l");
                        }
                    }

                    System.out.println("Occupied: " + occupied + "/" + number);
                    System.out.println("Free volume: " + freeVol + " l");
                    System.out.println("Occupied volume: " + occupiedVol + " l (bags: " + bagsVol + " l, empty: " + (occupiedVol - bagsVol) + " l)");

                }

                else {
                    System.out.println("Error: unknown command");
                }

            }
            catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
