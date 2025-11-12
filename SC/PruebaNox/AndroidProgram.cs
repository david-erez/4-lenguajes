using System.Reflection.Metadata;

class AndroidProgram : ProgramGod
{
    private string namePeckage;
    private double sizeAplication;
    private bool cameraUse;
    private int apiSize;
    private bool useServices;
    public AndroidProgram(string name, string descripition, bool active, int duration, string[] comments,string namePeckage, double sizeAplication, bool cameraUse, int apiSize, bool useServices) 
        :base(name, descripition, active, duration, comments)
    {
        this.namePeckage = namePeckage;
        this.sizeAplication = sizeAplication;
        this.cameraUse = cameraUse;
        this.apiSize = apiSize;
        this.useServices = useServices;

    }
    //5 sin parametros y con retorno

    public override string automate()
    {
        string config = useServices
        ? $"the app '{name}' automates background services using android api {apiSize}"
         : $"the app '{name}' has no background automation features";
        return config;
    }

        
        // 6 sin parametros y con retorno
    public override bool comprobateState()
    {
        return active && apiSize >= 21;
    }
        //3 sin parametros y sin retorno

    public override void descripitionProgram()
    {
        Console.WriteLine($"aplication: {name}\n description: {descripition}\n sytem api size: {apiSize}\n name peckage: {namePeckage}\ncomments {comments}h");
        
    }
        //3 conn parametros y con retorno

    public override int execute(int value)
    {
        int result = (int)(value * sizeAplication / 10);
        return result;
    }
        //3 conn parametros y sin retorno

    public override void prosecingData(string date)
    {
        Console.WriteLine($"procesing data of progam '{name}' live en  {date}");
     
    }
}