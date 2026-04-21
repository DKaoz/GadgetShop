/**
 * The Gadget class represents a gadget item with basic attributes
 * such as model, price, weight, and size.
 * 
 * @author David Kuzelewski
 * @StudentID 20518161
 */
public class Gadget
{
    // Instance variables (attributes of the Gadget)
    private String model;   // Stores the model name of the gadget
    private double price;   // Stores the price in pounds (£)
    private int weight;     // Stores the weight in grams (g)
    private String size;    // Stores the size in millimetres (mm)

    /**
     * Constructor for the Gadget class.
     * Initializes the gadget with values provided by the user.
     * 
     * @param model  The model name of the gadget
     * @param price  The price of the gadget in pounds (£)
     * @param weight The weight of the gadget in grams (g)
     * @param size   The size of the gadget in millimetres (mm)
     */
    public Gadget(String model, double price, int weight, String size)
    {
        // 'this' refers to the current object's variables
        this.model = model;
        this.price = price;
        this.weight = weight;
        this.size = size;
    }

    /**
     * Returns the model of the gadget.
     * @return model name thats a string
     */
    public String getModel()
    {
        return model;
    }

    /**
     * Returns the price of the gadget.
     * @return price in pounds (£) thats a double to allow for the anthing after the dot 
     */
    public double getPrice()
    {
        return price;
    }

    /**
     * Returns the weight of the gadget.
     * @return weight in grams (g) thats an integer ecause that what the brief stated
     */
    public int getWeight()
    {
        return weight;
    }

    /**
     * Returns the size of the gadget.
     * @return size in millimetres (mm) because that is what the brief stated 
     */
    public String getSize()
    {
        return size;
    }

    /**
     * Displays all details of the gadget to the console so that i know it works before coding the gui and reusing this code so that i caneasily  call it to display the items .
     */
    public void display()
    {
        System.out.println("Model: " + model);
        System.out.println("Price: £" + price);
        System.out.println("Weight: " + weight + " grams");
        System.out.println("Size: " + size + " mm");
    }
}