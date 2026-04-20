class Archer extends Character implements SpecialAbility{
    public Archer(String name) {
        super(name, 100, 20, 3, 5, 10, 2);
    }

    @Override
    public void attack(Character target) {
        double dmg = getAttackPower() + getAgility() * 1.5;
        System.out.println(getName() + " deals damage");
        target.takeDamage(dmg);
    }

    @Override
    public void useAbility(Character target) {
        if(!canUseAbility()){
            System.out.println("The ability will be ready through " + getCurrentCooldown() + " turns");
        }
        System.out.println(getName() + " use ability");
        target.takeDamage(getAttackPower()*2);
        resetAbilityCooldown();
    }
}