import numpy as np
import matplotlib.pyplot as plt
import matplotlib.cm as cm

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
def plot_multiple_d_lines(file_path, title):
    # Lade Daten als Text (wegen gemischtem Header)
    with open(file_path, "r") as f:
        header = f.readline().strip().split(";")
        data = np.loadtxt(f, delimiter=";")

    n = data[:, 0]
    logn = np.log(n)

    # Farbschema auswählen (z. B. tab10 oder Set1)
    cmap = plt.get_cmap("tab10")  # Alternativen: Set1, Dark2, tab20
    num_lines = data.shape[1] - 1

    # Plot vorbereiten
    plt.figure(figsize=(10, 6))

    for col in range(1, data.shape[1]):
        d = header[col]
        times = data[:, col]
        a, b = np.polyfit(logn, times, deg=1)
        color = cmap((col - 1) % cmap.N)  # wiederholt Farben falls >10 Linien

        plt.plot(n, times, 'o-', label=f"d={d} (fit: {a:.2e}·log(n) + {b:.2e})", color=color)
        plt.plot(n, a * logn + b, '--', color=color)

    plt.xlabel("n (Heap-Größe)")
    plt.ylabel("Zeit (ns)")
    plt.title(title)
    plt.legend()
    plt.grid(True)
    plt.tight_layout()
    plt.show()

plot_log_regression("../doc/deq_HeapVsDHeap.csv", "Laufzeitvergleich dequeue(): Heap vs. DHeap")
plot_log_regression("../doc/enq_HeapVsDHeap.csv", "Laufzeitvergleich enqueue(): Heap vs. DHeap")
plot_multiple_d_lines("../doc/enq_DHeapByD.csv", "enqueue(): Laufzeitvergleich DHeap (verschiedene d-Werte)")
plot_multiple_d_lines("../doc/deq_DHeapByD.csv", "dequeue(): Laufzeitvergleich DHeap (verschiedene d-Werte)")