void main() {

    Student student = new Student();

    student.setName(IO.readln("نام دانشجو: "));

    for (int i = 0; i < 5; i++) {

        int score = Integer.parseInt(
                IO.readln("نمره درس " + (i + 1) + ": ")
        );

        while (score < 0 || score > 20) {
            score = Integer.parseInt(
                    IO.readln("❌ نمره نامعتبر! (0 تا 20): ")
            );
        }

        student.setScore(i, score);
    }

    student.calculateStats();

    System.out.println("نام دانشجو: " + student.getName());
    System.out.println("میانگین: " + student.getAverage());
    System.out.println("کمترین نمره: " + student.getMinScore());
    System.out.println("بیشترین نمره: " + student.getMaxScore());

    if (student.isPassed())
        System.out.println("وضعیت: ✅ قبول");
    else
        System.out.println("وضعیت: ❌ مردود");
}
