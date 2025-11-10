import pandas as pd
import matplotlib.pyplot as plt

df = pd.read_csv("logs/resultado.csv")

plt.plot(df["repeticao"], df["tempo_ms"])
plt.xlabel("Repetição")
plt.ylabel("Tempo (ms)")
plt.title("Benchmark RMI")
plt.savefig("logs/grafico.png")
