class Mage extends Character implements SpecialAbility{
    public Mage(String name) {
        super(name, 80, 3, 15, 2, 5, 2);
    }

    @Override
    public void attack(Character target) {
        double dmg = getAttackPower() + getIntelligence() * 1.2;
        System.out.println(getName() + " deals damage");
        target.takeDamage(dmg);
    }

    @Override
    public void useAbility(Character target) {
        if(!canUseAbility()){
            System.out.println("The ability will be ready through " + getCurrentCooldown() + " turns");
            return;
        }
        double healAmount = 25 + getIntelligence() * 1.5;
        System.out.println(getName() + " use ability");
        increaseHealth(healAmount);
        resetAbilityCooldown();
    }
}