package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	// TODO: add the fields:
	private Collectible[] items;
	private int counter;

	public NaiveInventory() {
		this.items = new Collectible[INITIAL_CAPACITY];
		this.counter = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (this.counter == this.items.length){
			Collectible[] items2 = new Collectible[this.items.length*2];
			for (int i = 0; i < this.items.length; i++){
				items2[i] = this.items[i];
			}
			this.items = items2;
		}
		this.items[this.counter] = collectible;
		this.counter++;
	}

	@Override
	public float getTotalWeight() {
		float sum = 0.f;
		for (int j = 0; j < this.counter; j++){
			sum += this.items[j].getWeight();
		}
		return sum;
	}

	@Override
	public int getCurrentCount() {
		return this.counter;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return this.items;
	}
}
