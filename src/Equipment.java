public class Equipment {
    private String name;
    private EquipmentType type;
    private int bonusStr;
    private int bonusInt;
    private int bonusAgl;
    private int attackBonus;

    public Equipment(String name, EquipmentType type, int str, int intel, int agl, int attackBonus) {
        this.name = name;
        this.type = type;
        this.bonusStr = str;
        this.bonusInt = intel;
        this.bonusAgl = agl;
        this.attackBonus = attackBonus;
    }

    public String getName() { return name; }
    public EquipmentType getType() { return type; }
    public int getBonusStr() { return bonusStr; }
    public int getBonusInt() { return bonusInt; }
    public int getBonusAgl() { return bonusAgl; }
    public int getAttackBonus() { return attackBonus; }
}
