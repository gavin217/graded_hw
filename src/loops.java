public class loops {
    public static void main(String[] args) {
        loops mycount=new loops();
    }
    public loops(){
        countUp();
        nestedLoop();
        countByThrees();
        countDown();
    }
    public void countUp(){
    for(int x=1; x<6 ;x=x+1){
        System.out.println(x);
        }
    }
    public void countByThrees(){
        for(int y=3;y<=15;y=y+3){
            System.out.print(y );
        }
    }
    public void countDown(){
        for(int z=10;z>0;z=z-1){
            System.out.print(z);
            System.out.print(", ");
        }
        System.out.println("happy loop year");
    }
    public void nestedLoop(){
for(int a=1;a<6;a=a+1){
    System.out.println();
    for(int b=1;b<=a;b=b+1){
        System.out.print(a +" ");
    }
}
    }
}
