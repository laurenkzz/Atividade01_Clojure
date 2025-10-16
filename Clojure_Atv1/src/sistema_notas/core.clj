(ns sistema-notas.core)

(defn -main []
  (println "Quantos alunos na turma?")
  (let [qtd (Integer/parseInt (read-line))]
    (loop [i 1
           total 0
           aprovados 0]
      (if (> i qtd)
        (let [media (/ total qtd)]
          (println (str "\nMédia da turma: " media))
          (println (str "Aprovados: " aprovados))
          (if (>= media 80)
            (println "Desempenho geral: Turma excelente!")
            (if (>= media 60)
              (println "Desempenho geral: Bom desempenho!")
              (println "Desempenho geral: É necessário melhorar!"))))
        (do
          (println (str "\nNome do aluno " i ":"))
          (let [nome (read-line)]
            (println "Nota:")
            (let [nota (Double/parseDouble (read-line))
                  conceito (cond
                             (>= nota 90) "A"
                             (>= nota 80) "B"
                             (>= nota 70) "C"
                             (>= nota 60) "D"
                             :else "F")]
              (println (str nome " - Conceito: " conceito))
              (recur (inc i)
                     (+ total nota)
                     (if (>= nota 60) (inc aprovados) aprovados)))))))))
