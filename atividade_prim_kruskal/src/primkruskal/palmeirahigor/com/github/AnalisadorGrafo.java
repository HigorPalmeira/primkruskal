package primkruskal.palmeirahigor.com.github;

import java.util.List;

public class AnalisadorGrafo {

	public static void main(String[] args) {

		if (args.length != 2) {
			System.out.println("Erro: São necessários exatamente dois argumentos.");
			System.out.println("Uso: java AnalisadorGrafos \"V1 V2 V3\" \"011 101 110\"");
			System.out.println("Para grafos ponderados, a matriz deve conter pesos (ex: \"035 302 520\")");
			return;
		}
		
		String[] strVertices = args[0].trim().split("\\s+");
		String[] strMatriz = args[1].trim().split("\\s+");
		
		if (strVertices.length != strMatriz.length) {
			System.out.println("Erro: O número de vértices não corresponde ao número de linhas da matriz de adjacência.");
			return;
		}
		
		int numVertices = strVertices.length;
		int[][] matrizAdjacencia = new int[numVertices][numVertices];
		
		try {
			
			for (int i=0; i<numVertices; i++) {
				
				if (strMatriz[i].length() != numVertices) {
					System.out.println("Erro: A matriz de adjacência deve ser quadrada e seus elementos devem ser dígitos.");
					return;
				}
				
				for (int j=0; j<numVertices; j++) {
					
					matrizAdjacencia[i][j] = Character.getNumericValue(strMatriz[i].charAt(j));
					
					if (matrizAdjacencia[i][j] < 0) {
						System.out.println("Erro: Pesos de arestas devem ser não negativos.");
						return;
					}
					
				}
				
			}
			
		} catch (Exception e) {
			
			System.out.println("Erro: A matriz de adjacência deve conter apenas dígitos para os pesos.");
			return;
			
		}
		
		Grafo grafo = new Grafo(strVertices, matrizAdjacencia);
		
		System.out.println("\n===\tAnálise do Grafo\t===\n");
		
		System.out.print("Vértices: ");
		for (String v : strVertices) {
			System.out.print(v + " ");
		}
		System.out.println("\n");
		
		if (!grafo.isConexo()) {
			
			System.out.println("Aviso: O grafo não é conexo. As árvores geradoras podem não incluir todos os vértices.");
			System.out.println("Não é possível formar uma única árvore geradora para todo o grafo.");
			System.out.println("Os algoritmos retornarão uma floresta geradora (uma árvore para cada componente conectada).");
			
		}
		
		System.out.println();
		
		// PRIM
		System.out.println("\n===\tPrim\t===\n");
		String verticeInicialPrim = strVertices[0];
		List<Aresta> listaMstPrim = grafo.primMst(verticeInicialPrim);
		System.out.println("Árvore Geradora Mínima (Prim, iniciando em " + verticeInicialPrim + "): ");
		imprimirResultadoAG(listaMstPrim);
		
		List<Aresta> listaMaxStPrim = grafo.primMaxST(verticeInicialPrim);
		System.out.println("Árvore Geradora Máxima (Prim, iniciando em " + verticeInicialPrim + "): ");
		imprimirResultadoAG(listaMaxStPrim);
		System.out.println();
		
		// Kruskal
		System.out.println("\n===\tKruskal\t===\n");
		List<Aresta> listaMstKruskal = grafo.kruskalMst();
		System.out.println("Árvore Geradora Mínima (Kruskal): ");
		imprimirResultadoAG(listaMstKruskal);
		
		List<Aresta> listaMaxStKruskal = grafo.kruskalMaxSt();
		System.out.println("Árvore Geradora Máxima (Kruskal): ");
		imprimirResultadoAG(listaMaxStKruskal);
		
		System.out.println("\n===\tFim da Análise\t===\n");

	}
	
	public static void imprimirResultadoAG(List<Aresta> arvoreGeradora) {
		
		if (arvoreGeradora.isEmpty()) {
			
			System.out.println("\tNenhuma aresta encontrada (possível grafo vazio ou desconexo).");
			return;
			
		}
		
		long pesoTotal = 0;
		
		for (Aresta aresta : arvoreGeradora) {
			
			System.out.println("\t" + aresta);
			pesoTotal += aresta.getPeso();
			
		}
		
		System.out.println("\tPeso Total: " + pesoTotal);
		
	}

	public static String formatLista(List<String> lista) {
		
		if (lista == null || lista.isEmpty()) {
			return "[ ]";
		}
		
		StringBuilder strBuilder = new StringBuilder();
		
		for (int i=0; i<lista.size(); i++) {
			
			strBuilder.append(lista.get(i));
			
			if (i < lista.size() - 1) {
				strBuilder.append(" -> ");
			}
			
		}
		
		return strBuilder.toString();
		
	}
	
}
