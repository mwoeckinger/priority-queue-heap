# Übung 3 - Lösung

## 1. Prioritätswarteschlangen (src/)
Die Files befinden sich im unterordner `src/ue03`. Darin gibt es wieder einen Ordner src und test.
Im src-Ordner sind die Implementierungen der Aufgaben 1a, 1b und 1c. Im test-Ordner sind die Tests für die Implementierungen. Das main-File ist die Main-Klasse Benchmark.
### Lösungsidee

#### 1a
Die Testsuite wurde so gestaltet, dass es eine abstrakte Testklasse PQueueInterfaceTest gibt, in der nur gegen die Schnittstelle PQueue getestet wird. Diese Testklasse wird dann von der IntHeapTest-Klasse und den IntDheapTest-Klassen erweitert. In den konkreten Ableitungen sind doe createQueue()-Methoden implementiert, die die konkreten Implementierungen der Warteschlangen zurückgeben.

**`PQueueInterfaceTest`**
```java
public abstract class PQueueInterfaceTest {

    private PQueue<Integer> queue;

    @BeforeEach
    void setUp() {
        queue = createPQueue();
    }
        protected abstract PQueue<Integer> createPQueue();

    ...
```
Hier wird die Warteschlange mit der Methode createPQueue() initialisiert. Diese Methode ist in den konkreten Testklassen implementiert. 

**Die Klasse beinhaltet folgende Tests:**
- `testEmptyHeap()`: Testet die leere Warteschlange.
- `testOneElement()`: Testet die Warteschlange mit einem Element.
- `testTwoElementsInOrder()`: Testet die Warteschlange mit zwei Elementen in aufsteigender Reihenfolge.
- `testNegatives()`: Testet die Warteschlange mit negativen Zahlen.
- `testTwoElementsReverseOrder()`: Testet die Warteschlange mit zwei Elementen in absteigender Reihenfolge.
- `testNegativesReverse()`: Testet die Warteschlange mit negativen Zahlen in absteigender Reihenfolge.
- `testEqualPriorityElements()`: Testet die Warteschlange mit Elementen mit gleicher Priorität.
- `testRandomOrder()`: Testet die Warteschlange mit zufälligen Zahlen.
- `testPeek()`: Testet die Peek-Methode der Warteschlange.
- `testRandomElementsEnqeueDequeue()`: Testet die Warteschlange mit zufälligen Zahlen und überprüft die Reihenfolge der Elemente.
Die konkreten Testklassen überschreiben nur die createPQueue()-Methode, alle anderen Tests sind in der abstrakten Klasse implementiert.

**Testklassen:**
- `IntHeapTest`: Testet die Heap-Implementierung.
- `IntDHeap2Test`: Testet die DHeap-Implementierung mit d=2.
- `IntDHeap4Test`: Testet die DHeap-Implementierung mit d=4.
- `IntDHeap16Test`: Testet die DHeap-Implementierung mit d=16.

**`Heap.class`**
Hier wurde die Heap-Implementierung aus der Übung umgebaut auf einen Min-Heap.
Viel gibt es dazu nicht zu sagen, die Implementierung ist wie in der Übung.

#### 1b
Hier wurde die DHeap-Implementierung erstellt. Diese Implementierung ist sehr ähnlich zur Heap-Implementierung, nur dass hier die Anzahl der Kinder pro Knoten variabel ist. 
**`Konstruktor`**
```java
    public DHeap(int d) {
        if (d < 2) throw new IllegalArgumentException("d must be at least 2");
        this.d = d;
    }

    public DHeap() {
        d = 2;
    }
```
Die Anzahl der Kinder wird im Konstruktor übergeben.
Wenn d kleiner als 2 ist, wird eine IllegalArgumentException geworfen. 
**`isEmpty`**
Hier wird - genau wie beim Heap - überprüft ob values leer ist.

**`peek`**
Hier wird - genau wie beim Heap - überprüft ob values leer ist. Wenn ja, wird null zurückgegeben. Ansonsten wird das erste Element zurückgegeben.

**`enqueue`**
Hier wird am ENde des Arrays ein neues Element hinzugefügt. Dann wird das Element mit upHeap() nach oben verschoben, bis es an der richtigen Stelle ist.

**`dequeue`**
Hier wird das erste Element entfernt. Dann wird das letzte Element an die erste Stelle gesetzt und mit downHeap() nach unten verschoben, bis es an der richtigen Stelle ist.

**`toString`**
Gibt den Heap als String aus. Hier wird die toString()-Methode der ArrayList verwendet.

**`less`**
Hier wird überprüft, ob das erste Element kleiner ist als das zweite. Wenn ja, wird true zurückgegeben. Ansonsten false.

**`parent`**
Hier wird der Index des Elternknotens zurückgegeben. Beim Dheap ist der Elternknoten immer an der Stelle (i-1)/d. 

**`child`**
Hier wird der Index des j-ten Kindknotens zurückgegeben. Der Kindknoten ist immer an der Stelle d*i+j+1.

**`upHeap`**
Hier wird das Element nach oben verschoben, bis es an der richtigen Stelle ist. Dazu wird die less()-Methode verwendet. Wenn das Element kleiner ist als sein Elternknoten, wird es mit dem Elternknoten getauscht. Das wird so lange gemacht, bis das Element an der richtigen Stelle ist.
**`downHeap`**  
Hier wird das Element nach unten verschoben, bis es an der richtigen Stelle ist. Dazu wird die less()-Methode verwendet. Wenn das Element größer ist als sein Kindknoten, wird es mit dem Kindknoten getauscht. Das wird so lange gemacht, bis das Element an der richtigen Stelle ist.

**`smallerChild`**
Der Index des kleineren Kindknotens wird zurückgegeben. Dazu wird die less()-Methode verwendet, indem über alle Kinder iteriert wird.

#### 1c
Hier wurde die Komplexitätsanalyse durchgeführt. Dazu wurde ein Benchmark-Programm erstellt, das die Laufzeit der enqueue()- und dequeue()-Methoden misst. Die Ergebnisse werden in einer CSV-Datei gespeichert, welche dann von einem Python-Skript ausgewertet wird und in einem Diagramm dargestellt wird.

Die asymptotische Laufzeitkomplexität der enqueue()- und dequeue()-Methoden ist O(log(n)) für den Heap und O(log(n)/log(d)) für den DHeap. Das kommt daher, dass beim DHeap die Anzahl der Kinder pro Knoten variabel ist. Dadurch wird die Höhe des Heaps kleiner und die Laufzeit der enqueue()- und dequeue()-Methoden (theoretisch) schneller.

**`Benchmark.class`**
Zuerst wird ein Vergleich zwischen dem Heap und einem DHeap mit d ist gleich 2 gemacht. Dazu wird eine neue Arrayliste angelegt. In dieser wird die Anzahl der hinzuzufügenden Elemente gespeichert. Denn es wird einmal mit 100, mit 200, mit 400, mit 800 und so weiter Elementen getestet. Danach wird ein neuer Heap und ein neuer DHeap erstellt. Diese werden nacheinander mit der Anzahl der zuvor im Array gespeicherten Elemente befüllt und die Zeit gemessen. Die Zahlen sind natürlich zufällig gewählt. Danach wird nachgesehen wie lange es dauert bis mit enqueue der ganze Heap und der ganze DHeap wieder entleert ist. Wie gesagt, das wird einmal mit 100, mit 200, mit 400 Elementen bis zu 1.638.000 Elementen gemacht. Die Ergebnisse werden in einer CSV-Datei gespeichert. Diese Datei wird dann von einem Python-Skript ausgewertet und in einem Diagramm dargestellt.

```python
def plot_log_regression(file_path, title):
    # Daten laden
    n, heap, dheap = np.loadtxt(file_path, delimiter=";", skiprows=1, unpack=True)

    # Logarithmus berechnen
    logn = np.log(n)

    # Regression: y = a·log(n) + b
    a_heap, b_heap = np.polyfit(logn, heap, deg=1)
    a_dheap, b_dheap = np.polyfit(logn, dheap, deg=1)

    # Regressionsergebnisse ausgeben
    print(f"Heap   : g(n) ≈ {a_heap:.6f}·log(n) + {b_heap:.6f}")
    print(f"DHeap  : g(n) ≈ {a_dheap:.6f}·log(n) + {b_dheap:.6f}")

    # Plot erstellen
    plt.figure(figsize=(10, 6))
    plt.plot(n, heap, 'o-', label="Heap")
    plt.plot(n, a_heap * logn + b_heap, '--', label=f"Heap-Fit: {a_heap:.2e}·log(n) + {b_heap:.2e}")

    plt.plot(n, dheap, 'o-', label="DHeap")
    plt.plot(n, a_dheap * logn + b_dheap, '--', label=f"DHeap-Fit: {a_dheap:.2e}·log(n) + {b_dheap:.2e}")

    plt.xlabel("n (Heap-Größe)")
    plt.ylabel("Zeit (s)")
    plt.title(title)
    plt.legend()
    plt.grid(True)
    plt.tight_layout()
    plt.show()
```

Bei der Darstellung wird auch eine Regression durchgeführt. Man erkennt, dass der Heap und der DHeap mit d=2 sehr ähnlich sind. 

Obwohl die Komplexität theoretisch O(log(n)) sein sollte, sieht es in dem Diagramm eher linear aus.
![alt text](src/ue03/doc/deqHeapVsDeheap.png) 
![alt text](src/ue03/doc/enqHeapVsDHeap.png)

Nun wird der DHeap mit verschiedenen d-Werten getestet. Für jeden d-Wert wird wieder mit einer unterschiedlichen Anzahl an Elementen getestet. Die Ergebnisse werden in einer CSV-Datei gespeichert und vom Python verarbeitet.
![alt text](src/ue03/doc/enqDHeap.png) 
![alt text](src/ue03/doc/deqDHeap.png)

Hier fällt deutlich auf, dass der DHeap mit d=8 am schnellsten bei der dequeue()-Methode ist. Bei der enqueue()-Methode ist der DHeap mit d=64 am schnellsten. Außerdem fällt auf dass bei enqueue() bei 400000 Elementen die Zeit einen gewaltigen Sprung nach oben macht. Dies ist auch bei wiederholten Tests nicht anders. Ein möglicher Grund dafür könnte sein, dass der Heap bei 400000 Elementen die Kapazität erreicht hat und dann die ArrayList vergrößert werden muss oder der Garbage Collector Ressourcen freigeben muss, was ich eher nicht glaube.
### Testfälle
Wurden oben schon erklärt. Hier nochmal die Ausgabe von JUnit:
![alt text](src/ue03/doc/tests.png)
