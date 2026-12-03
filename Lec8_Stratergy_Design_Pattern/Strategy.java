public class Strategy{
    public static void main(String[] args) {
        Robot r = new CompanionRobot(new NormalWalk(), new NormalTalk(), new NoFly());
        r.walk();
        r.talk();
        r.fly();
        r.projection();
    }
}

// has a relation with other interfaces
abstract class Robot{
    protected TalkableRobot talkBehavior;
    protected WalkableRobot walkBehavior;
    protected FlyableRobot flyBehavior;

    public Robot(WalkableRobot w, TalkableRobot t, FlyableRobot f) {
        this.walkBehavior = w;
        this.talkBehavior = t;
        this.flyBehavior = f;
    }

    // dumb methods, just direct the call 
    public void walk() {
        walkBehavior.walk();
    }

    public void talk() {
        talkBehavior.talk();
    }

    public void fly() {
        flyBehavior.fly();
    }

    public abstract void projection(); // Abstract method for subclasses

}

// strategy interface for talk
interface TalkableRobot{
    void talk();
}

// strategy interface for walk
interface WalkableRobot {
    void walk();
}

// strategy interface for fly
interface FlyableRobot{
    void fly();
}

class NormalTalk implements TalkableRobot{

    @Override
    public void talk(){
        System.out.println("can talk");
    }
}

class NoTalk implements TalkableRobot{

    @Override
    public void talk(){
        System.out.println("can't talk");
    }
}

class NormalWalk implements WalkableRobot{

    @Override
    public void walk(){
        System.out.println("can walk");
    }
}

class NoWalk implements WalkableRobot{

    @Override
    public void walk(){
        System.out.println("can't walk");
    }
}

class NormalFly implements FlyableRobot{

    @Override
    public void fly(){
        System.out.println("can fly");
    }
}

class NoFly implements FlyableRobot{

    @Override
    public void fly(){
        System.out.println("can't fly");
    }
}

// concrete class
class CompanionRobot extends Robot{

    public CompanionRobot(WalkableRobot w, TalkableRobot t, FlyableRobot f){
        super(w,t,f);
    }

    public void projection(){
        System.out.println("Displaying worker efficiently starts...");
    }
}