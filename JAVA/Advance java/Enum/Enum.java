enum Status{
    Running, Pending, Failed, Success
}

public class Enum {
    public static void main(String[] args) {
        Status s=Status.Running;
        System.out.println(s+" => "+s.ordinal());

        Status[] ss =Status.values();
        for(Status v: ss){
            System.out.println(v+"==> "+v.ordinal());
        }

        switch (s) {
            case Running:
                System.out.println("All Good");
                break;

            case Pending:
                System.out.println("Please Wait");
                break;

            case Failed:
                System.out.println("Try Again");
                break;
        
            default:
                System.out.println("Done");
                break;
        }
        if(s==Status.Running)
            System.out.println("All Good");
        else if(s==Status.Pending)
            System.out.println("Please Wait");
        else if(s==Status.Failed)
            System.out.println("Try Again");
        else
            System.out.println("Done");
    }
}
