import java.util.Scanner;

public class PartyAfil
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        String party = " ";

        System.out.println("Choose your party affiliation: (D) for democrat, (R) for republican, (I) for independent ");
        party = in.nextLine().toUpperCase(); //D R I or something else

        if(party.equals("D"))
        {
            System.out.println("You chose Democrat you get a donkey");
        }
        else if(party.equals("R"))
        {
            System.out.println("You chose Republican you get a Elephant");
        }
        else if(party.equals("I"))
        {
            System.out.println("You chose independent you get a man");
        }
        else
        {
            System.out.println("I dont know what party that is Einstein");
        }


    }
}
