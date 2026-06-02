package animalCounter;

public abstract class Animal {

    // Data: number of Alligators or Sheep
    protected int count;

    // sets count to zero
    public void resetCount() {
        count = 0;
    }

    // returns the count of animals
    public int getCount() {
        return count;
    }
}


