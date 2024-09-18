import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.TreeMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<Zodiac_Sign> zodiacSigns;
        LocalDate usersBirthday;
        Zodiac_Sign sign;
        String nameSign;
        String flag;

        Scanner scan = new Scanner(System.in);

        // Создание динамического массива, содержащего 12 знаков зодиака
        zodiacSigns = createArray();

        // Считывание даты дня рождения пользователя с консоли
        try {
            usersBirthday = readDate();
        } catch (java.util.InputMismatchException exception1) {
            System.out.println("Введены не целые числа!");
            return;
        } catch (java.time.DateTimeException exception3) {
            System.out.println("Не существует даты, введеной пользователей!");
            return;
        } catch (IncorrectDateException exception2) {
            System.out.println(exception2.getMessage());
            return;
        }

        // Получим знак зодиака по дате
        sign = getSign(usersBirthday, zodiacSigns);
        if (sign == null)
        {
            System.out.println("Не удалось найти знак зодиака по дате!");
            return;
        }

        // Записываем информацию о знаке зодиака (и 3-х подходящих) в файл
        try {
            String fileName = "UserSign_" + sign.getName() + ".txt";
            FileWriter fileWriter = new FileWriter(fileName);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            // Выводим информацию о знаке зодиака
            bufferedWriter.write(String.format("%60s\n\n", "Знак зодиака " + sign.getName()));
            bufferedWriter.write(sign.toString());

            // Выводим информацию о 3-х подходящих знаках зодиака
            bufferedWriter.write(getSuitableStr(sign, zodiacSigns));

            bufferedWriter.close();
            fileWriter.close();
        } catch (java.io.IOException exception) {
            System.out.print("Не удалось записать информацию в файл!");
            return;
        }

        // Ввод пользователем знака зодиака
        System.out.print("\nВведите 1, если хотите узнать информацию" +
                " о каком-либо знаке зодиака, иначе любой другой символ: ");
        flag = scan.nextLine();
        // Пользователь решил ввести знак зодиака
        if (flag.equals("1")) {
            System.out.print("\nВведите знак зодиака с большой буквы: ");
            nameSign = scan.next();

            // Поиск позиции знака зодиака
            int tmp_pos = getPosZodiacSign(nameSign, zodiacSigns);
            if (tmp_pos == -1) {
                System.out.println("Не найдено знака зодиака " + nameSign);
                return;
            }

            // Получаем знак по позиции
            Zodiac_Sign tmp_sign = zodiacSigns.get(tmp_pos);

            // Записываем информацию об интересующем пользователя
            // знаке в файл
            try {
                String fileName = nameSign + ".txt";

                FileWriter fileWriter = new FileWriter(fileName);
                BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

                bufferedWriter.write(String.format("%60s\n\n", "Знак зодиака " + nameSign));
                bufferedWriter.write(tmp_sign.toString());

                bufferedWriter.close();
                fileWriter.close();

            } catch (java.io.IOException exception) {
                System.out.println("Не удалось записать информацию в файл!");
                return;
            }

        }
        // Пользователь отказался от ввода знака ==>
        // записываем информацию о каждом из них в файлы
        else
        {
            String fileName;

            for (Zodiac_Sign zSign : zodiacSigns)
            {
                fileName = zSign.getName() + ".txt";
                try {
                    FileWriter fileWriter = new FileWriter(fileName);
                    BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

                    bufferedWriter.write(String.format("%60s\n\n", "Знак зодиака " + zSign.getName()));
                    bufferedWriter.write(zSign.toString());

                    bufferedWriter.close();
                    fileWriter.close();

                } catch (java.io.IOException exception) {
                    System.out.println("Не удалось записать информацию в файл" +
                            " для знака:" + zSign.getName());
                }
            }
        }


        // Вывод информации о следующих трех подходящих и трех
        // неподходящих знаках зодиака
        try {
            String fileName = "UserSign_" + sign.getName() + "_next.txt";
            FileWriter fileWriter = new FileWriter(fileName);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write("Дополнительная информация для знака зодиака: " +
                    sign.getName() + "\n\n");
            // Выводим информацию о следующих 3-х подходящих знаках зодиака
            bufferedWriter.write(getSuitableNextStr(sign, zodiacSigns));
            // Выводим информацию о 3-х неподходящих знаках зодиака
            bufferedWriter.write(getUnsuitableStr(sign, zodiacSigns));

            bufferedWriter.close();
            fileWriter.close();
        } catch (java.io.IOException exception) {
            System.out.print("Не удалось записать информацию в файл!");
            return;
        }
    }


    // Реализует создание массива 12 знаков зодиака
    static ArrayList<Zodiac_Sign> createArray() {

        ArrayList<Zodiac_Sign> zodiac_signs = new ArrayList<>();

        // Создание знака зодиака овен
        Zodiac_Sign aries = new Zodiac_Sign("Овен");
        aries.setDescription("""
                Овен - импульсивный и независимый. Смел, уверен в себе и
                энергичен, проявляет невероятное упорство в достижении
                целей и колоссальное трудолюбие. Острый ум и сильная
                воля делают этот знак одним из самых ярких, однако
                ладить с Овнами весьма непросто.""");
        aries.setDateBegin(LocalDate.of(2026, 3, 21));
        aries.setDateEnd(LocalDate.of(2026, 4, 19));
        TreeMap<String, Integer> compatibilityTableAries = new TreeMap<>();
        compatibilityTableAries.put("Овен", 91);
        compatibilityTableAries.put("Телец", 81);
        compatibilityTableAries.put("Близнецы", 72);
        compatibilityTableAries.put("Рак", 81);
        compatibilityTableAries.put("Лев", 97);
        compatibilityTableAries.put("Дева", 84);
        compatibilityTableAries.put("Весы", 83);
        compatibilityTableAries.put("Скорпион", 76);
        compatibilityTableAries.put("Стрелец", 92);
        compatibilityTableAries.put("Козерог", 82);
        compatibilityTableAries.put("Водолей", 82);
        compatibilityTableAries.put("Рыбы", 87);
        aries.setCompatibilityTable(compatibilityTableAries);
        zodiac_signs.add(aries);

        // Создание знака зодиака телец
        Zodiac_Sign taurus = new Zodiac_Sign("Телец", """
                Телец – талантливый и трудолюбивый. Этот знак отличает
                постоянство и стремление к комфорту, а также запасливость,
                расчетливость и практичность. Тельцы настоящие коллекционеры,
                причем не только материальных ценностей, но и жизненного опыта.""");
        taurus.setDateBegin(LocalDate.of(2026, 4, 20));
        taurus.setDateEnd(LocalDate.of(2026, 5, 20));
        TreeMap<String, Integer> compatibilityTableTaurus = new TreeMap<>();
        compatibilityTableTaurus.put("Овен", 72);
        compatibilityTableTaurus.put("Телец", 87);
        compatibilityTableTaurus.put("Близнецы", 73);
        compatibilityTableTaurus.put("Рак", 83);
        compatibilityTableTaurus.put("Лев", 88);
        compatibilityTableTaurus.put("Дева", 92);
        compatibilityTableTaurus.put("Весы", 92);
        compatibilityTableTaurus.put("Скорпион", 98);
        compatibilityTableTaurus.put("Стрелец", 81);
        compatibilityTableTaurus.put("Козерог", 89);
        compatibilityTableTaurus.put("Водолей", 83);
        compatibilityTableTaurus.put("Рыбы", 91);
        taurus.setCompatibilityTable(compatibilityTableTaurus);
        zodiac_signs.add(taurus);

        // Создание знака зодиака близнецы
        Zodiac_Sign twins;
        TreeMap<String, Integer> compatibilityTableTwins = new TreeMap<>();
        compatibilityTableTwins.put("Овен", 83);
        compatibilityTableTwins.put("Телец", 73);
        compatibilityTableTwins.put("Близнецы", 84);
        compatibilityTableTwins.put("Рак", 67);
        compatibilityTableTwins.put("Лев", 81);
        compatibilityTableTwins.put("Дева", 93);
        compatibilityTableTwins.put("Весы", 89);
        compatibilityTableTwins.put("Скорпион", 93);
        compatibilityTableTwins.put("Стрелец", 98);
        compatibilityTableTwins.put("Козерог", 82);
        compatibilityTableTwins.put("Водолей", 93);
        compatibilityTableTwins.put("Рыбы", 82);
        twins = new Zodiac_Sign("Близнецы", """
                Близнецы – любознательны и контактны. Могут обрабатывать огромное
                количество информации, постоянно пополняя копилку своих знаний.
                Имеют развитый интеллект, нестандартное мышление и огромное
                количество друзей и знакомых.""", compatibilityTableTwins);
        twins.setDateBegin(LocalDate.of(2026, 5, 21));
        twins.setDateEnd(LocalDate.of(2026, 6, 21));
        zodiac_signs.add(twins);

        // Создание знака зодиака рак
        Zodiac_Sign cancer;
        TreeMap<String, Integer> compatibilityTableCancer = new TreeMap<>();
        compatibilityTableCancer.put("Овен", 91);
        compatibilityTableCancer.put("Телец", 93);
        compatibilityTableCancer.put("Близнецы", 77);
        compatibilityTableCancer.put("Рак", 83);
        compatibilityTableCancer.put("Лев", 82);
        compatibilityTableCancer.put("Дева", 84);
        compatibilityTableCancer.put("Весы", 94);
        compatibilityTableCancer.put("Скорпион", 91);
        compatibilityTableCancer.put("Стрелец", 82);
        compatibilityTableCancer.put("Козерог", 96);
        compatibilityTableCancer.put("Водолей", 84);
        compatibilityTableCancer.put("Рыбы", 90);
        cancer = new Zodiac_Sign("Рак", """
                Рак – чувствительный и проницательный. Эмоциональное состояние
                этого знака напрямую зависит от взаимоотношений с окружающими
                людьми и часто меняется. Смена настроений приводит к тому,
                что Раки переходят от активной деятельности к пассивному
                состоянию. Однако отличная интуиция и внимание к мелочам
                помогают им выйти из самых сложных ситуаций.""", compatibilityTableCancer, LocalDate.of(2026, 6, 22));
        cancer.setDateEnd(LocalDate.of(2026, 7, 22));
        zodiac_signs.add(cancer);

        // Создание знака зодиака лев
        Zodiac_Sign lion;
        TreeMap<String, Integer> compatibilityTableLion = new TreeMap<>();
        compatibilityTableLion.put("Овен", 99);
        compatibilityTableLion.put("Телец", 91);
        compatibilityTableLion.put("Близнецы", 68);
        compatibilityTableLion.put("Рак", 71);
        compatibilityTableLion.put("Лев", 87);
        compatibilityTableLion.put("Дева", 86);
        compatibilityTableLion.put("Весы", 79);
        compatibilityTableLion.put("Скорпион", 98);
        compatibilityTableLion.put("Стрелец", 90);
        compatibilityTableLion.put("Козерог", 76);
        compatibilityTableLion.put("Водолей", 97);
        compatibilityTableLion.put("Рыбы", 83);
        lion = new Zodiac_Sign("Лев", """
                Лев – харизматичный и притягательный. Он открыт, дружелюбен
                и силен, может с легкостью повести за собой людей, поэтому
                имеет много друзей и почитателей. От своего окружения требует
                безоговорочного подчинения и преданности, очень ценит крепкую
                дружбу и всегда готов прийти на помощь.""", compatibilityTableLion, LocalDate.of(2026, 7, 23), LocalDate.of(2026, 8, 22));
        zodiac_signs.add(lion);

        // Создание знака зодиака дева
        Zodiac_Sign virgin = new Zodiac_Sign("Дева");
        TreeMap<String, Integer> compatibilityTableVirgin = new TreeMap<>();
        virgin.setDescription("""
                Дева – чувственная и ранимая. Дева отлично приспосабливается
                к обстоятельствам, обладает безграничным терпением и
                поразительной работоспособностью. Аккуратные и педантичные
                Девы выполняют любое дело неторопливо и основательно,
                предъявляя высокие требования к себе и окружающим.""");
        virgin.setDateBegin(LocalDate.of(2026, 8, 23));
        virgin.setDateEnd(LocalDate.of(2026, 9, 22));
        compatibilityTableVirgin.put("Овен", 71);
        compatibilityTableVirgin.put("Телец", 69);
        compatibilityTableVirgin.put("Близнецы", 75);
        compatibilityTableVirgin.put("Рак", 81);
        compatibilityTableVirgin.put("Лев", 73);
        compatibilityTableVirgin.put("Дева", 75);
        compatibilityTableVirgin.put("Весы", 74);
        compatibilityTableVirgin.put("Скорпион", 98);
        compatibilityTableVirgin.put("Стрелец", 72);
        compatibilityTableVirgin.put("Козерог", 61);
        compatibilityTableVirgin.put("Водолей", 72);
        compatibilityTableVirgin.put("Рыбы", 67);
        virgin.setCompatibilityTable(compatibilityTableVirgin);
        zodiac_signs.add(virgin);

        // Создание знака зодиака весы
        Zodiac_Sign scales = new Zodiac_Sign("Весы");
        TreeMap<String, Integer> compatibilityTableScales = new TreeMap<>();
        scales.setDescription("""
                Весы – уравновешены и дипломатичны. Редко проявляют эмоции,
                оставляя все переживания внутри, и стараются поддерживать
                со всеми хорошие отношения. Они влюбчивы и эстетичны,
                тонко чувствуют красоту окружающего мира, нетерпимы
                к грубости и дурному вкусу.""");
        compatibilityTableScales.put("Овен", 82);
        compatibilityTableScales.put("Телец", 93);
        compatibilityTableScales.put("Близнецы", 93);
        compatibilityTableScales.put("Рак", 78);
        compatibilityTableScales.put("Лев", 89);
        compatibilityTableScales.put("Дева", 85);
        compatibilityTableScales.put("Весы", 91);
        compatibilityTableScales.put("Скорпион", 64);
        compatibilityTableScales.put("Стрелец", 88);
        compatibilityTableScales.put("Козерог", 92);
        compatibilityTableScales.put("Водолей", 96);
        compatibilityTableScales.put("Рыбы", 81);
        scales.setCompatibilityTable(compatibilityTableScales);
        scales.setDateBegin(LocalDate.of(2026, 9, 23));
        scales.setDateEnd(LocalDate.of(2026, 10, 23));
        zodiac_signs.add(scales);

        // Создание знака зодиака скорпион (конструктор по умолчанию)
        Zodiac_Sign scorpio = new Zodiac_Sign();
        zodiac_signs.add(scorpio);

        // Создание знака зодиака стрелец
        Zodiac_Sign sagittarius = new Zodiac_Sign("Стрелец");
        TreeMap<String, Integer> compatibilityTableSagittarius = new TreeMap<>();
        sagittarius.setDescription("""
                Стрелец - мечтательный и бесстрашный. Стрелец - путешественник
                и первооткрыватель, он отличается любознательностью и жаждой
                знаний, однако порой вспыльчив и чересчур.""");
        compatibilityTableSagittarius.put("Овен", 84);
        compatibilityTableSagittarius.put("Телец", 72);
        compatibilityTableSagittarius.put("Близнецы", 100);
        compatibilityTableSagittarius.put("Рак", 71);
        compatibilityTableSagittarius.put("Лев", 100);
        compatibilityTableSagittarius.put("Дева", 82);
        compatibilityTableSagittarius.put("Весы", 92);
        compatibilityTableSagittarius.put("Скорпион", 100);
        compatibilityTableSagittarius.put("Стрелец", 100);
        compatibilityTableSagittarius.put("Козерог", 79);
        compatibilityTableSagittarius.put("Водолей", 100);
        compatibilityTableSagittarius.put("Рыбы", 71);
        sagittarius.setDateBegin(LocalDate.of(2026, 11, 23));
        sagittarius.setDateEnd(LocalDate.of(2026, 12, 21));
        sagittarius.setCompatibilityTable(compatibilityTableSagittarius);
        zodiac_signs.add(sagittarius);

        // Создание знака зодиака козерог
        Zodiac_Sign capricorn = new Zodiac_Sign("Козерог");
        TreeMap<String, Integer> compatibilityTableCapricorn = new TreeMap<>();
        capricorn.setDescription("""
                Козерог – надежный и прагматичный. Организаторские способности
                Козерогов, а также умение планировать возносят их на самый
                верх социальной пирамиды. Талантливые руководители и
                прирожденные лидеры, Козероги все держат под контролем и могут
                справиться с любой ситуацией.""");
        compatibilityTableCapricorn.put("Овен", 82);
        compatibilityTableCapricorn.put("Телец", 86);
        compatibilityTableCapricorn.put("Близнецы", 71);
        compatibilityTableCapricorn.put("Рак", 82);
        compatibilityTableCapricorn.put("Лев", 83);
        compatibilityTableCapricorn.put("Дева", 85);
        compatibilityTableCapricorn.put("Весы", 81);
        compatibilityTableCapricorn.put("Скорпион", 100);
        compatibilityTableCapricorn.put("Стрелец", 93);
        compatibilityTableCapricorn.put("Козерог", 84);
        compatibilityTableCapricorn.put("Водолей", 82);
        compatibilityTableCapricorn.put("Рыбы", 67);
        capricorn.setDateBegin(LocalDate.of(2026, 12, 22));
        // месяц меньше ==> устанавливаем след. год для корректного сравнения
        capricorn.setDateEnd(LocalDate.of(2027, 1, 20));
        capricorn.setCompatibilityTable(compatibilityTableCapricorn);
        zodiac_signs.add(capricorn);

        // Создание знака зодиака водолей
        Zodiac_Sign aquarius = new Zodiac_Sign("Водолей");
        TreeMap<String, Integer> compatibilityTableAquarius = new TreeMap<>();
        aquarius.setDescription("""
                Водолей – свободолюбивый и эксцентричный. Всегда настаивает
                на своей правоте и имеет обо всем свое суждение. Необычный
                и независимый Водолей всегда идет по своему пути, не обращая
                внимания на установленные в обществе правила. Бунтарский
                характер этого знака уравновешивается обостренным чувством
                справедливости и безграничной честностью.""");
        compatibilityTableAquarius.put("Овен", 100);
        compatibilityTableAquarius.put("Телец", 82);
        compatibilityTableAquarius.put("Близнецы", 93);
        compatibilityTableAquarius.put("Рак", 66);
        compatibilityTableAquarius.put("Лев", 92);
        compatibilityTableAquarius.put("Дева", 67);
        compatibilityTableAquarius.put("Весы", 100);
        compatibilityTableAquarius.put("Скорпион", 89);
        compatibilityTableAquarius.put("Стрелец", 100);
        compatibilityTableAquarius.put("Козерог", 92);
        compatibilityTableAquarius.put("Водолей", 77);
        compatibilityTableAquarius.put("Рыбы", 100);
        aquarius.setDateBegin(LocalDate.of(2026, 1, 21));
        aquarius.setDateEnd(LocalDate.of(2026, 2, 18));
        aquarius.setCompatibilityTable(compatibilityTableAquarius);
        zodiac_signs.add(aquarius);

        // Создание знака зодиака рыбы
        Zodiac_Sign fish = new Zodiac_Sign("Рыбы");
        TreeMap<String, Integer> compatibilityTableFish = new TreeMap<>();
        fish.setDescription("""
                Рыбы – изменчивые и непрактичные. Хорошо развитое воображение
                и богатый внутренний мир часто уводят Рыб в страну грез.
                Фантазии и мечты настолько заполняют жизнь, что порой этому
                знаку очень трудно адаптироваться к реальному миру. Рыбы
                умеют сочувствовать и сопереживать, они всегда утешат в
                трудную минуту и помогут нуждающимся.""");
        compatibilityTableFish.put("Овен", 85);
        compatibilityTableFish.put("Телец", 82);
        compatibilityTableFish.put("Близнецы", 81);
        compatibilityTableFish.put("Рак", 83);
        compatibilityTableFish.put("Лев", 95);
        compatibilityTableFish.put("Дева", 100);
        compatibilityTableFish.put("Весы", 100);
        compatibilityTableFish.put("Скорпион", 100);
        compatibilityTableFish.put("Стрелец", 74);
        compatibilityTableFish.put("Козерог", 93);
        compatibilityTableFish.put("Водолей", 93);
        compatibilityTableFish.put("Рыбы", 100);
        fish.setCompatibilityTable(compatibilityTableFish);
        fish.setDateBegin(LocalDate.of(2026, 2, 19));
        fish.setDateEnd(LocalDate.of(2026, 3, 20));
        zodiac_signs.add(fish);

        // Возвращает массив 12 знаков зодиака
        return zodiac_signs;
    }


    // Реализует считывание даты дня рождения с консоли
    static LocalDate readDate() throws IncorrectDateException {
        LocalDate birthday;
        int day, month;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите день рождения (число от 1 до 31): ");
        day = scanner.nextInt();
        if (!(day >= 1 && day <= 31)) {
            throw new IncorrectDateException("Введен некорректный день!");
        }

        System.out.print("Введите месяц рождения (число от 1 до 12): ");
        month = scanner.nextInt();
        if (!(month >= 1 && month <= 12)) {
            throw new IncorrectDateException("Введен некорректный месяц!");
        }

        /*
            Возможен один крайний случай. Если год рождения пользователя
            невисокосный, и день рождения его 29 февраля. В таком
            случае устанавливаем дату дня рождения на 28 февраля.
            Поскольку в любом случае его знак зодиака рыбы, и эта
            дата не является крайней (нет необходимости учитывать +- 3 дня)
         */
        if (day == 29 && month == 2) {
            day = 28;
        }

        /* Поскольку год рождения не имеет значения, устанавливаем
           удобный для нас год. Я выбрала 2026, поскольку он является
           невисокосным, а также год до него (2025) и после (2027)
           также являются невисокосными, из-за чего не последует
           возможных ошибок при добавлении и вычитании 3-х дней,
           так как нет необходимости учитывать "лишний" день
           в феврале
        */
        birthday = LocalDate.of(2026, month, day);

        /*
            Крайний случай, если месяц январь и число до 20, то
            устанавливаем 2027 год, для корректного сравнения со
            знаком зодиака козерог (там 2027)
         */
        if (month == 1 && (day <= 20) )
        {
            birthday = LocalDate.of(2027, month, day);
        }


        return birthday;
    }

    // Возвращает позицию [0, 11] знака зодиака в массиве по дате
    static int getPosZodiacSign(LocalDate date, ArrayList<Zodiac_Sign> signs) {
        int pos = -1;
        LocalDate dateBegin, dateEnd; // даты для соотв. знака зодиака

        for (int i = 0; i < 12; ++i) {
            dateBegin = signs.get(i).getDateBegin();
            dateEnd = signs.get(i).getDateEnd();
            // Дата принадлежит диапазону [dateBegin, dateEnd] ==>
            // сохраняем имя знака зодиака
            if ((date.isAfter(dateBegin) || date.equals(dateBegin))
                    && (date.isBefore(dateEnd) || date.equals(dateEnd))) {
                pos = i;
                break;
            }
        }

        return pos;
    }


    /*
        Возвращает массив, содержащий два знака зодиака в случае,
        если дата попадает на границу двух, то есть дата
        принадлежит промежутку (три дня до левой границы,
        три дня после левой границы)

        В случае, если дата не попадает на границу двух,
        вернется один знак зодиака, соответствующий дате
     */
    static ArrayList<Zodiac_Sign> getSigns(LocalDate date,
                                          ArrayList<Zodiac_Sign> signs) {
        ArrayList<Zodiac_Sign> zSigns = new ArrayList<>();
        int pos;
        LocalDate dateFirst, dateSecond, tmpLeft, tmpRight;

        // Найдем позицию з.з, соответствующего дате
        pos = getPosZodiacSign(date, signs);

        // Добавим его к массиву знаков
        zSigns.add(signs.get(pos));

        /*  Случай 1: вычитаем из текущей даты три дня
            В случае, если она будет лежать в границе
            дат какого-либо другого знака зодиака
            ==> добавляем к массиву
        */
        dateFirst = date;
        dateFirst = dateFirst.minusDays(3);
        // Крайний случай, если год уменьшился
        if (dateFirst.getYear() == 2025) {
            dateFirst = LocalDate.of(2026, dateFirst.getMonth(),
                    dateFirst.getDayOfMonth());
        }

        // Крайний случай, если месяц январь, то год нужно увеличить на 1
        // Это необходимо при сравнении на промежуток дат козерога (там 2027)
        // для корректного сравнения их дат
        if (dateFirst.getMonth().toString().equals("JANUARY"))
        {
            dateFirst = LocalDate.of(2027, dateFirst.getMonth(),
                    dateFirst.getDayOfMonth());
        }
        for (Zodiac_Sign sign : signs) {
            tmpLeft = sign.getDateBegin();
            tmpRight = sign.getDateEnd();
            if (((dateFirst.isAfter(tmpLeft) || dateFirst.equals(tmpLeft))
                    && (dateFirst.isBefore(tmpRight)
                    || dateFirst.equals(tmpRight)))
                    && (!(sign.getName().equals(zSigns.getFirst().getName())))) {
                zSigns.add(sign);
                break;
            }
        }

        // Найдены знаки дня крайних дат
        // ==> возвращаем результат
        if (zSigns.size() == 2) {
            return zSigns;
        }

        /*
            Случай 2: добавляем к правой границе 3 дня.
            В случае, если она будет лежать в границе дат
            какого-либо другого знака зодиака
            ==> добавляем к массиву
         */
        dateSecond = date;
        dateSecond = dateSecond.plusDays(3);

        // Крайний случай, если год увеличился
        if (dateSecond.getYear() == 2027) {
            dateSecond = LocalDate.of(2026, dateSecond.getMonth(),
                    dateSecond.getDayOfMonth());
        }

        for (Zodiac_Sign sign : signs) {
            tmpLeft = sign.getDateBegin();
            tmpRight = sign.getDateEnd();
            if (((dateSecond.isAfter(tmpLeft) || dateSecond.equals(tmpLeft))
                    && (dateSecond.isBefore(tmpRight)
                    || dateSecond.equals(tmpRight)))
                    && (!(sign.getName().equals(zSigns.getFirst().getName())))) {
                zSigns.add(sign);
                break;
            }
        }

        return zSigns;
    }


    // Возвращает знак зодиака по дате
    static Zodiac_Sign getSign(LocalDate date, ArrayList<Zodiac_Sign> signs)
    {
        Zodiac_Sign sign,sign1,sign2;
        ArrayList<Zodiac_Sign> zSigns;
        String flag;

        Scanner scan = new Scanner(System.in);

        // Получаем знаки зодиака, в зависимости от даты
        zSigns = getSigns(date, signs);

        // 1 случай: не найден знак зодиака по дате
        if (zSigns.isEmpty()) {
            System.out.println("Не удалось найти знак зодиака по дате!");
            return null;
        }

        // 2 случай: был найден один знак зодиака
        if (zSigns.size() == 1) {
            sign = zSigns.getFirst();
        }
        // 3 случай: было найдено два знака зодиака
        else {
            sign1 = zSigns.getFirst();
            sign2 = zSigns.getLast();
            System.out.println("Ваш день рождения попадает на границу двух знаков " +
                    "зодиака: " + sign1.getName() + " и " + sign2.getName());
            System.out.println("Введите 1, если хотите выбрать первый знак, иначе любой" +
                    " другой символ");
            flag = scan.next();
            if (flag.equals("1")) {
                sign = sign1;
            } else {
                sign = sign2;
            }
        }

        return sign;
    }


    /*
         По массиву имен возвращает знаки зодиака
         Используется для поиска трех подходящих,
         следующих трех подходящих и неподходящих з.з
     */
    static ArrayList<Zodiac_Sign> getArrayZodiacSign(ArrayList<String> names,
                                                     ArrayList<Zodiac_Sign> signs) {
        ArrayList<Zodiac_Sign> zSigns = new ArrayList<>();

        for (String name : names) {
            for (Zodiac_Sign zSign : signs) {
                // Совпали имена ==> добавяем в массив
                if (name.equals(zSign.getName())) {
                    zSigns.add(zSign);
                    break;
                }
            }
        }

        return zSigns;
    }


    // Возвращает массив, содержащий 3-х подходящих знаков зодиака для заданного
    static ArrayList<Zodiac_Sign> getSuitableSign(Zodiac_Sign zodiacSign,
                                                  ArrayList<Zodiac_Sign> signs) {
        ArrayList<String> names_suitable = zodiacSign.getSuitable();
        return getArrayZodiacSign(names_suitable, signs);
    }


    // Возвращает массив, содержащий следующие 3 подходящие знака зодиака
    static ArrayList<Zodiac_Sign> getSuitableSignNext(Zodiac_Sign zodiacSign,
                                                      ArrayList<Zodiac_Sign> signs) {

        ArrayList<String> names_suitable = zodiacSign.getSuitableNext();
        return getArrayZodiacSign(names_suitable, signs);
    }


    // Возвращает массив, содержащий три неподходящих знака зодиака
    static ArrayList<Zodiac_Sign> getUnsuitableSign(Zodiac_Sign zodiacSign,
                                                    ArrayList<Zodiac_Sign> signs) {
        ArrayList<String> names_suitable = zodiacSign.getUnsuitable();
        return getArrayZodiacSign(names_suitable, signs);
    }


    /*
        Вспомогательная функция, по массиву знаков зодиака формирует строку
        Используется при создании строки, содержащей три подходящих
        з.з, следующие три подходящих и три неподходящих
     */
    static String getStrSign(ArrayList<Zodiac_Sign> signs) {
        Zodiac_Sign tmpSign;
        StringBuilder suitableStr = new StringBuilder();
        for (int i = 0; i < 3; ++i) {
            tmpSign = signs.get(i);
            suitableStr.append(String.format("%d) ", (i + 1)));
            suitableStr.append(String.format("%s\n\n", tmpSign.getName()));
            suitableStr.append(tmpSign);
            suitableStr.append("\n\n");
        }
        return suitableStr.toString();
    }


    // Возвращает строку, содержащую информацию о 3-х подходящих знаках зодиака
    static String getSuitableStr(Zodiac_Sign sign, ArrayList<Zodiac_Sign> signs) {
        ArrayList<Zodiac_Sign> zSigns = getSuitableSign(sign, signs);
        String suitableStr = "";

        suitableStr += "\nТри подходящих знака зодиака\n\n";
        suitableStr += getStrSign(zSigns);

        return suitableStr;
    }


    // Возвращает строку, содержащую информацию о 3-х подходящих знаках зодиака
    static String getSuitableNextStr(Zodiac_Sign sign, ArrayList<Zodiac_Sign> signs) {
        ArrayList<Zodiac_Sign> zSigns = getSuitableSignNext(sign, signs);
        String suitableStr = "";

        suitableStr += "\nСледующие три подходящих знака зодиака\n\n";
        suitableStr += getStrSign(zSigns);

        return suitableStr;
    }

    // Возвращает строку, содержащую информацию о 3-х неподходящих з.з
    static String getUnsuitableStr(Zodiac_Sign sign, ArrayList<Zodiac_Sign> signs) {
        ArrayList<Zodiac_Sign> zSigns = getUnsuitableSign(sign, signs);
        String unsuitableStr = "";

        unsuitableStr += "\nТри неподходящих знака зодиака\n\n";
        unsuitableStr += getStrSign(zSigns);

        return unsuitableStr;
    }


    // Возвращает позицию [0,11] в массиве знака зодиака по имени
    static int getPosZodiacSign(String name, ArrayList<Zodiac_Sign> signs) {
        int pos = -1;
        Zodiac_Sign tmp;
        for (int i = 0; i < 12; ++i) {
            tmp = signs.get(i);
            if (tmp.getName().equals(name)) {
                pos = i;
                break;
            }
        }
        return pos;
    }

}