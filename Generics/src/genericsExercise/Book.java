package genericsExercise;

public class Book <T extends Number> extends CatalogItem<T> {
	
	public Book(T id, String name) {
		super(id, name);
	}
	
}
