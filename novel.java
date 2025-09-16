public class novel {
   private String title;
   private String author;
   private int ISBN;
   private String genre; 
   private double price;

   //default.constructur
//    public novel(String string, String string2, int i, int j) {
//        this.title = "The Great Gatsby";
//        this.author = "F. Scott Fitzgerald";
//        this.ISBN = 9780743273565L;
//        this.genre = "Classic Fiction";
//        this.price = 10.99;

//    }
   //constructor parameter
    public novel(String t, String a, int i, String g, double p) {
        title = t;
        author = a;
        ISBN = i;
        genre = g;
        price = p;
    }   
    // public novel() {
    //     //TODO Auto-generated constructor stub
    // }
    //getter
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public int getISBN() {
        return ISBN;
    }
    public String getGenre() {
        return genre;
    }
    public double getPrice() {
        return price;
    }
    //setter
    public void setTitle(String t) {
        title = t;
    }
    public void setAuthor(String a) {
        author = a;
    }
    public void setISBN(int i) {
        ISBN = i;
    }
    public void setGenre(String g) {
        genre = g;
    }
    public void setPrice(double p) {
        price = p;
    }

    public void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + ISBN);
        System.out.println("Genre: " + genre);
        System.out.println("Price: $" + price);
    }
}
