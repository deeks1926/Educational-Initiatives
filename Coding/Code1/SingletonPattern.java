//Creational Design Patterns
//3. Singleton Pattern

//Use Case: A configuration manager that ensures only one instance is created throughout the application.

class ConfigurationManager 
{
    private static ConfigurationManager instance;

    private ConfigurationManager() 
    {
    }

    public static ConfigurationManager getInstance() 
    {
        if (instance == null) 
        {
            instance = new ConfigurationManager();
        }
        return instance;
    }

    public void displayConfig() 
    {
        System.out.println("Displaying configuration settings.");
    }
}

public class SingletonPattern
{
    public static void main(String[] args) 
    {
        ConfigurationManager configManager = ConfigurationManager.getInstance();
        configManager.displayConfig();
    }
}