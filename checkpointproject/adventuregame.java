package checkpointproject;
import java.util.Scanner;


public class adventuregame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("You wake up. You don't recognize the bed you are in. You are groggy and still somewhat out of it. As you are coming too, slowly, you feel something cold on your ankles. They are ankle cuffs. You are in a hospital bed. \nHow did you get here? You hear voices talking in the hallway. They're getting closer. Do you");
        System.out.print("[a] Pretend to be asleep? or [b] Confront whoever walks the through door?: ");
        String choice1 = scanner.nextLine();
        
        if (choice1.equalsIgnoreCase("a")) {
            System.out.println("The two men speaking come into the room. One is speaking about how bad the coffee is while the other is checking a clipboard. He walks toward you and looks at the machines beeping beside your bed. On his waist is a set of keys. Do you");
            System.out.print("[a] Stay quiet? or [b] Suddenly sit up?: ");
            String subChoice1 = scanner.nextLine();

            if (subChoice1.equalsIgnoreCase("a")) {
                System.out.println("You have chosen to stay quiet. The two men start speaking about something that they refer to as Project Alpha. They mention that you must be carefully monitored until you are called for. The man in the lab coat inquires as to what affect this procedure will have on you. The man in the suit replies that it is none of his concern. As the man in the lab coat turns his back to leave, you lunge at him with all of your strength. He is JUST within arms reach. You grab him an put him in a headlock. \nThe man in the suit turns to hit a red alarm button on the wall, but before he can you threathen to snap the neck of the man in the lab coat if he does. You instruct lab coat to hand you the keys on his hip. He complies. You instruct the suit to move to the  far corner of the room. Once he is there, you constrict the air to the man in the lab coat until he passes out, and then immediately find the cuff key and release yourself from your restraints. \nYou scan the room for a weapon and find a scalpel on the counter on the opposite of your bed. you grab it and hold it in the direction of the man in the black suit. You instruct him to get in the bed and cuff his ankles. He complies, sayingyou wont make it off the floor. \nBut you dont listen. Because you're not planning on going anywhere. \nYou want answers.");
                System.out.println("Congratulations! You've completed the First Level!");
            } else if (subChoice1.equalsIgnoreCase("b")) {
                System.out.println("You have chosen to sit up. As the men walk in, you sit up abruptly. They are startled. The lab coat rushes to restrain you while the other turns to hit a red alarm button on the wall. You try to fight back, but the lab coat has you at a disadvantage. You struggle but to no avail. The suit walks up to you with a needle in his hand. You scream and try to break free, but the drug is already working its way through your veins. /nYou slowly start to fade back into darkness.");
            }else {
                System.out.println("Please make a selection to continue.");
            }

        }else if (choice1.equalsIgnoreCase("b")) {
            System.out.println("You decide to confront them. The two men walk in the room. One wearing a lab coat and the other a black suit. They freeze when they see you awake. Do you");
            System.out.print("[a] Demand answers? or [b] Try to rip off the cuffs?: ");
            String subChoice2 = scanner.nextLine();

            if (subChoice2.equalsIgnoreCase("a")) {
                System.out.println("You have chosen to demand answers. The men are shocked that you are awake. The man in the lab coats looks down, in thought, and mumbles something like shouldn't be possible! You ignore their confusion and start demanding ansers. Who are you?!? What am I doing here? Where am I?! But no answers are given as the man in the lab coat snaps back into reality and rushes to restrain you as the suit turns to hit a red alarm button on the wall.");
            }else if (subChoice2.equalsIgnoreCase("b")) {
                System.out.println("You have chosen to try and rip off your cuffs. This does not yield any success and while you stuggle, the man in the lab coat pulls a needle out of a pocket and sticks you in the neck. \nYou slowly fade back into darkness.");
            }else {
                System.out.println("Please make a selection to continue.");
            }
        }else {
            System.out.println("Please make a selection to continue.");
        }

        scanner.close();
    }
}
