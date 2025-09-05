package accesscontrolsystem;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class AccessControlSystemMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Workers> workers = new ArrayList<>();
        AccessControlSystem acs = new AccessControlSystem();
        workers.add(new Workers("Togrul",68400,"Worker"));
        workers.add(new Workers("Nuray",73800,"Worker"));
        workers.add(new Workers("Fazil",32500,"Worker"));
        workers.add(new Workers("Metin",34900,"Worker"));
        workers.add(new Workers("Nihad",56030,"Worker"));
        workers.add(new Workers("Eli",92800,"Worker"));
        workers.add(new Workers("Bruce",77777,"Boss"));

        File directory = new File("C://Users//User//OneDrive//Desktop","SecondMonthProject");

        if (!directory.exists()) directory.mkdir();

        System.out.println("________________________________________");
        System.out.println("Access Control Systemin-e xos gelmisiniz");
        System.out.println("________________________________________");

        do {
            try {
                System.out.println("Zehmet olmasa seciminizi edin");
                System.out.println("1. Isci olaraq giris etmek");
                System.out.println("2. Mudir olaraq giris etmek");
                int choice = sc.nextInt();

                switch (choice){
                    case 1:
                        try {
                            System.out.println("ID-nizi daxil edin");
                            int id = sc.nextInt();
                            acs.loginAsWorker(id);
                            if (id < 5 || id > 5);
                        } catch (ShortorLongID e){
                            throw new ShortorLongID("ID-nizin olcusu 5 reqemli olmalidir");
                        }
                        break;
                    case 2:
                        try {
                        System.out.println("ID-nizi daxil edin");
                        int id = sc.nextInt();
                        acs.loginAsBoss(id);
                            System.out.println("Seciminizi edin");
                            System.out.println("1. Isci elave etmek");
                            System.out.println("2. Isci silmek");
                            System.out.println("3. Isci ID-sine gore tapmaq");
                            System.out.println("4. Cixis");
                            int choice2 = sc.nextInt();
                            switch (choice2){
                                case 1:
                                    System.out.println("Adinizi daxil edin");
                                    String name = sc.nextLine();
                                    System.out.println("ID-nizi qeyd edin");
                                    int id1 = sc.nextInt();
                                    System.out.println("Rankinizi qeyd edin");
                                    String rank = sc.nextLine();
                                    if (rank.equalsIgnoreCase("boss")){
                                        System.out.println("Yasinizi daxil edin");
                                        int yas = sc.nextInt();
                                        if (yas >= 25){
                                            System.out.println("Boss olmaq isteyirsinizmi? (Xeyr ve Beli ile cavab verin)");
                                            String  qerar = sc.nextLine();
                                            if (qerar.equalsIgnoreCase("Beli")){
                                                System.out.println("Boss olaraq ugurla elave olundunuz");
                                                workers.add(new Workers(name , id1 , rank));
                                            } else {
                                                System.out.println("Isci olaraq elave olundunuz");
                                            }
                                        } else {
                                            System.out.println("Boss olmaq ucun yasiniz azdir ");
                                        }
                                    } else {
                                        workers.add(new Workers(name , id , rank));
                                        System.out.println("Yeni isci elave olundu : " + name + id1 + rank );
                                    }
                                    break;
                                case 2:
                                    System.out.println("Silmek istediyiniz iscinin ID-sini qeyd edin");
                                    int idToRemove = sc.nextInt();
                                    workers.remove(idToRemove);
                                    System.out.println("Isci ugurla silindi : " + idToRemove);
                                    break;
                                case 3:
                                    System.out.println("Tapmaq istediyiniz iscinin ID-sini qeyd edin");
                                    int idToFind = sc.nextInt();
                            }

                        if (id < 5 || id > 5);
                    } catch (ShortorLongID e){
                    throw new ShortorLongID("ID-nizin olcusu 5 reqemli olmalidir");
                    }

                }

            } catch (NotNumber e){
                throw new NotNumber("1 veya 2 ededini daxil edin");
            }


        }

    }

}
