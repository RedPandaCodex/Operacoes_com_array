public class Main {

    public static void main(String[] args) {
        // --- ETAPA 1: Array Unidimensional (Vendedor Único) ---
        double[] vendasMensais = {1200.50, 850.00, 2100.00, 1500.25, 3000.00, 950.40, 
                                  1100.00, 2500.00, 400.00, 1800.00, 2200.00, 1950.00};
        
        System.out.println("=== RELATÓRIO ANUAL DE VENDEDOR (MENSAL) ===");
        processarVendasMensais(vendasMensais);

        System.out.println("\n" + "=".repeat(45) + "\n");

        // 5 vendedores, 4 trimestres
        double[][] matrizVendas = {
            {5000, 6000, 4500, 7000},  // Vendedor 0
            {3000, 3500, 4000, 3200},  // Vendedor 1
            {8000, 2000, 9000, 1000},  // Vendedor 2
            {4500, 4800, 5200, 5000},  // Vendedor 3
            {6000, 6500, 7000, 7500}   // Vendedor 4
        };
        
        System.out.println("=== ANÁLISE CORPORATIVA (TRIMESTRAL) ===");
        processarMatrizVendas(matrizVendas);
    }

    public static void processarVendasMensais(double[] vendas) {
        double total = 0;
        double maior = vendas[0];
        double menor = vendas[0];

        for (double v : vendas) {
            if (v < 0) throw new IllegalArgumentException("Valor negativo detectado!");
            total += v;
            if (v > maior) maior = v;
            if (v < menor) menor = v;
        }

        double media = total / vendas.length;

        System.out.printf("Total Anual: R$ %.2f%n", total);
        System.out.printf("Média Mensal: R$ %.2f%n", media);
        System.out.printf("Maior Venda: R$ %.2f | Menor Venda: R$ %.2f%n", maior, menor);

        // Ordenação Manual (Bubble Sort)
        for (int i = 0; i < vendas.length - 1; i++) {
            for (int j = 0; j < vendas.length - 1 - i; j++) {
                if (vendas[j] > vendas[j + 1]) {
                    double temp = vendas[j];
                    vendas[j] = vendas[j + 1];
                    vendas[j + 1] = temp;
                }
            }
        }

        System.out.print("Três maiores vendas: ");
        for (int i = vendas.length - 1; i >= vendas.length - 3; i--) {
            System.out.printf("[R$ %.2f] ", vendas[i]);
        }
        System.out.println();
    }

    // --- MÉTODOS DA ETAPA 2 ---
    public static void processarMatrizVendas(double[][] matriz) {
        int numVendedores = matriz.length;
        int numTrimestres = matriz[0].length;

        double[] totalPorVendedor = new double[numVendedores];
        int[] idsVendedores = new int[numVendedores];

        // 1 e 2. Totais por vendedor e identificação do melhor
        double maiorFaturamento = -1;
        int melhorVendedorId = 0;

        for (int i = 0; i < numVendedores; i++) {
            idsVendedores[i] = i; // Guardar ID original para o ranking
            for (int j = 0; j < numTrimestres; j++) {
                totalPorVendedor[i] += matriz[i][j];
            }
            System.out.printf("Vendedor %d - Total Anual: R$ %.2f%n", i, totalPorVendedor[i]);
            
            if (totalPorVendedor[i] > maiorFaturamento) {
                maiorFaturamento = totalPorVendedor[i];
                melhorVendedorId = i;
            }
        }
        System.out.println("Melhor Vendedor: ID " + melhorVendedorId);

        // 3 e 4. Totais por trimestre
        double[] totalPorTrimestre = new double[numTrimestres];
        int melhorTrimestre = 0;
        double maxTri = -1;

        for (int j = 0; j < numTrimestres; j++) {
            for (int i = 0; i < numVendedores; i++) {
                totalPorTrimestre[j] += matriz[i][j];
            }
            System.out.printf("Total Trimestre %d: R$ %.2f%n", j + 1, totalPorTrimestre[j]);
            if (totalPorTrimestre[j] > maxTri) {
                maxTri = totalPorTrimestre[j];
                melhorTrimestre = j + 1;
            }
        }
        System.out.println("Trimestre mais lucrativo: " + melhorTrimestre + "º Trimestre");

        // 5. Ranking de Vendedores (Ordenação Manual mantendo IDs)
        for (int i = 0; i < numVendedores - 1; i++) {
            for (int j = 0; j < numVendedores - 1 - i; j++) {
                if (totalPorVendedor[j] < totalPorVendedor[j + 1]) {
                    // Troca valores
                    double tempV = totalPorVendedor[j];
                    totalPorVendedor[j] = totalPorVendedor[j + 1];
                    totalPorVendedor[j + 1] = tempV;
                    // Troca IDs para não perder a referência
                    int tempId = idsVendedores[j];
                    idsVendedores[j] = idsVendedores[j + 1];
                    idsVendedores[j + 1] = tempId;
                }
            }
        }

        System.out.println("\nRANKING DOS VENDEDORES:");
        for (int i = 0; i < numVendedores; i++) {
            System.out.printf("%dº Lugar: Vendedor %d (R$ %.2f)%n", i+1, idsVendedores[i], totalPorVendedor[i]);
        }
    }
}