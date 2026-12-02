
public class Boxing{
        public static void main(String[]args){
        
                int num1= 10;
                Integer obj1 = Integer.valueOf(num1);

                System.out.println(num1);
                System.out.println(obj1);


                int value = obj1.intValue();
                System.out.println(value);


                char ch = 'A';
                Character obj2 = Character.valueOf(ch);

                System.out.println(ch);
                System.out.println(obj2);

                char value1 = obj2.charValue();
                System.out.println(value1);
        }
}