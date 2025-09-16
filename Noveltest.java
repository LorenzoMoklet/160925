public class Noveltest {
   // Main.java

    public static void main(String[] args) {
        Novel n1 = new Novel(12345678, "Laskar Pelangi", "Andrea Hirata", "Drama", 75000.0);
        n1.display();

        Novel n2 = new Novel();
        n2.setISBN(87654321);
        n2.setTitle("Bumi");
        n2.setAuthor("Tere Liye");
        n2.setGenre("Fiksi");
        n2.setPrice(65000);
        n2.display();
    }
} 

