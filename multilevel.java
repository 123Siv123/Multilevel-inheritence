
class annauniv{
    void AU(){
        System.out.print("Anna university------>");
    }
}
class university extends annauniv{
    void vtu(){
        System.out.print("Veltech university-------->");
    }
}
class vtmt extends university{
    void vm(){
        System.out.print("veltech multitech----->");
    }
}
public class Main
{
	public static void main(String[] args) {
        System.out.println("College");
		vtmt v=new vtmt();
		v.AU();
		v.vtu();
		v.vm();
	}
}