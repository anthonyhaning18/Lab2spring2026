
/**
 * This is my program to show imprecision
 *
 * @author Anthony Haning, anthonyhaning@gmail.com
 * @version V1.0
 * @since 02/16/26
 */
public class Imprecision
{
    public static void main(String[] args){
        double x;
        double y;
        double z;
        
        x=12345.6789e200;
        y=1/x;
        z=x*y;
        
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println(1 - z);

    }
}