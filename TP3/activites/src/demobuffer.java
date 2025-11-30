public class demobuffer {
piblic static void main (sting[]args){
    StringBuffer ch1=new StringBuffer("j");
    StringBuffer ch2=new StringBuffer(); 
    ch2=ch2.append("l");
    System.Out.println("ch2="+ch2);
    StringBuffer ch_sb=ch1;
    ch1=ch1.append("ava");
    ch_sb=ch_sb.append("est sensible a la casse");
    System.Out.println("le contenue de ch_sb:"+ch_sb);
      System.Out.println("le contenue de ch1:"+ch1);
      boolean test=(ch_sb==ch1);
      if (test){
        System.Out.println("ch_sb et ch1 pointent sur le meme objet!");
      }else{
        System.Out.println("ch_sb et ch1 pointent sur le meme défférents!");
      }
      ch2=ch2.append("angege");
      System.Out.println("ch2="+ch2);
}
}
