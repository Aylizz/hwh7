public class Main {
    public static void main(String[] args) {
        Hero[] heroes = new Hero[3];
        heroes[0] = new Warrior(300, 50, "CRITICAL DAMAGE");
        heroes[1] = new Magic(250, 40, "FIRE BLAST");
        heroes[2] = new Medic(200, 10, "HEAL", 50);

        for (Hero hero : heroes) {
            hero.applySuperAbility();

            
            if (hero instanceof Medic) {
                Medic medic = (Medic) hero;
                medic.increaseExperience();
                System.out.println("Новый уровень лечения медика: " + medic.getHealPoints());
            }
        }
    }
}

