public class conditionals {
    public static void main(String[] args) {
        conditionals MagicEightBalls = new conditionals();
    }

    public conditionals() {
        String question = "am i making it to break";
        System.out.println(question);
        int random_int = (int) (Math.random() * 10) + 1;
        if (random_int <= 2) {
            System.out.println("yes");
        }
        if (random_int>=3&&random_int<=4){
            System.out.println("no");
        }
        if (random_int>=5&&random_int<=6){
            System.out.println("answer uncertain");
        }
        if(random_int>=7&&random_int<=8){
            System.out.println("highly unlikely");
        }
        if(random_int>=9&&random_int<=10){
            System.out.println("maybe");
        }
    }
}
