import java.util.ArrayList;
import java.util.List;

public class CommandDesignPattern{
    public static void main(String[] args) {
        RemoteController remote = new RemoteController();

    Light light = new Light();
    Fan fan = new Fan();

    remote.setCommand(0, new LightCommand(light));
    remote.setCommand(1, new FanCommand(fan));

    remote.pressButton(0); // Light ON
    remote.pressButton(0); // Light OFF

    remote.pressButton(1); // Fan ON
    remote.pressButton(1); // Fan OFF
    remote.pressButton(2); // No command assigned
    }
}

// ----------------------------
// Invoker: Remote Controller with static array of 4 buttons
// ----------------------------
class RemoteController{
    private static final int numButtons = 4;
    private List<ICommand> buttons;
    private List<Boolean> buttonPressed;

    public RemoteController() {
        buttons = new ArrayList<>(numButtons);
        buttonPressed = new ArrayList<>(numButtons);
        for (int i = 0; i < numButtons; i++) {
            buttons.add( null);
            buttonPressed.add(false);  // false = off, true = on
        }
    }

    public void setCommand(int idx, ICommand cmd) {
        if (idx >= 0 && idx < numButtons) {
            buttons.set(idx,cmd);
            buttonPressed.set(idx,false);
        }
    }

    public void pressButton(int idx) {
        if (idx >= 0 && idx < numButtons && buttons.get(idx) != null) {
            if (!buttonPressed.get(idx)) {
                buttons.get(idx).execute();
            } else {
                buttons.get(idx).undo();
            }
            buttonPressed.set(idx,!buttonPressed.get(idx));
        } else {
            System.out.println("No command assigned at button " + idx);
        }
    }
}

interface ICommand{
    void execute();
    void undo();
}

// receiver
class Light{
    public void on(){
        System.out.println("Ligth is ON");
    }

    public void off(){
        System.out.println("Ligth is OFF");
    }
}
class Fan{
    public void on()  {
        System.out.println("Fan is ON");
    }
    public void off() {
        System.out.println("Fan is OFF");
    }
}

// concrete implementation
class LightCommand implements ICommand{
    private Light light;

    public LightCommand(Light l){
        this.light = l;
    }

    public void execute(){
        light.on();
    }

    public void undo(){
        light.off();
    }
}

class FanCommand implements ICommand{
    private Fan fan;

    public FanCommand(Fan f){
        this.fan = f;
    }

    public void execute(){
        fan.on();
    }

    public void undo(){
        fan.off();
    }

}

