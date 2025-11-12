using System.Reflection.PortableExecutable;

class TvProgram : ProgramGod
{
private string channelName;
private double rating;
private string[] schedule;
private bool isLive;
private string host;
    public TvProgram(string name, string descripition, bool active, int duration, string[] comments, string channelName, double rating, string[] schedule, bool isLive, string host)
    : base(name, descripition, active, duration, comments)
    {
        this.channelName = channelName;
        this.rating = rating;
        this.schedule = schedule;
        this.isLive = isLive;
        this.host = host; 
    }
//3 sin parametros y con retorno

    public override string automate()
    {
          return $"the program '{name}' of channel {channelName} it is automate of emition drive of {host}";
    }
//4 sin parametros y con retorno

    public override bool comprobateState()
    {
        return isLive;
    }
//2 sin parametros y sin retorno

    public override void descripitionProgram()
    {
        Console.WriteLine($"channel: {channelName}\n description: {descripition}\n host: {host}\n rating: {rating}\nduration {duration}h");
        
    }
//2 conn parametros y con retorno

    public override int execute(int value)
    {
        int hearing = (int)(value * rating);
        
        return hearing;
    }
//2 sin parametros y sin retorno

    public override void prosecingData(string date)
    {
        Console.WriteLine($"procesing data of progam '{name}' live en  {date}");
    }
}