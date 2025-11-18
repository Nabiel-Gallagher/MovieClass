public class Movie {
    private int id;
    private String title;
    private String director;
    private String genre;
    private int duration; 
    private double price;

    // Constructor 
    public Movie() {
        id = 1;
        title = "Inception";
        director = "Christopher Nolan";
        genre = "Sci-Fi";
        duration = 148; // menit
        price = 50000; 
    }

    // Constructor parameter
    public Movie(int id, String title, String director, String genre, int duration, double price) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.genre = genre;
        this.duration = duration;
        this.price = price;
    }

    // Getter dan Setter
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;   
    }

    public String getDirector() {
        return director;
    }
    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getDuration() {
        return duration;
    }
    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    // Method print
    public void print() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Director: " + director);
        System.out.println("Genre: " + genre);
        System.out.println("Duration: " + duration + " minutes");
        System.out.println("Price: Rp" + price);
    }
}