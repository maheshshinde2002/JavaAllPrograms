package ClassCode;

public final class ImmutableClassDemo {

    private final int id;
    private  final  String name ;

    ImmutableClassDemo(int id,String name){
        this.id=id;
        this.name=name;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return  name;
    }

}
class Test{
    public static void main(String[] args) {
        ImmutableClassDemo d=new ImmutableClassDemo(20,"mahesh");
        System.out.println(d.getId());
        System.out.println(d.getName());
    }
}

