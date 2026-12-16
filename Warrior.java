public class Warrior extends Character {

    private int rage;
    private final int MAX_RAGE = 6;

    public Warrior(String name) {
        super(name, 150, 25, 20, 10);
        rage = 0;
    }

    public int getRage() {
        return rage;
    }

    public void gainRage(int amount) {
        rage = Math.min(MAX_RAGE, rage + amount);
    }

    // Each rage stack increases attack by 10%
    @Override
    public int getAttack() {
        double multiplier = 1.0 + (rage * 0.1);

        return (int) Math.round(
                super.getAttack() * multiplier);
    }

    // Gain one rage stack per basic attack
    @Override
    public void basicAttack(Character target) {
        if (isAlive() && target.isAlive()) {
            super.basicAttack(target);
            gainRage(1);
        }
    }

    @Override
    public String getCharacterClass() {
        return "Warrior";
    }

    @Override
    public void specialAbility(Character target) {

        if (!canUseSpecialAbility()) {
            System.out.println("Special ability unavailable!");
        }
        else if (rage < 3) {
            System.out.println("Not enough rage!");
        }
        else {
            System.out.println(getName()
                    + " uses Power Strike!");

            target.takeDamage(getAttack() * 2);

            rage -= 3;

            startCooldown();
        }
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nRage: " + rage + "/" + MAX_RAGE
                + "\nAttack Buff: " + (rage * 10) + "%";
    }
}