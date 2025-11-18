public class MovieDrive {
    public static void main(String[] args) {
        Movie m1 = new Movie();
        m1.print();

        System.out.println("\n============================\n");

        Movie m2 = new Movie(2, "Interstellar", "Christopher Nolan", "Sci-Fi", 169, 60000);
        m2.print();

        System.out.println("\n============================\n");

        Movie m3 = new Movie();
        m3.setId(3);
        m3.setTitle("The Dark Knight");
        m3.setDirector("Christopher Nolan");
        m3.setGenre("Action");
        m3.setDuration(152);
        m3.setPrice(55000);
        m3.print();
    }
}
