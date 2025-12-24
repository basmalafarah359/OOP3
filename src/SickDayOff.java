public class SickDayOff {
    public SickDayOff(int i) {
    }

    public class sickdayoff extends DaysOff {

        public sickdayoff(int days) {
            super(days);
        }
        public String getType() {
            return "Sick Day Off";
        }
    }





}
