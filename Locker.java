public class Locker {
    private int number, size;
    private Student owner;

    public Locker(int number, int size){
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a locker must have 1-100 l");
        }
        if (number < 1) {
            throw new IllegalArgumentException("a locker must be bigger than 0");
        }
        this.number = number;
        this.size = size;
    }

    public boolean isFree(){
        return owner == null;
    }

    public void put(Student student){
        if (student == null) {
            throw new IllegalArgumentException("student cannot be null");
        }
        if (!isFree()) {
            throw new IllegalArgumentException("locker " + number + " is already occupied");
        }
        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("bag does not fit in locker " + number);
        }
        this.owner = student;
    }

    public void take(){
        if (isFree()) {
            throw new IllegalArgumentException("locker " + number + " is already free");
        }
        this.owner = null;
    }

    public int getEmptySpace(){
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    public int getNumber(){
        return number;
    }
    public int getSize(){
        return size;
    }
    public Student getOwner(){
        return owner;
    }
}
