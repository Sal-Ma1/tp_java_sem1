public class Exercice_5 {
public static float puiss(float x, int N){
float p =1;
for(int i=1;i<=N;i++){
p=p*x;
}
return p;
}
public static void main(String[] args) {
int n=3;
float x =2;
System.out.println(puiss(x,n));
}
}

