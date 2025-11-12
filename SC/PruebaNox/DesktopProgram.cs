public class DesktopProgram : ProgramGod
{
private string operatingSystem;
private bool multiSupport;
private double memoryUsage;
private string mainLanguage;
private bool incluedeInstaller;

    public DesktopProgram(string name, string descripition, bool active, int duration, string[] comments, string operatingSystem,bool multiSupport,double memoryUsage, string mainLanguage, bool incluedeInstaller
)
    : base(name, descripition, active, duration, comments)
    {
        this.operatingSystem = operatingSystem;
        this.multiSupport = multiSupport;
        this.memoryUsage = memoryUsage;
        this.mainLanguage = mainLanguage;
        this.incluedeInstaller = incluedeInstaller;
    }

    public override string automate()
    {
        return $" the  aplication'{name}' made whit {mainLanguage} is preparing in automate whit {operatingSystem}.";
    }

    public override bool comprobateState()
    {
        return active && memoryUsage > 30.87;
    }
    //4 sin parametros y sin retorno

    public override void descripitionProgram()
    {
        Console.WriteLine($"aplication: {name}\n description: {descripition}\n sytem operating: {operatingSystem}\n :include isnstaller {incluedeInstaller}\ncomments {comments}h");
        
    }
    //4 con parametros y con retorno

    public override int execute(int value)
    {
        int consumo = (int)(memoryUsage * value);
        return consumo;
    }
    //4 con  parametros y sin retorno retorno

    public override void prosecingData(string date)
    {
        Console.WriteLine($"procesing data of progam '{name}' live en  {date}");
        
    }
}