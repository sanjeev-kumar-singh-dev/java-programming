package java_8_9_11_17_21_25_features;
public class JavaEightNewFeatureVar
{
    public static void main(String[] args)
    {
        StringOp s
            = (left, right) -> left + right;
        String op = s.concat("Hello", " World");
        System.out.println(op);
    }
}