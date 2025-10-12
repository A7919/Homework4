//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Задача № 1
        byte aa = 5;
        System.out.println(aa);
        short ab  = 16787;
        System.out.println(ab);
        int ac = 58674;
        System.out.println(ac);
        long ad = 69006658449L;
        System.out.println(ad);
        float ae = 6.56f;
        System.out.println(ae);
        double af = 78.5678;
       System.out.println(af);

        // Задача № 2
        double a = 27.12;
        System.out.println(a);
        long b = 987678965549L;
        System.out.println(b);
        double c = 2.786;
        System.out.println(c);
        short d = 569;
        System.out.println(d);
        short e = -159;
        System.out.println(e);
        short f = 27897;
        System.out.println(f);
        byte g = 67;
        System.out.println(g);

        //Задача № 3
        byte class1 = 23;
        byte class2 = 27;
        byte class3 = 30;
        short totalPeper = 480;
        int totalClass = class1 + class2 + class3;
        int even = totalPeper / totalClass;
        System.out.println(even);

        // Задача № 4
        byte bottle = 16;
        byte time = 2;
        int oneMinut = bottle / time;
        System.out.println(" За одну минуту машина производит " + oneMinut + " бутылок ");
        int hour = 60;
        int day = hour * 24;
        int month = day * 30;
        int minut20 = oneMinut * 20;
        System.out.println(" За 20 минут машина произвела " + minut20 + " штук бутылок ");
        int day1 = day * oneMinut;
        System.out.println(" За один день машина произвела " + day1 + " штук бутылок ");
        int day3 = day1 * 3;
        System.out.println(" За 3 дня машина произвела " + day3 + " штук бутылок ");
        int month1 = day3 * 10;
        System.out.println(" За 1 месяц машина произвела " + month1+ " штук бутылок ");

        // Задача № 5
        byte color = 120;
        byte whiteColor = 2;
        byte brounColor = 4;
        int classRoom = color / (whiteColor + brounColor);
        System.out.println(" В школе всего " + classRoom + " классов ");
        int totalWhite = classRoom * whiteColor;
        int totalBroun = classRoom * brounColor;
        System.out.println(" В школе, где " + classRoom + " классов, нужно " + totalWhite + " банок белой краски и " + totalBroun + " банок коричневой краски ");

        // Задача № 6
        byte weightBanana = 80;
        byte weightMilk = 105;
        byte weightIce = 100;
        byte weightEgg = 70;
        int banana = 5 * weightBanana;
        int milk = 2 * weightMilk;
        int ice = 2 * weightIce;
        int egg = 4 * weightEgg;
        int totalWeight = banana + milk + ice + egg;
        System.out.println(" Общий вес завтрака спортсмена " + totalWeight + " грамм ");
        double gramm = 0.001;
        double totalKg = totalWeight * gramm;
        System.out.println(" Общий вес завтрака спортсмена " + totalKg + " кг ");

        // Задача № 7
        short gr = 1000;
        byte atletKg = 7;
        int atletGramm = atletKg * gr;
        short weight1 = 250;
        short weight2 = 500;
        int tDay1 = atletGramm / weight1;
        System.out.println(" В первом случае на похудение  спортсмена  уйдет " + tDay1 + " дней ");
        int tDay2 = atletGramm / weight2;
        System.out.println(" Во втором случае на похудение  спортсмена  уйдет " + tDay2 + " дней ");
        int average = (tDay1 + tDay2) /2;
        System.out.println(" В среднем на похудение  спортсмена  уйдет " + average + " день");

        // Задача № 8
        int nameMasha = 67760;
        int nameDenis = 83690;
        int nameKristina = 76230;
        double percent = 0.1;
        double salaryMasha = nameMasha + nameMasha * percent;
        double salaryDenis = nameDenis + nameDenis * percent;
        double salaryKristina = nameKristina + nameKristina * percent;
        double diffMasha = salaryMasha - nameMasha;
        System.out.println(" Маша теперь получает  " + salaryMasha + " рублей. Годовой доход вырос на " + diffMasha + " рублей ");
        double diffDenis = salaryDenis - nameDenis;
        System.out.println(" Денис теперь получает  " + salaryDenis + " рублей. Годовой доход вырос на " + diffDenis + " рублей ");
        double diffKristina = salaryKristina - nameKristina;
        System.out.println(" Кристина теперь получает  " + salaryKristina + " рублей. Годовой доход вырос на " + diffKristina + " рублей ");






    }
}