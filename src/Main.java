import java.io.*;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;
//Program autorstwa Kacper Kuczawski 20195
public class Main{

    public static int plikOtwarty = 0;

    public static void main(String[] args) throws IOException {
        Miecz[] tabM = new Miecz[100];
        String nazwaT, typT, runaT, nazwaB = null;
        double dT;
        Scanner sc = new Scanner(System.in);
        Miecz m;
        int w1, w2, w3, cT, i, d, d0, wz, w4, w5, w6;
        if(plikOtwarty == 0){
            System.out.print("\n1. Utwórz bazę danych\n2. Otwórz bazę danych\n3. Zakończ\n ");
            do{
                w1 = sc.nextInt();
            } while(w1!=1 && w1!=2 && w1!=3);
            if(w1 == 1){
                System.out.flush();
                System.out.print("\nPodaj nazwę bazy danych nazwa.dat:");
                nazwaB = sc.next();
                utworz(nazwaB);
                i  = 0;
                d0 = 0;
                do{
                    System.out.print("\nPodaj nazwę: ");
                    nazwaT = sc.next();
                    System.out.print("\nPodaj typ: ");
                    typT = sc.next();
                    System.out.print("\nPodaj długość [m]: ");
                    dT = sc.nextDouble();
                    System.out.print("\nPodaj runę: ");
                    runaT = sc.next();
                    System.out.print("\nPodaj cenę: ");
                    cT = sc.nextInt();
                    Miecz temp = new Miecz(nazwaT, typT, dT, runaT, cT);
                    tabM[i] = temp;
                    i  = i+1;
                    d0 = d0+1;
                    System.out.print("\nWczytać kolejny obiekt? (1/0) \n");
                    w2 = sc.nextInt();
                } while(w2 == 1);
                try{
                        FileOutputStream fileOut = new FileOutputStream(nazwaB);
                        ObjectOutputStream out = new ObjectOutputStream(fileOut);
                        for(i=0; i<d0; i++){
                            out.writeObject(tabM[i]);
                        }
                        out.close();
                        fileOut.close();
                    }
                    catch (IOException ixc){
                        ixc.printStackTrace();
                    }
            }
            if(w1 == 2){
                System.out.print("\nPodaj nazwę bazy:");
                nazwaB = sc.next();
                if(sprawdz(nazwaB)){
                    otworz(nazwaB, tabM);
                }
            }
            if(w1 == 3){
                System.exit(0);
            }
        }
        if(plikOtwarty == 1){
            d = 0;
            try{
            FileInputStream filein = new FileInputStream(nazwaB);
            ObjectInputStream in = new ObjectInputStream(filein);
            try{
                for(i=0; i<tabM.length; i++){
                    tabM[i]= (Miecz) in.readObject( );
                    d = d+1;
                }
            }
            catch (EOFException exc){
                System.out.print("\nKoniec Pliku\n");
                clss();
            } 
            catch (ClassNotFoundException e){
                throw new RuntimeException(e);
            }
            in.close();
            filein.close();
            }
            catch (IOException ixc){
                ixc.printStackTrace();
            }
            i = 0;
            w3 = 0;
            while(w3!=4){
            System.out.print("\n1.Przegląd bazy\n2.Sortowanie bazy\n3.Usuń bazę\n4.Zakończ\n");
            do{
                w3 = sc.nextInt();
            } while(w3!=1 && w3!=2 && w3!=3 && w3!=4);
            if(w3 == 1){
                w4 = 0;
                while(i<d && w4!=6){
                    clss();
                    System.out.print("\n1. Następna pozycja 2. Poprzednia pozycja 3. Zmień element 4. dodaj element 5 usuń element 6. Wyjdź\n");
                    System.out.print("\nElement nr "+(i+1)+" :\n");
                    tabM[i].drukujDane();
                    do{
                        w4 = sc.nextInt();
                    } while(w4!=1 && w4!=2 && w4!=3 && w4!=4 && w4!=5 && w4!=6);
                    if(w4 == 1){
                        i = i+1;
                        if(i>=d) i = 0;
                    }
                    if(w4 == 2){
                        i = i-1;
                        if(i<0) i = d-1;
                    }
                    if(w4 == 3){
                        System.out.print("\nPodaj numer pola do zmiany: ");
                        w5 = sc.nextInt();
                        if(w5 == 1){
                            System.out.print("\nPodaj nową nazwę: ");
                            nazwaT = sc.next();
                            tabM[i].nazwa = nazwaT;
                            System.out.print("\nNazwa zmieniona");
                        }
                        if(w5 == 2){
                            System.out.print("\nPodaj nowy typ: ");
                            typT = sc.next();
                            tabM[i].typ = typT;
                            System.out.print("\nTyp zmieniony");
                        }
                        if(w5 == 3){
                            System.out.print("\nPodaj nową długość: ");
                            dT = sc.nextDouble();
                            tabM[i].l = dT;
                            System.out.print("\nDługość zmieniona");
                        }
                        if(w5 == 4){
                            System.out.print("\nPodaj nową runę: ");
                            runaT = sc.next();
                            tabM[i].runa = runaT;
                            System.out.print("\nRuna zmieniona");
                        }
                        if(w5 == 5){
                            System.out.print("\nPodaj nową cenę: ");
                            cT = sc.nextInt();
                            tabM[i].cena = cT;
                            System.out.print("\nCena zmieniona");
                        }
                    }
                    if(w4 == 4){
                        i = d;
                        d = d+1;
                        tabM[i] = new Miecz();
                        tabM[i].podajDane();
                    }
                    if(w4 == 5){
                        if(i == (d-1)){
                            tabM[i] = new Miecz();
                            d = d-1;
                            i = 0;
                        } else{
                            for(int j=i; j<(d-1); j++){
                                tabM[j]=tabM[j+1];
                            }
                            tabM[d-1] = new Miecz();
                            d = d-1;
                        }
                    }
                }
            }
            if(w3 == 2){
                System.out.print("\nWybierz numer pola, dla którego ma wystąpić sortowanie: ");
                do{
                    w6 = sc.nextInt();
                } while(w6!=1 && w6!=2 && w6!=3 && w6!=4 && w6!=5);
                if(w6 == 1){
                    for (int j = 0; j<(d-1); j++){
                        for(int k = (j+1); k<d; k++){
                            Miecz m1 = tabM[k];
                            Miecz m2 = tabM[j];
                            if (m2.nazwa.compareTo(m1.nazwa) > 0){
                                m = m2;
                                tabM[j] = m1;
                                tabM[k] = m;
                            }
                        }
                    }
                    System.out.print("\nPosortowano według nazwy.");
                }
                if(w6 == 2){
                    for (int j = 0; j<(d-1); j++){
                        for(int k = (j+1); k<d; k++){
                            Miecz m1 = tabM[k];
                            Miecz m2 = tabM[j];
                            if (m2.typ.compareTo(m1.typ) > 0){
                                m = m2;
                                tabM[j] = m1;
                                tabM[k] = m;
                            }
                        }
                    }
                    System.out.print("\nPosortowano według typu.");
                }
                if(w6 == 3){
                    for (int j = 0; j<(d-1); j++){
                        for(int k = (j+1); k<d; k++){
                            Miecz m1 = tabM[k];
                            Miecz m2 = tabM[j];
                            if (m2.l > m1.l){
                                m = m2;
                                tabM[j] = m1;
                                tabM[k] = m;
                            }
                        }
                    }
                    System.out.print("\nPosortowano według długości.");
                }
                if(w6 == 4){
                    for (int j = 0; j<(d-1); j++){
                        for(int k = (j+1); k<d; k++){
                            Miecz m1 = tabM[k];
                            Miecz m2 = tabM[j];
                            if (m2.runa.compareTo(m1.runa) > 0){
                                m = m2;
                                tabM[j] = m1;
                                tabM[k] = m;
                            }
                        }
                    }
                    System.out.print("\nPosortowano według runy.");
                }
                if(w6 == 5){
                    for (int j = 0; j<(d-1); j++){
                        for(int k = (j+1); k<d; k++){
                            Miecz m1 = tabM[k];
                            Miecz m2 = tabM[j];
                            if (m2.cena > m1.cena){
                                m = m2;
                                tabM[j] = m1;
                                tabM[k] = m;
                            }
                        }
                    }
                    System.out.print("\nPosortowano według ceny.");
                }
            }
            if(w3 == 3){
                File f = new File(nazwaB);
                f.delete();
                System.out.print("\nPlik usunięty");
                System.exit(0);
            }
            if(w3 == 4){
                System.out.print("\nZapisać pracę? (1-tak)\n");
                wz = sc.nextInt();
                if(wz == 1){
                    try{
                        FileOutputStream fileOut = new FileOutputStream(nazwaB);
                        ObjectOutputStream out = new ObjectOutputStream(fileOut);
                        for(i=0; i<d; i++){
                            out.writeObject(tabM[i]);
                        }
                        out.close();
                        fileOut.close();
                    }
                    catch (IOException ixc){
                        ixc.printStackTrace();
                    }
                }
                System.exit(0);
            }
            }
        }
    }
    static void utworz(String nazwa) throws IOException {
        Scanner sc = new Scanner(System.in);
        boolean popr;
        popr = sprawdz(nazwa);
        while(!popr){
            System.out.flush();
            System.out.print("\nPodaj nazwę bazy danych nazwa.dat:");
            nazwa = sc.next();
            popr = sprawdz(nazwa);
            System.out.print("\nWyniki: "+popr);
            if(!popr){
                clss();
            }
        }
        if(popr){
            FileOutputStream fileOut = new FileOutputStream(nazwa);
            System.out.print("\nPlik o nazwie "+nazwa+" został utworzony.\n");
            fileOut.close();
            plikOtwarty = 1;
            for(int i=0; i<100; i++){
                System.out.print(".");
            }
            clss();
        }
    }
    static boolean sprawdz(String s){
        boolean popr = true;
        int d = s.length();
        String typ = ".dat";
        String spT = s.substring(d-4);
        if(spT.equals(typ)){
            System.out.print("\nPoprawne rozszerzenie.\n");
        } else{
            System.out.print("\nNiepoprawne rozszerzenie.\n");
            popr = false;
        }
        return popr;
    }
    static void clss(){
    System.out.println(new String(new char[25]).replace("\0","\r\n"));
    }
    static void otworz(String nazwa, Miecz[] tabM) {
        int i=0;
        try {
            FileInputStream filein = new FileInputStream(nazwa);
            ObjectInputStream in = new ObjectInputStream(filein);
            try {
                while (true) {
                    tabM[i] = (Miecz) in.readObject();
                    i = i + 1;
                }
            } catch (EOFException eoxc) {
                System.out.print("\nKoniec Pliku\n");
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
            in.close();
            filein.close();
        }
        catch (IOException ixc){
        ixc.printStackTrace();
        }
            plikOtwarty = 1;
    }

}

class Miecz implements Serializable{

    String nazwa;
    String typ;
    double l;
    String runa;
    int cena;

    Miecz(){}

    Miecz(String N, String T, double d, String R, int c){
        this.nazwa = N;
        this.typ = T;
        this.l = d;
        this.runa = R;
        this.cena = c;
    }

    void podajDane(){
        String N, T, R;
        int c;
        double d;
        Scanner sc = new Scanner(System.in);
        System.out.print("\nPodaj nazwę: ");
        N = sc.next();
        System.out.print("\nPodaj typ: ");
        T = sc.next();
        System.out.print("\nPodaj długość [m]: ");
        d = sc.nextDouble();
        System.out.print("\nPodaj runę: ");
        R = sc.next();
        System.out.print("\nPodaj cenę: ");
        c = sc.nextInt();
        nazwa = N;
        typ = T;
        l = d;
        runa = R;
        cena = c;
    }

    void drukujDane(){
        System.out.println("Nazwa: "+nazwa);
        System.out.println("Typ: "+typ);
        System.out.println("Długość: "+l+ " m");
        System.out.println("Runa: " +runa);
        System.out.println("Cena: " +cena+ " monet");
        System.out.println();
    }
}