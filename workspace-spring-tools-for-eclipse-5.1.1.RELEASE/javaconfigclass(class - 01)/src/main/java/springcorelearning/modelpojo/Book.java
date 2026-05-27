package springcorelearning.modelpojo;

public class Book {
	int ispn;
	String book_name;
	String publisher;
	
	public Book() {
		
	}

	public Book(int ispn, String book_name, String publisher) {
		super();
		this.ispn = ispn;
		this.book_name = book_name;
		this.publisher = publisher;
	}

	public int getIspn() {
		return ispn;
	}

	public void setIspn(int ispn) {
		this.ispn = ispn;
	}

	public String getBook_name() {
		return book_name;
	}

	public void setBook_name(String book_name) {
		this.book_name = book_name;
	}

	public String getPublisher() {
		return publisher;
	}

	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}

	@Override
	public String toString() {
		return "Book [ispn=" + ispn + ", book_name=" + book_name + ", publisher=" + publisher + "]";
	}
	
	
	
	
}
