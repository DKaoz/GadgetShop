import java.util.ArrayList;

// Phone class which is the child/kid inherits from Gadgetwhich is the parent
public class Phone extends Gadget
{
    // Stores remaining call credit and starting credits inputted by the user (in minutes)
    private int credit;

    // Stores list of called numbers along with call duration, improvement which i personally added
    private ArrayList<String> calledNumbers;

    // Constructor to initialize phone details and starting credit as soon as gadget is ran 
    public Phone(String model, double price, int weight, String size, int credit)
    {
        // Call parent class (Gadget) constructor
        super(model, price, weight, size);
        // Set initial credit
        this.credit = credit;
        // Creating a call history list
        calledNumbers = new ArrayList<>();
    }

    // Returns current available credit so that just call upon in lateron isntead of having to continously 
    public int getCredit()
    {
        return credit;
    }

    // Adds credit to the phone (only if amount is positive)
    public void addCredit(int amount)
    {
        if(amount > 0)
        {
            credit = credit + amount; // Increase credit
        }
        else
        {
            // Error message for invalid input
            System.out.println("Enter a valid credit amount.");
        }
    }

    public void makeCall(String phoneNumber, int duration)
    {
        // Check if there is enough credit for the call
        if(duration <= credit)
        {
            // Deduct call duration from credit
            credit = credit - duration;

            // Store number and duration in call history
            calledNumbers.add(phoneNumber + " (" + duration + " mins)");
        }
        else
        {
            // Error message if not enough credit and 
            System.out.println("Not enough credit.Please top up.");
        }
    }

    // Returns a formatted string showing call history
    public String showCallHistory()
    {
        String result = "Call History:\n";

        // Check if no calls have been made
        if(calledNumbers.size() == 0)
        {
            result += "No calls made.\n";
        }
        else
        {
            // Loop through call history and list each call
            for(int i = 0; i < calledNumbers.size(); i +=1)// the i += 1 is a shorter way of saying (i = i+1)
            {
                result += (i + 1) + ". " + calledNumbers.get(i) + "\n";
            }
        }

        // Add remaining credit info after the 
        result += "Remaining Credit: " + credit + " minutes\n\n"; 
        return result;// not in the for loop as it would  print this out after every call, because its outside it will only print after the for loop has ran and after no calls made
    }

    // Displays phone details (inherited properties as well as credits remaining )
    public void display()
    {
        super.display(); // Call parent display method
        System.out.println("Remaining Credit: " + credit + " minutes");
    }

    // Returns a string representation of the Phone object and not the memory location
    @Override 
    public String toString()
    {
        return "Model: " + getModel() +
        ", Price: £" + getPrice() +
        ", Weight: " + getWeight() + "g" +
        ", Size: " + getSize() +
        ", Credit: " + credit + " mins";
    }
}