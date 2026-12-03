public class SimpleSingleton {
    // act as globally created single obj and flag
    private static SimpleSingleton instance = null;

    // constructor
    private SimpleSingleton() {
        System.out.println("Singleton Constructor called");
    }

    // return new created object
    public static SimpleSingleton getInstance() {
        if (instance == null) {
            instance = new SimpleSingleton();
        }
        return instance;
    }

    public static void main(String[] args) {
        SimpleSingleton s1 = SimpleSingleton.getInstance();
        SimpleSingleton s2 = SimpleSingleton.getInstance();

        // ensure both time we are getting same obj 
        System.out.println(s1 == s2);
    }
}