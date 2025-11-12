using System.ComponentModel;
using System.Reflection.Metadata;
using System.Runtime.CompilerServices;

internal class Program
{
    private static void Main(string[] args)
    {
        string[] comentarios = { "good ", "very good", "good" };
        string[] hora = { "23", "12", "12", "23" };
        AndroidProgram androidProgram = new AndroidProgram("chat good", "aplication whit good segurity", true, 45, comentarios, "com.cahtGood.app", 130.8, true, 33, true);
        DesktopProgram desktopProgram = new DesktopProgram("saramanbivhe","aplication fitnes",true,233,comentarios,"win 10",true,43.2,"php",true);
        GameProgram gameProgram = new GameProgram("infiniy hell", "inionix is god very god", true, 23, comentarios, "accion", 1, 43.5, true, "español de españatio");
        TvProgram tvProgram = new TvProgram("señal colombia","promgram of tv international",true,40,comentarios,"7",9.3,hora,true,"Carlos Amacaro");
        WebProgram webProgram = new WebProgram("system developing ","system develeping of developer and developer",true,34,comentarios,"wwww.wwwww.com",1234,'A',"webweb deleveloper",234.3);

System.Console.WriteLine("------------------------------------------------------------------------------------------");
        gameProgram.descripitionProgram();
        Console.WriteLine(gameProgram.automate());
        Console.WriteLine(gameProgram.comprobateState());
        gameProgram.prosecingData("23-11-2028");
        Console.WriteLine(gameProgram.execute(10));
System.Console.WriteLine("------------------------------------------------------------------------------------------");


        androidProgram.descripitionProgram();
        Console.WriteLine(androidProgram.automate());
        Console.WriteLine(androidProgram.comprobateState());
        androidProgram.prosecingData("23-11-2028");
        Console.WriteLine(androidProgram.execute(20));
System.Console.WriteLine("------------------------------------------------------------------------------------------");

        desktopProgram.descripitionProgram();
        Console.WriteLine(desktopProgram.automate());
        desktopProgram.prosecingData("22-11-2028");
        Console.WriteLine(desktopProgram.comprobateState());
        Console.WriteLine(desktopProgram.execute(3));
System.Console.WriteLine("------------------------------------------------------------------------------------------");

        tvProgram.descripitionProgram();
        Console.WriteLine(tvProgram.automate());
        tvProgram.prosecingData("22-11-2028");
        Console.WriteLine(tvProgram.comprobateState());
        Console.WriteLine(tvProgram.execute(50000));
System.Console.WriteLine("------------------------------------------------------------------------------------------");

        webProgram.descripitionProgram();
        Console.WriteLine(webProgram.automate());
        webProgram.prosecingData("22-11-2028");
        Console.WriteLine(webProgram.comprobateState());
        Console.WriteLine(webProgram.execute(10));


    }
}
