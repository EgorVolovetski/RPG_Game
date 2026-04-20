import java.util.Random;
abstract class Character {
    private String name;
    private double health;
    private double baseAttackPower;
    private boolean defending = false;
    private int defendingTurns = 0;
    private Random random = new Random();
    private int abilityCooldown;
    private int currentCooldown = 0;
    private double maxHealth;

    protected int strength;
    protected int intelligence;
    protected int agility;

    protected Equipment weapon;
    protected Equipment armor;
    protected Equipment accessory;

    public Character(String name, int health, int baseAttackPower, int intelligence, int strength, int agility, int abilityCooldown) {
        this.name = name;
        this.health = health;
        this.baseAttackPower = baseAttackPower;
        this.maxHealth = health;
        this.intelligence = intelligence;
        this.strength = strength;
        this.agility = agility;
        this.abilityCooldown = abilityCooldown;
    }

    public abstract void attack(Character target);

    public void takeDamage(double damage) {
        double dodgeChance = 0.05 + (agility * 0.02);
        if (random.nextDouble() < dodgeChance) {
            System.out.println(name + " ухиляється від атаки!");
            return;
        }
        if (defendingTurns > 0) {
            damage /= 2;
            defendingTurns--;
            defending = false;
        }
        double reduction = strength * 0.5;
        double finalDamage = damage - reduction;
        if (finalDamage < 0) finalDamage=0;
        health -= finalDamage;
        if (health < 0) health = 0;
        System.out.println("take " + finalDamage + " damage." + "Current hp is: " + health);
    }

    public void increaseHealth(double value) {
        if (health <= 0) {
            System.out.println(name + " Already dead");
            return;
        }

        double oldHealth = health;
        health = Math.min(health + value, maxHealth);
        System.out.println(name + " recover " + (health - oldHealth) + " HP " + health + "/" + maxHealth);
    }

    public void defend(int turns) {
        defendingTurns = turns;
        System.out.println(name + " defending for  " + turns + " turns");
    }

    public void setDefending(boolean defending) {
        this.defending = defending;
    }

    public boolean isDefending() {
        return defending;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public String getName() {
        return name;
    }

    public double getHealth() {
        return health;
    }

    public int getIntelligence(){return intelligence;}

    public int getStrength(){return strength;}

    public int getAgility(){return agility;}

    protected double getAttackPower() {
        return baseAttackPower + random.nextInt(5) - 2;
    }

    public int getAbilityCooldown() {
        return abilityCooldown;
    }

    public int getCurrentCooldown() {
        return currentCooldown;
    }

    public void setAbilityCooldown(int abilityCooldown) {
        this.abilityCooldown = abilityCooldown;
    }

    public void resetAbilityCooldown() {
        this.currentCooldown = abilityCooldown;
    }

    public void decreaseAbilityCooldown() {
        if (currentCooldown > 0) currentCooldown--;
    }

    public boolean canUseAbility() {
        return currentCooldown == 0;
    }

    public void equip(Equipment item) {
        switch (item.getType()) {
            case WEAPON -> this.weapon = item;
            case ARMOR -> this.armor = item;
            case ACCESSORY -> this.accessory = item;
        }
        strength += item.getBonusStr();
        intelligence += item.getBonusInt();
        agility += item.getBonusAgl();

        System.out.println(name + " equip " + item.getName() + " (+" +
                item.getBonusStr() + " STR, +" + item.getBonusInt() +
                " INT, +" + item.getBonusAgl() + " AGL)");
    }
    protected double calculateAttackPower() {
        int weaponBonus = (weapon != null) ? weapon.getAttackBonus() : 0;
        return baseAttackPower + strength / 2 + weaponBonus;
    }

    protected double calculateMagicPower() {
        int weaponBonus = (weapon != null) ? weapon.getAttackBonus() : 0;
        return baseAttackPower + intelligence / 2 + weaponBonus;
    }
}
