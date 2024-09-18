/*
    Класс, описывающий знак зодиака
    (название, диапазон дат, краткое описание, таблица совместимостей)
 */

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

public class Zodiac_Sign {

    private String name, description;
    private TreeMap<String, Integer> compatibilityTable;
    private LocalDate dateBegin, dateEnd;


    // Конструктор по умолчанию
    public Zodiac_Sign() {
        name = "Скорпион";
        description = """
                Скорпион – мужественный и стойкий. Бури страстей,
                одолевающие этот знак, не всегда находятся под
                контролем. Скорпионам свойственны страстные увлечения,
                отчаянная ревность и даже агрессия. Однако в большинстве
                случаев эти эмоции не выходят наружу, а остаются внутри, -
                провоцируя глубокие переживания.""";
        dateBegin = LocalDate.of(2026, 10, 24);
        dateEnd = LocalDate.of(2026, 11, 22);
        compatibilityTable = new TreeMap<>();
        compatibilityTable.put("Овен", 72);
        compatibilityTable.put("Телец", 60);
        compatibilityTable.put("Близнецы", 58);
        compatibilityTable.put("Рак", 89);
        compatibilityTable.put("Лев", 92);
        compatibilityTable.put("Дева", 76);
        compatibilityTable.put("Весы", 77);
        compatibilityTable.put("Скорпион", 94);
        compatibilityTable.put("Стрелец", 92);
        compatibilityTable.put("Козерог", 100);
        compatibilityTable.put("Водолей", 88);
        compatibilityTable.put("Рыбы", 97);
    }


    // Конструктор с одним параметром
    public Zodiac_Sign(String name) {
        this.name = name;
        compatibilityTable = new TreeMap<>();
    }


    // Конструктор с двумя параметрами
    public Zodiac_Sign(String name, String description) {
        this(name);
        this.description = description;
    }


    // Конструктор с тремя параметрами
    public Zodiac_Sign(String name, String description, TreeMap<String, Integer> compatibilityTable) {
        this(name, description);
        this.compatibilityTable = compatibilityTable;
    }


    // Конструктор с 4-мя параметрами
    public Zodiac_Sign(String name, String description, TreeMap<String, Integer> compatibilityTable, LocalDate dateBegin) {
        this(name, description, compatibilityTable);
        this.dateBegin = dateBegin;
    }


    // Конструктор с 5-ю параметрами
    public Zodiac_Sign(String name, String description, TreeMap<String, Integer> compatibilityTable, LocalDate dateBegin, LocalDate dateEnd) {
        this(name, description, compatibilityTable, dateBegin);
        this.dateEnd = dateEnd;
    }


    // Возвращает название знака
    public String getName() {
        return name;
    }


    // Возвращает описание знака
    public String getDescription() {
        return description;
    }


    // Возвращает левую границу диапазона даты знака зодиака
    public LocalDate getDateBegin() {
        return dateBegin;
    }


    // Возвращает правую границу диапазона даты знака зодиака
    public LocalDate getDateEnd() {
        return dateEnd;
    }


    // Возвращает таблицу совместимости
    public TreeMap<String, Integer> getCompatibilityTable() {
        return compatibilityTable;
    }


    // Устанавливает имя
    public void setName(String name) {
        this.name = name;
    }


    // Устанавливает описание
    public void setDescription(String description) {
        this.description = description;
    }


    // Устанавливает таблицу совместимости
    public void setCompatibilityTable(TreeMap<String, Integer> compatibilityTable) {
        this.compatibilityTable = compatibilityTable;
    }


    // Устанавливает левую границу диапазона дат
    public void setDateBegin(LocalDate dateBegin) {
        this.dateBegin = dateBegin;
    }


    // Устанавливает правую границу диапазона дат
    public void setDateEnd(LocalDate dateEnd) {
        this.dateEnd = dateEnd;
    }

    // Получить таблицу совместимости в виде строки
    public String CompatibilityTableString() {
        StringBuilder compatibilityTableStr = new StringBuilder();
        compatibilityTableStr.append(" =====================================================\n");
        compatibilityTableStr.append("|");
        compatibilityTableStr.append(String.format("%15s", " "));
        compatibilityTableStr.append(String.format("%-35s", "Таблица совместимости"));
        compatibilityTableStr.append(String.format("%5s", "|\n"));
        compatibilityTableStr.append(" =====================================================\n");
        for (Map.Entry<String, Integer> zodiac : compatibilityTable.entrySet()) {
            compatibilityTableStr.append("|  ");
            compatibilityTableStr.append(String.format("%-18s", zodiac.getKey()));
            compatibilityTableStr.append(String.format("%10s", "|"));
            compatibilityTableStr.append(String.format("%20d", zodiac.getValue()));
            compatibilityTableStr.append("%");
            compatibilityTableStr.append(String.format("%4s", "|\n"));
        }
        compatibilityTableStr.append(" =====================================================\n");
        return compatibilityTableStr.toString();
    }


    // Возвращает отсортированных массив совместимостей (%)
    private ArrayList<Integer> getSortedList() {
        ArrayList<Integer> compatibility = new ArrayList<>();
        for (Map.Entry<String, Integer> zodiac : compatibilityTable.entrySet()) {
            compatibility.add(zodiac.getValue());
        }
        compatibility.sort(Integer::compareTo);
        return compatibility;
    }


    // Возвращает массив имен 3-х подходящих знака зодиака
    public ArrayList<String> getSuitable() {
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> compatibility = getSortedList();
        for (int i = 11; i > 8; --i) {
            for (Map.Entry<String, Integer> zodiac : compatibilityTable.entrySet()) {
                // Нет имени среди существующих ==> добавляем
                if (Objects.equals(zodiac.getValue(), compatibility.get(i))
                && (!names.contains(zodiac.getKey()))) {
                    names.add(zodiac.getKey());
                    break;
                }
            }
        }
        return names;
    }

    // Возвращает массив имен следующих трех подходящих
    // знаков зодиака
    public ArrayList<String> getSuitableNext() {
        ArrayList<Integer> compatibility = getSortedList();
        ArrayList<String> names = new ArrayList<>();
        ArrayList<String> namesComp3 = getSuitable();
        for (int i = 8; i > 5; --i) {
            for (Map.Entry<String, Integer> zodiac : compatibilityTable.entrySet()) {
                // Совпадают имена, нет среди добавленных и нет среди
                // добавленных в лучшие три совместимости ==> добавляем
                if (Objects.equals(zodiac.getValue(), compatibility.get(i))
                        && (!names.contains(zodiac.getKey()))
                        && (!namesComp3 .contains(zodiac.getKey()))) {
                    names.add(zodiac.getKey());
                    break;
                }
            }
        }
        return names;
    }

    // Возвращает массив имен трех неподходящих знака зодиака
    public ArrayList<String> getUnsuitable() {
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> compatibility = getSortedList();
        for (int i = 0; i < 3; ++i) {
            for (Map.Entry<String, Integer> zodiac : compatibilityTable.entrySet()) {
                // Совпадают имена и не было добавлено раннее ==> добавляем
                if (Objects.equals(zodiac.getValue(), compatibility.get(i))
                && (!names.contains(zodiac.getKey()))) {
                    names.add(zodiac.getKey());
                    break;
                }
            }
        }
        return names;
    }

    // Выводит информацию о знаке зодиаке
    @Override
    public String toString()
    {
        String ans = "";
        ans += "Даты: " + dateBegin.getDayOfMonth() + " " + dateBegin.getMonth().toString() + " - "
                 + dateEnd.getDayOfMonth() + " " + dateEnd.getMonth().toString() + "\n\n";
        ans += String.format("%10s\n", "Краткое описание\n");
        ans += description;
        ans += "\n\n";
        ans += CompatibilityTableString();
        ans += "\n\n";
        return ans;
    }
}
