class Warrior extends Character implements SpecialAbility{
    public Warrior(String name){
        super(name, 120, 15, 2, 15, 3, 2 );
    }
    @Override
    public void attack(Character target){
        double dmg = getAttackPower() + getStrength() * 1.5;
        System.out.println(getName() + " deals damage");
        target.takeDamage(dmg);
    }
    @Override
    public void useAbility(Character target){
        if(!canUseAbility()){
            System.out.println("The ability will be ready through " + getCurrentCooldown() + " turns");
        }
        System.out.println(getName() + " use ability taken damage decreased");
        defend(2);
        resetAbilityCooldown();
    }
}