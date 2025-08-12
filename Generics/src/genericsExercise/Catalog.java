package genericsExercise;

import java.util.ArrayList;
import java.util.List;

public class Catalog <T extends CatalogItem<V>, V extends Number> {

	private List<T> items = new ArrayList<T>();
	
	public void addItem(T item) {
		items.add(item);
	}
	
	public T findItem(V id) {
		for (T item : items) {
			V itemId = item.getId();
			if (itemId.equals(id)) {
				return item;
			}
		}
		return null;
	}
	
}
