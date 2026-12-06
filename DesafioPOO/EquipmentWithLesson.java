public class EquipmentWithLesson extends Equipment {
    
    private Lesson lesson;

    protected EquipmentWithLesson(int id) throws InvalidEquipmentException {
        super(id);
        this.lesson = new Lesson(this);
    }

    @Override
    public double getValue(int time) {
        return super.getValue(time) + lesson.getValue(time);
    }
}