QUACKERBOMBA - projekt Gradle do ponownego pakowania moda

WYMAGANIA:
- Java 21
- Gradle (zainstalowany i dostępny w PATH)

BUDOWANIE:
1. Otwórz PowerShell w tym folderze.
2. Wpisz: gradle build
3. Gotowy plik znajdziesz w: build\libs\quackerbomba-2.6.0.jar

EDYCJA:
- Zasoby (np. pliki w assets/ i sounds/) edytuj w src/main/resources.
- Możesz usuwać/dodawać zasoby, pamiętając, że usunięcie pliku wymaganego
  przez mod może spowodować błędy.
- Klasy .class są już skompilowane. Ten projekt ich nie dekompiluje
  ani nie kompiluje ponownie. Do zmiany logiki moda potrzebne są źródła
  Java lub dekompilacja i dalsza konfiguracja projektu Fabric Loom.

LICENCJA:
W archiwum zachowano oryginalne metadane/licencje dostarczone w JAR.
Nie traktuj tego projektu jako zmiany ani zastąpienia licencji oryginalnych
komponentów.
