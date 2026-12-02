public class Theatre {
    public static void main(String[] args) {
        Actor ivanov = new Actor("Иван", "Иванов", Gender.MALE, 182);
        Actor petrova = new Actor("Анна", "Петрова", Gender.FEMALE, 168);
        Actor sidorov = new Actor("Пётр", "Сидоров", Gender.MALE, 175);

        Director smirnov = new Director("Сергей", "Смирнов", Gender.MALE, 12);
        Director orlova = new Director("Мария", "Орлова", Gender.FEMALE, 7);

        Person musicAuthor = new Person("Пётр", "Чайковский", Gender.MALE);
        Person choreographer = new Person("Мариус", "Петипа", Gender.MALE);

        Show show = new Show("Ревизор", 150, smirnov);
        Opera opera = new Opera("Евгений Онегин", 180, orlova, musicAuthor,
                "Онегин приезжает в деревню и знакомится с Татьяной.", 40);
        Ballet ballet = new Ballet("Лебединое озеро", 140, smirnov, musicAuthor,
                "Принц Зигфрид встречает на озере заколдованную девушку Одетту.", choreographer);

        show.addActor(ivanov);
        show.addActor(petrova);
        show.addActor(ivanov);

        opera.addActor(petrova);
        opera.addActor(sidorov);

        ballet.addActor(sidorov);
        ballet.addActor(ivanov);

        show.printDirector();
        opera.printDirector();
        ballet.printDirector();
        System.out.println();

        show.printActors();
        System.out.println();
        opera.printActors();
        System.out.println();
        ballet.printActors();
        System.out.println();

        show.replaceActor(sidorov, "Петрова");
        show.printActors();
        System.out.println();

        opera.replaceActor(ivanov, "Кузнецов");
        System.out.println();

        opera.printLibretto();
        System.out.println();
        ballet.printLibretto();
    }
}
