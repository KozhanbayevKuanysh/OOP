package lab2.problem1.partB.model;

public abstract class LibraryItem {
	private String title;
	private String author;
	private int publicationYear;
	
	// Constructor
	public LibraryItem (String title, String author, int publicationYear) {
		this.title = title;
		this.author = author;
		this.publicationYear = publicationYear;
	}
	
	// Getters
	public String getTitle() {
		return title;
	}
	public String getAuthor() {
		return author;
	}
	public int getYear() {
		return publicationYear;
	}
	
	// Setters
	public void setTitle(String title) {
		this.title = title;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public void setYear(int publicationYear) {
		this.publicationYear = publicationYear;
	}
	
	@Override
	public String toString() {
		return "Title: " + title + ", Author: " + author + ", Publication year: " + publicationYear;
	}
	
}