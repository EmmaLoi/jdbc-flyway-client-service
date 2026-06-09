public class LongestProject {
    private final int name;
    private final int monthCount;

    public LongestProject(int name, int monthCount) {
        this.name = name;
        this.monthCount = monthCount;
    }

    public int getName() {
        return name;
    }

    public int getMonthCount() {
        return monthCount;
    }

    @Override
    public String toString() {
        return "LongestProject{" +
                "name=" + name +
                ", monthCount=" + monthCount +
                '}';
    }
}