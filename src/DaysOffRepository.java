import java.util.List;

public class DaysOffRepository {
    public List<DaysOff> findAll() {
        return List.of();
    }

    public void save(DaysOff daysOff) {
    }

    public void deleteByIndex(int index) {
    }

    public void update(int index, DaysOff daysOff) {
    }

    public DaysOff findByIndex(int index) {
        return null;
    }

    public class daysoffrepository {

        public void save(DaysOff daysOff) {
            System.out.println(
                    "Saved " + daysOff.getType() +
                            " for " + daysOff.getDays() + " days"
            );
        }
    }




}


