import java.util.ArrayList;
import java.util.Random;
public static void sirala(ArrayList<Integer> array){
    int a = 0;
    for(int tur=0;tur<=5000;tur++){
        if(a+1>=array.size()){
            a = 0;
        }else if (array.get(a)>array.get(a+1)){
            int gecici = array.get(a);
            array.set(a,array.get(a+1));
            array.set(a+1,gecici);
        }else{
            a = a+1;
        }
    }
    System.out.println("son hali="+array);
}
void main(){
    ArrayList<Integer> sayilar = new ArrayList<>();
    Random rand = new Random();
    int y = 0;
    while (sayilar.size() < 50) {
        int randomsayi = rand.nextInt(101);
        sayilar.add(y,randomsayi);
        y = y+1;
    }
    System.out.println("ilk hali="+sayilar);
    sirala(sayilar);
}
