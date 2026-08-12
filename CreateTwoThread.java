public class CreateTwoThread {
    public static void main(String[] args) {
        InnerCreateTwoThread i1 = new InnerCreateTwoThread("Abhi");
        InnerCreateTwoThread i2 = new InnerCreateTwoThread("shre");

        i1.start();
        i2.start();

        
    }
}
class InnerCreateTwoThread extends Thread{
    private String ThreadName;

    InnerCreateTwoThread(String name){
        this.ThreadName=name;
    }
    public void run(){
        try{
            for(int i=1;i<=3;i++){
                System.out.println(ThreadName+" executing "+i);
                Thread.sleep(5000);
            }
        }catch(InterruptedException e){
            System.out.println(ThreadName+ " was interrupted");
        }
        System.out.println("execution done");
    }
}

