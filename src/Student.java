
class Student {

    private String name;
    private int[] scores = new int[5];
    private double average;
    private int minScore;
    private int maxScore;

    // نام دانشجو
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    //  نمرات
    public void setScore(int index, int score) {
        scores[index] = score;
    }

    public int getScore(int index) {
        return scores[index];
    }

    // محاسبه میانگین و کمترین و بیشترین
    public void calculateStats() {

        int sum = scores[0];
        minScore = scores[0];
        maxScore = scores[0];

        for (int i = 1; i < scores.length; i++) {
            sum += scores[i];

            if (scores[i] < minScore)
                minScore = scores[i];

            if (scores[i] > maxScore)
                maxScore = scores[i];
        }

        average = sum / 5.0;
    }

    public double getAverage() {
        return average;
    }

    public int getMinScore() {
        return minScore;
    }

    public int getMaxScore() {
        return maxScore;
    }

    public boolean isPassed() {
        return average >= 10;
    }
}

