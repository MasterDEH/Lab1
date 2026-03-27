public enum SyrupType {
    COUGH("Для лечения кашля и бронхита"),
    ANTIPYRETIC("Для снижения температуры"),
    EXPECTORANT("Для улучшения отхождения мокроты"),
    VITAMIN("Витаминный комплекс в форме сиропа");
        
    private final String description;
    
    SyrupType(String description) {
        this.description = description;
    }
    public String getDescription() {
        return description;
    }
}
