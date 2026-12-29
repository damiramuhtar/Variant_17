public class RouteService {
    static String info() {
        return Tour.NAME + ": " + Tour.PRICE + " KZT";
    }
    static boolean search(String word) {
        return Tour.NAME.toLowerCase().contains(word.toLowerCase());
    }
}
