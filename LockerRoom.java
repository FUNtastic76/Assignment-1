public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        this.lockers = new Locker[capacity];
        this.count = 0;
    }

    public Locker addLocker(int size) {
        if (count >= lockers.length) {
            throw new IllegalArgumentException("locker room is full");
        }
        Locker locker = new Locker(count + 1, size);
        lockers[count++] = locker;
        return locker;
    }

    public Locker getLocker(int i) {
        return lockers[i];
    }

    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("student cannot be null");
        }
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(student.getName())) {
                throw new IllegalArgumentException(student.getName() + " already has a locker");
            }
        }

        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree() && current.getSize() >= student.getBagSize()) {
                if (best == null || current.getSize() < best.getSize()) {
                    best = current;
                }
            }
        }
        if (best == null) {
            throw new IllegalArgumentException("no free locker for " + student.getName());
        }

        best.put(student);
        return best;
    }

    public Locker where(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("student name cannot be empty");
        }
        String target = name.trim();
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(target)) {
                return lockers[i];
            }
        }
        throw new IllegalArgumentException(target + " has no locker");
    }

    public Locker take(String name) {
        Locker locker = where(name);
        locker.take();
        return locker;
    }
}