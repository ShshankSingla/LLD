public class ThreadSafeEagerSingleton {
    // instead of putting null in global instance we instantiate it(already put an obj)
    private static ThreadSafeEagerSingleton instance = new ThreadSafeEagerSingleton();

    // constructor
    private ThreadSafeEagerSingleton(){
        System.out.println("Singleton Constructor called");
    }

    public static ThreadSafeEagerSingleton getInstance(){
        //no need to check or aquire lock
        return instance;
    }

    public static void main(String[] args) {
        ThreadSafeEagerSingleton s1 = ThreadSafeEagerSingleton.getInstance();
        ThreadSafeEagerSingleton s2 = ThreadSafeEagerSingleton.getInstance();

        System.out.println(s1 == s2);
    }


}
