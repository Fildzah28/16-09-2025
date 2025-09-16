public class noveltest {
  public static void main(String[] args) {
    novel novel1 = new novel("Laut Bercerita", "Tere Liye",4656,"aksi", 50.000);
    novel1.display();
    novel novel2 = new novel("basuh", "banu", 35354, "life", 90000.0);
    novel2.display();
    //setter
    novel novel3 = new novel(null, null, 0, null, 0);
    novel3.setISBN(4655);
    novel3.setAuthor("Tere Liye");
    novel3.setGenre("aksi");
    novel3.setPrice(50.000);
    novel3.setTitle("Laut Bercerita");
  }  
  
}
