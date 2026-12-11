import java.util.ArrayList;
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
void main(String[] args){
    ArrayList<Integer> sayilar = new ArrayList<>();
    sayilar.add(0, 73);
    sayilar.add(1, 14);
    sayilar.add(2, 88);
    sayilar.add(3, 5);
    sayilar.add(4, 42);
    sayilar.add(5, 91);
    sayilar.add(6, 27);
    sayilar.add(7, 64);
    sayilar.add(8, 19);
    sayilar.add(9, 53);
    sayilar.add(10, 8);
    sayilar.add(11, 96);
    sayilar.add(12, 35);
    sayilar.add(13, 70);
    sayilar.add(14, 2);
    sayilar.add(15, 81);
    sayilar.add(16, 49);
    sayilar.add(17, 12);
    sayilar.add(18, 67);
    sayilar.add(19, 30);
    sayilar.add(20, 94);
    sayilar.add(21, 22);
    sayilar.add(22, 58);
    sayilar.add(23, 76);
    sayilar.add(24, 1);
    sayilar.add(25, 85);
    sayilar.add(26, 46);
    sayilar.add(27, 61);
    sayilar.add(28, 17);
    sayilar.add(29, 99);
    sayilar.add(30, 38);
    sayilar.add(31, 72);
    sayilar.add(32, 9);
    sayilar.add(33, 54);
    sayilar.add(34, 83);
    sayilar.add(35, 25);
    sayilar.add(36, 68);
    sayilar.add(37, 40);
    sayilar.add(38, 15);
    sayilar.add(39, 79);
    sayilar.add(40, 3);
    sayilar.add(41, 62);
    sayilar.add(42, 89);
    sayilar.add(43, 33);
    sayilar.add(44, 50);
    sayilar.add(45, 20);
    sayilar.add(46, 74);
    sayilar.add(47, 11);
    sayilar.add(48, 92);
    sayilar.add(49, 44);
    System.out.println("ilk hali="+sayilar);
    sirala(sayilar);
}
