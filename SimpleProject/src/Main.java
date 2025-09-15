public class Main {
    public static void main(String[] args) {
        Gorilla gorilla = new Gorilla();
        Gibbon gibbon = new Gibbon();
        Marmoset marmoset = new Marmoset();

        System.out.println("Горилла начинает ловить бананы:");
        for (int i = 0; i < 5; i++)
            System.out.println((i + 1) + "-я попытка. " + gorilla.reac_gor());

        System.out.println(" ");

        System.out.println("Гиббон начинает ловить бананы:");
        for (int i = 0; i < 5; i++)
            System.out.println((i + 1) + "-я попытка. " + gibbon.reac_gib());

        System.out.println(" ");

        System.out.println("Мартышка начинает ловить бананы:");
        for (int i = 1; i < 6; i++)
            System.out.println(i + "-я попытка. " + marmoset.reac_mar());

        System.out.println(" ");

        if (gorilla.count == 1)
            System.out.println("ИТОГО: Горилла съела " + gorilla.count + " банан.");
        else if (gorilla.count == 5)
            System.out.println("ИТОГО: Горилла съела " + gorilla.count + " бананов.");
        else if (gorilla.count == 0)
            System.out.println("ИТОГО: Горилла так и не съела банан.");
        else
            System.out.println("ИТОГО: Горилла съела " + gorilla.count + " банана.");

        if (gibbon.count == 1)
            System.out.println("ИТОГО: Гиббон съел " + gibbon.count + " банан.");
        else if (gibbon.count == 5)
            System.out.println("ИТОГО: Гиббон съел " + gibbon.count + " бананов.");
        else if (gibbon.count == 0)
            System.out.println("ИТОГО: Гиббон так и не съел банан.");
        else
            System.out.println("ИТОГО: Гиббон съел " + gibbon.count + " банана.");

        if (marmoset.count == 1)
            System.out.println("ИТОГО: Мартышка съела " + marmoset.count + " банан.");
        else if (marmoset.count == 5)
            System.out.println("ИТОГО: Мартышка съела " + marmoset.count + " бананов.");
        else if (marmoset.count == 0)
            System.out.println("ИТОГО: Мартышка так и не съела банан.");
        else
            System.out.println("ИТОГО: Мартышка съела " + marmoset.count + " банана.");
    }
}