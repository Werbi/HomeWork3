# Домашнее задание 3

Демонстрирует шесть паттернов проектирования на небольших примерах,
запускаемых по очереди из `Main`.

## Что делает программа

1. **Стратегия (Strategy)** — `Checkout` хранит текущую `PaymentStrategy`;
   оплата выполняется картой (`CardPayment`), затем наличными (`CashPayment`)
   после смены стратегии через `setStrategy`.
2. **Цепочка обязанностей (Chain of Responsibility)** — обработчики
   `PositiveHandler` → `EvenHandler` → `BigHandler` связаны через `link`.
   Число проходит по цепочке, пока каждый обработчик возвращает `true`;
   первый неуспешный `check` останавливает обработку.
3. **Билдер (Builder)** — `Pizza.Builder` собирает пиццу по шагам
   (`new Pizza.Builder(30).cheese().pepperoni().build()`), а `Pizza`
   получается неизменяемой.
4. **Прокси (Proxy)** — `CacheProxy` реализует `Database` и оборачивает
   `RealDatabase`: первый запрос ключа идёт в «базу» и кэшируется,
   повторный берётся из кэша (`HashMap`).
5. **Декоратор (Decorator)** — `SimpleCoffee` оборачивается в
   `MilkDecorator` и `SugarDecorator`, которые добавляют к стоимости и
   названию напитка молоко (+30 ₽) и сахар (+10 ₽).
6. **Адаптер (Adapter)** — `PrinterAdapter` реализует `Printer` и вызывает
   `OldPrinter.printOld`, переводя текст в верхний регистр.

## Структура проекта

```
HomeTask3/
├── pom.xml
└── src/main/java/ru/aston/
    ├── Main.java                 # запуск демонстраций всех паттернов
    ├── adapter/
    │   ├── Printer.java          # целевой интерфейс печати
    │   ├── OldPrinter.java       # старый класс с несовместимым методом printOld
    │   └── PrinterAdapter.java   # адаптер Printer → OldPrinter
    ├── builder/
    │   └── Pizza.java            # неизменяемая пицца и вложенный Builder
    ├── chain/
    │   ├── Handler.java          # абстрактный обработчик со ссылкой next
    │   ├── PositiveHandler.java  # проверяет, что число положительное
    │   ├── EvenHandler.java      # проверяет, что число чётное
    │   └── BigHandler.java       # конец цепочки: сообщает о размере числа
    ├── decorator/
    │   ├── Coffee.java           # интерфейс напитка (cost, name)
    │   ├── SimpleCoffee.java     # базовый кофе за 100 ₽
    │   ├── CoffeeDecorator.java  # базовый декоратор
    │   ├── MilkDecorator.java    # добавляет молоко
    │   └── SugarDecorator.java   # добавляет сахар
    ├── proxy/
    │   ├── Database.java         # интерфейс доступа к данным
    │   ├── RealDatabase.java     # «настоящая» база
    │   └── CacheProxy.java       # прокси с кэшем
    └── strategy/
        ├── PaymentStrategy.java  # интерфейс способа оплаты
        ├── CardPayment.java      # оплата картой
        ├── CashPayment.java      # оплата наличными
        └── Checkout.java         # контекст, переключающий стратегию
```


## Сборка и запуск

Проект собирается Maven.
В IntelliJ IDEA: открыть папку проекта, дождаться загрузки Maven и запустить `Main`.
