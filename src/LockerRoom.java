public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("a capacity must be positive");
        }
        lockers = new Locker[capacity];
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalStateException("the locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("a student must not be null");
        }
        if (find(student.getName()) != null) {
            throw new IllegalStateException(student.getName() + " already has a locker");
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (locker.isFree() && locker.getSize() >= student.getBagSize()) {
                if (best == null || locker.getSize() < best.getSize()) {
                    best = locker;
                }
            }
        }
        if (best == null) {
            throw new IllegalStateException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    public Locker take(String name) {
        Locker locker = find(name);
        if (locker == null) {
            throw new IllegalStateException(name + " has no locker");
        }
        locker.take();
        return locker;
    }

    public Locker where(String name) {
        Locker locker = find(name);
        if (locker == null) {
            throw new IllegalStateException(name + " has no locker");
        }
        return locker;
    }

    public Locker getLocker(int index) {
        if (index < 0 || index >= count) {
            throw new IllegalArgumentException("invalid locker index");
        }
        return lockers[index];
    }

    public int getCount() {
        return count;
    }

    public int getOccupiedCount() {
        int n = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                n++;
            }
        }
        return n;
    }

    public int getFreeVolume() {
        int volume = 0;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree()) {
                volume += lockers[i].getSize();
            }
        }
        return volume;
    }

    public int getOccupiedVolume() {
        int volume = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                volume += lockers[i].getSize();
            }
        }
        return volume;
    }

    public int getBagVolume() {
        int volume = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                volume += lockers[i].getOwner().getBagSize();
            }
        }
        return volume;
    }

    private Locker find(String name) {
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (!locker.isFree() && locker.getOwner().getName().equals(name)) {
                return locker;
            }
        }
        return null;
    }
}