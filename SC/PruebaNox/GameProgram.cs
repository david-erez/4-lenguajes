using System.Windows.Markup;

public class GameProgram : ProgramGod
{
private string genre;
private int players;
private double size;
private bool online;
private string lenguage;

    public GameProgram(string name, string descripition, bool active, int duration, string[] comments, string genre,int players,double size,bool online,string lenguage)
    : base(name, descripition, active, duration, comments)
    {
        this.genre = genre;
        this.players = players;
        this.size = size;
        this.online = online;
        this.lenguage = lenguage;
    }

    public override string automate()
    {
        string mode = online ? "online" : "offline";
        return $" the  game'{name}' of gender {genre} is preparing in automate {mode}.";
    }

    public override bool comprobateState()
    {
        bool playable = active && size < 100.0;
        return playable;
    }
    //5 sin parametros y si retorno

    public override void descripitionProgram()
    {
        Console.WriteLine($"game: {name}\n description: {descripition}\n genre: {genre}\n users acctives: {players}\nonline {online}h");
        
    }
    //5 scon parametros y con retorno

    public override int execute(int value)
    {
        int score = value * players;
        return score;
    }
    //5 con parametros y csin retorno

    public override void prosecingData(string date)
    {        
        Console.WriteLine($"procesing data of progam '{name}' live en  {date}");

    }
}