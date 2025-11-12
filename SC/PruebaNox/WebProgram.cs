using System.Net;

class WebProgram : ProgramGod
{
private  string url;
private int activeUsers;
private char calification;
private string nameProgram;
private double bandwidth;

    public WebProgram(string name, string descripition, bool active, int duration, string[] comments, string url,int activeUsers,char calification,string nameProgram,double bandwidth)
     : base(name, descripition, active, duration, comments)
    {
        this.url = url;
        this.activeUsers = activeUsers;
        this.calification = calification;
        this.nameProgram = nameProgram;
        this.bandwidth = bandwidth;
        
    }

//1 sin parametros y con retorno
    public override string automate()
    {
        return $"the web program ‘{nameProgram}’ is automating tasks at the URL {url} with a rating of ‘{calification}’";
    }
    // 2 sin parametros y con retorno
    public override bool comprobateState()
    {
        bool estatus = activeUsers > 0;
        return estatus;
    }
    // 1 sin parametros y sin retorno

    public override void descripitionProgram()
    {
        Console.WriteLine($"program: {nameProgram}\n description: {descripition}\n URL: {url}\n users acctives: {activeUsers}\ncalifiacation{calification}\nduration {duration}h");
    }
    // 1  con parametros y con retorno
    public override int execute(int value)
    {
        int result = value * duration;
        return result;
    }

    // 1 con parametros y sin retorno
    public override void prosecingData(string date)
    {
        Console.WriteLine($"the program is procecing {date} is good");
    }
}