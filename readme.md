# Aufgabe 1:
FIRST(S) = {1, 3}  
FIRST(A) = {2, ε}  

FOLLOW(S) = {1, 3, EOF}  
FOLLOW(A) = {1, 3}  

Epsilon enthalten: Follow Mengen betrachten!

FIRST(A) und FOLLOW(A) überschneiden sich nicht, daher LL(1)

# Aufgabe 2:
(siehe 02_grammatik.g4)

# Aufgabe 3:
(siehe Lexer.java, kann getestet werden mit LexerTest.java)

# Aufgabe 4:
Ich habe die Implementierung des Parsers (und dementsprechend auch die des AST) nicht Lösen können, da ich diese Woche sehr wenig Zeit hatte.
Ich habe mir allerdings Gedanken gemacht, wie ich die Aufgabe gelöst hätte:  

- Aufbau ähnlich zum Lexer mit durchlauf der Tokens
- Funktionsbestimmter Ablauf: Beispielsweise wird in der Funktion für "(" bestimmt welche Token darauf folgen können und ruft die entsprechende Funktion des nächsten Token auf, oder wirft einen Fehler
- Aufbau in Baumstruktur mit Zusammenfassung arithmetischer Funktionen als Ergebnisse in Zahlenform, konkatenation von Strings der "str"-Funktion etc.

# Aufgabe 5:
Nicht bearbeitet

# Aufgabe 6:
Von den Quellen die ich finden konnte, benutzen LLVM-Clang und GCC handgeschriebene Parser GCC seit 2005 und Clang von Beginn an.
Die Vorteile sind, dass man sehr viel bessere und präzisere Fehlerbehandlung und schnellere Parser bekommt, auch wenn die Entwicklung natürlich länger dauert als mit Generatoren wie ANTLR.
Ich gehe davon aus, dass ANTLR sehr viel Overhead erzeugt, der in vielen Fällen nicht benötigt wird, allerdings geht das Erstellen von Parsern und Lexern extrem schnell.