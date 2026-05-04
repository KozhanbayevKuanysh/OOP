package lab2.problem1.partB.model;

public class Book extends LibraryItem {
	private int numberOfPages;
	public Book(String title, String author, int publicationYear, int pages) {
		super(title, author, publicationYear);
		this.numberOfPages = pages;
	}
	
	public int getPages() {
		return numberOfPages;
	}
	
	public void setPages(int numberOfPages) {
		this.numberOfPages = numberOfPages;
	}
	@Override
	public String toString() {
	    return super.toString() + ", Pages: " + numberOfPages;
	}
}