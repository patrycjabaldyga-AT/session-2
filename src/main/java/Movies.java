import java.util.HashSet;
import java.util.LinkedHashMap;

public class Movies {

    static void main(String[] args) {

        /* HashSet example */
        HashSet<String> movies = new HashSet<>();
        movies.add("Frieren");
        movies.add("Jujustu Kaisen");
        movies.add("Berserk");
        movies.add("Berserk");
        movies.add("Naruto");
        System.out.println(movies);
        System.out.println("Move does contain: " + movies.contains("Naruto") );

        /* LinkedHashMap example */
        LinkedHashMap<String,String> movieDetails = new LinkedHashMap<>();
        movieDetails.put("Eman", "1990");
        movieDetails.put("Costa", "1930");
        movieDetails.put("Sami", "2006");
        movieDetails.put("Sarah", "1873");
        movieDetails.put("Tom", "2008");
        System.out.println(movieDetails.get("Eman"));
        System.out.println(movieDetails.containsValue("1930"));
    }

}
