
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public int[] getLastWeek() {
       return new int[] {0, 2, 5, 3, 7, 8, 4};
    }

    public int getToday() {
        return this.birdsPerDay[this.birdsPerDay.length - 1];
    }

    public void incrementTodaysCount() {
        this.birdsPerDay[this.birdsPerDay.length - 1] = this.birdsPerDay[this.birdsPerDay.length - 1] + 1;
    }

    public boolean hasDayWithoutBirds() {
        boolean hasDayWithoutBirds = false;
        int i = 0;
        while (!hasDayWithoutBirds && i < this.birdsPerDay.length) {
            if (this.birdsPerDay[i] == 0) {
                hasDayWithoutBirds = true;
                break;
            }
            i++;
        }
        return hasDayWithoutBirds;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int sum = 0;
        int nDays = numberOfDays;
        if (numberOfDays >= this.birdsPerDay.length) {
            nDays = this.birdsPerDay.length;
        }
        for (int i = 0; i < nDays; i++) {
            sum += this.birdsPerDay[i];
        }
        return sum;
    }

    public int getBusyDays() {
       int total = 0;
        for (int birdsPerDay: this.birdsPerDay) {
            if (birdsPerDay >= 5) {
                total++;
            }
        }
        return total;
    }
}
