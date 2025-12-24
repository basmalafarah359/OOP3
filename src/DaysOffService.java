import java.util.List;

public class DaysOffService {

    public void requestDaysOff(DaysOff casual) {

    }

    public class daysoffservice {

        private DaysOffRepository repo;

        public daysoffservice() {
            repo = new DaysOffRepository();
        }

        public void create(DaysOff daysOff) {
            repo.save(daysOff);
        }

        public List<DaysOff> findAll() {
            return repo.findAll();
        }

        public void deleteByIndex(int index) {
            repo.deleteByIndex(index);
        }

        public void update(int index, DaysOff daysOff) {
            repo.update(index, daysOff);
        }

        public DaysOff findByIndex(int index) {
            return repo.findByIndex(index);
        }
    }









}



