public class EquipmentWithoutLesson extends Equipment {
    
    protected EquipmentWithoutLesson(int id) throws InvalidEquipmentException {
        super(id);
    }

    @Override
    public double getValue(int time) {
        return super.getValue(time);
    }
}