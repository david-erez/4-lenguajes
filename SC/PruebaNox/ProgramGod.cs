public abstract class ProgramGod
{
        // 5 variables publlicas
    public string name;
    public string descripition;
    public bool active;
    public int duration;
    public string[] comments;

    // 5 varaibles privadas 
    private char calification = 'A';
    private decimal budged = 3433333.3M;
    private byte integrers =123 ;
    private string[] managers = {"Marcos","Maria","Marckantony","Murillo"};
    private long underTable = 12323432;

    protected ProgramGod(string name, string descripition, bool active, int duration, string[] comments)
    {
        this.name = name;
        this.descripition = descripition;
        this.active = active;
        this.duration = duration;
        this.comments = comments;
    }

    // 5 metodos abstractos 
    public abstract void descripitionProgram();
    public abstract void prosecingData(string date);
    public abstract string automate();
    public abstract int execute(int value);
    public abstract bool comprobateState();

    // 5 metodos privados
   private void showBudget()
    {
        Console.WriteLine($"budget assigned: ${budged}");
    }
    private void showManagers()
    {
        Console.WriteLine("managers in charge:");
        foreach (string manager in managers)
        {
            Console.WriteLine($" - {manager}");
        }
    }
    private char getCalification()
    {
        return calification;
    }
    private long calculateInternalValue()
    {
        return underTable + budged.GetHashCode() + integrers;
    }
    private bool verifyIntegrity()
    {
        return budged > 1000000 && managers.Length > 2 && calification == 'A';
    }
}


