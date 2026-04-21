import java.util.ArrayList;

// MP3 class extends Gadget, inheriting its properties (model, price, etc.)
public class MP3 extends Gadget
{
    // Current available memory (in MB)
    private int memory;

    // Maximum memory capacity (original memory)
    private int maxMemory;

    // List storing sizes of downloaded songs (in MB)
    private ArrayList<Integer> songs;

    // Constructor to initialize MP3 object
    public MP3(String model, double price, int weight, String size, int memory)
    {
        // Call superclass (Gadget) constructor
        super(model, price, weight, size);

        // Set initial memory and max memory
        this.memory = memory;
        this.maxMemory = memory;

        // Initialize empty song list
        this.songs = new ArrayList<>();
    }

    // Getter method to return remaining memory
    public int getMemory()
    {
        return memory;
    }

    // Method to download music of a given size (in MB)
    public String downloadMusic(int size)
    {
        // Check if enough memory is available
        if(size <= memory)
        {
            memory -= size;        // Reduce available memory
            songs.add(size);       // Add song size to list

            return "Downloaded " + size + "MB. Remaining memory: " + memory + "MB";
        }
        else
        {
            // Not enough space
            return "Not enough memory.";
        }
    }

    // Method to delete a song of a given size (in MB)
    public String deleteMusic(int size)
    {
        // Check if a song of that size exists
        if(songs.contains(size))
        {
            songs.remove((Integer) size); // Remove song from list
            memory += size;               // Restore memory

            // Ensure memory does not exceed max capacity
            if(memory > maxMemory)
            {
                memory = maxMemory;
            }

            return "Deleted " + size + "MB. Remaining memory: " + memory + "MB";
        }
        else
        {
            // Song not found
            return "No song of that size found.";
        }
    }

    // Method to display all downloaded songs
    public String showMusic()
    {
        // Check if no songs exist
        if(songs.isEmpty())
        {
            return "No music downloaded.";
        }

        String result = "=== Downloaded Music ===\n";

        // Loop through songs and list them
        for(int i = 0; i < songs.size(); i +=1)
        {
            result += (i + 1) + ". " + songs.get(i) + "MB\n";
        }

        return result;
    }

    // Override toString method to display MP3 details and not the memory location
    @Override
    public String toString()
    {
        return "Model: " + getModel() +
        ", Price: £" + getPrice() +
        ", Weight: " + getWeight() + "g" +
        ", Size: " + getSize() +
        ", Memory: " + getMemory() + "MB";
    }
}