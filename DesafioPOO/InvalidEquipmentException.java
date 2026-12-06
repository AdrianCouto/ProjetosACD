public class InvalidEquipmentException extends RuntimeException {

    private int id;
    private String _class;

    public InvalidEquipmentException(int id, String _class) {
        this.id = id;
        this._class = _class;
        super("Invalid equipment ID: " + id + " for class: " + _class);
        
    }

    public int getId() {
        return id;
    }

    public String get_class() {
        return _class;
    }
}
