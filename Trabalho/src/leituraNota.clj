(ns leituraNota)

(defn calcular-conceito [nota]
  (cond
    (>= nota 90) "A"
    (>= nota 80) "B"
    (>= nota 70) "C"
    (>= nota 60) "D"
    :else "F"))

(defn obter-nota []
  (println "Nota: ")
  (read-line))

(defn obter-nome [i]
  (println (str "Nome do aluno " i ": "))
  (read-line))

(defn calcular-estatisticas [quantidade-alunos]
  (loop [i 1
         total-notas 0
         aprovados 0
         alunos []]
    (if (<= i quantidade-alunos)
      (let [nome (obter-nome i)
            nota (Double/parseDouble (obter-nota))
            conceito (calcular-conceito nota)
            novo-aluno {:nome nome :nota nota :conceito conceito}
            novo-total-notas (+ total-notas nota)
            novo-aprovados (if (>= nota 60) (inc aprovados) aprovados)]
        (do
          (println (str nome " - Conceito: " conceito))
          (recur (inc i) novo-total-notas novo-aprovados (conj alunos novo-aluno)))
      (let [media (/ total-notas quantidade-alunos)]
        (println (str "Média da turma: " media))
        (println (str "Aprovados: " aprovados))
        (cond
          (>= media 80) (println "Turma excelente!")
          (>= media 60) (println "Bom desempenho!")
          :else (println "É necessário melhorar!")))))))

(defn -main []
  (println "Quantos alunos na turma?")
  (let [quantidade-alunos (Integer/parseInt (read-line))]
    (calcular-estatisticas quantidade-alunos)))