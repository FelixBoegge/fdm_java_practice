package genericsExercise;

public class Runner {

	public static void main(String[] args) {
		Book<Integer> book1 = new Book<Integer>(11, "book1");
		Book<Integer> book2 = new Book<Integer>(12, "book2");
		Borrower<Integer> borrower1 = new Borrower<Integer>(21, "borrower1");
		Borrower<Integer> borrower2 = new Borrower<Integer>(22, "borrower2");
		
		Catalog<Book<Integer>, Integer> bookCatalog = new Catalog<Book<Integer>, Integer>();
		Catalog<Borrower<Integer>, Integer> borrowerCatalog = new Catalog<Borrower<Integer>, Integer>();
		
		bookCatalog.addItem(book1);
		bookCatalog.addItem(book2);
		borrowerCatalog.addItem(borrower1);
		borrowerCatalog.addItem(borrower2);
		
		Book<Integer> book = bookCatalog.findItem(12);
		System.out.println(book.getId());
		
		Borrower<Integer> borrower = borrowerCatalog.findItem(22);
		System.out.println(borrower.getId());
		
	}

}
