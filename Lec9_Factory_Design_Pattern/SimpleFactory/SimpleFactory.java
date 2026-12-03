public class SimpleFactory {
    public static void main(String[] args) {
        String type = "standard";
        BurgerFactory f = new BurgerFactory();
        Burger b = f.createBurger(type);

        if(b!= null){
            b.prepare();
        }
    }
}

// Product - menu and methods
interface Burger{
    void prepare();
}

// concrete classes of products
class BasicBurger implements Burger{

    @Override
    public void prepare(){
        System.out.println("Preparing basic burger with bun, patty, and ketchup!");
    }
}

class StandardBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Preparing Standard Burger with bun, patty, cheese, and lettuce!");
    }
}

class PremiumBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("Preparing Premium Burger with gourmet bun, premium patty, cheese, lettuce, and secret sauce!");
    }
}

// Burger Factory- obj creation
class BurgerFactory{
    // returning the product
    public Burger createBurger(String type){
        if(type.equalsIgnoreCase("basic")){
            return new BasicBurger();
        }else if (type.equalsIgnoreCase("standard")) {
            return new StandardBurger();
        } else if (type.equalsIgnoreCase("premium")) {
            return new PremiumBurger();
        } else {
            System.out.println("Invalid burger type!");
            return null;
        }
    }
}
