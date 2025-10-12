public class operationlogique {
    public static void main(String[] args) {
        int A=6, B=21;
        Boolean Res;
        Res = (A>B);
        System.out.println("A>B? " + Res);
        Res = !(A>B);
        System.out.println("!(A>B)? " + Res);
        Res = (A<B);
        System.out.println("A<B " + Res);
        Res = (A==B);
        System.out.println("(A==B)? " + Res);
        Res = (A!=B);
        System.out.println("(A!=B)? " + Res);
        Res = (A<B)&(A==B);
        System.out.println("(A<B)&(A==B)? " + Res);
        Res = (A<B)|(A==B);
        System.out.println("(A<B)|(A==B)? " + Res);
        Res = (A<B)^(A==B);
        System.out.println("(A<B)^(A==B)? " + Res);
        Res = (A<B)?true:false;
        System.out.println("(A<B)?true:false"+ Res);
    }
}


