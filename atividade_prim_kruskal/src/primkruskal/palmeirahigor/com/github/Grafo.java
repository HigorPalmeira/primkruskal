package primkruskal.palmeirahigor.com.github;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Grafo {

	private String[] listaVertices;
	private int[][] matrizAdjacencia;
	private int numVertices;

	public Grafo(String[] listaVertices, int[][] matrizAdjacencia) {

		this.listaVertices = listaVertices;
		this.matrizAdjacencia = matrizAdjacencia;
		this.numVertices = listaVertices.length;

	}
	
	public List<Aresta> kruskalMst() {
		
		List<Aresta> listaMst = new ArrayList<>();
		
		if (this.numVertices == 0) return listaMst;
		
		List<Aresta> listaTodasArestas = new ArrayList<>();
		
		for (int i=0; i<this.numVertices; i++) {
			
			for (int j=i+1; j<this.numVertices; j++) {
				
				if (this.matrizAdjacencia[i][j] > 0) {
					
					listaTodasArestas.add(new Aresta(this.listaVertices[i], this.listaVertices[j], this.matrizAdjacencia[i][j]));
					
				}
				
			}
			
		}
		
		Collections.sort(listaTodasArestas);
		
		UnionFind unfin = new UnionFind(this.numVertices);
		
		int arestasAdicionadas = 0;
		for (Aresta aresta : listaTodasArestas) {
			
			int idxU = getIndiceVertice(aresta.getOrigem());
			int idxV = getIndiceVertice(aresta.getDestino());
			
			if (unfin.find(idxU) != unfin.find(idxV)) {
				
				listaMst.add(aresta);
				unfin.union(idxU, idxV);
				arestasAdicionadas++;
				
				if (arestasAdicionadas == this.numVertices - 1) {
					break;
				}
				
			}
			
		}
		
		if (arestasAdicionadas < this.numVertices - 1 && this.numVertices > 1) {
			
			System.err.println("Grafo desconexo, Kruskal não pode formar uma árvore geradora completa. Retornando uma floresta geradora.");
			
		}
		
		return listaMst;
		
	}
	
	public List<Aresta> kruskalMaxSt() {
		
		List<Aresta> listaMaxSt = new ArrayList<>();
		
		if (this.numVertices == 0) return listaMaxSt;
		
		List<Aresta> listaTodasArestas = new ArrayList<>();
		for (int i=0; i<this.numVertices; i++) {
			
			for (int j=i+1; j<this.numVertices; j++) {
				
				if (this.matrizAdjacencia[i][j] > 0) {
					
					listaTodasArestas.add(new Aresta(this.listaVertices[i], this.listaVertices[j], this.matrizAdjacencia[i][j]));
					
				}
			
			}
			
		}
		
		Collections.sort(listaTodasArestas, Comparator.comparingInt(Aresta::getPeso).reversed());
		
		UnionFind unfin = new UnionFind(this.numVertices);
		
		int arestasAdicionadas = 0;
		for (Aresta aresta : listaTodasArestas) {
			
			int idxU = getIndiceVertice(aresta.getOrigem());
			int idxV = getIndiceVertice(aresta.getDestino());
			
			if (unfin.find(idxU) != unfin.find(idxV)) {
				
				listaMaxSt.add(aresta);
				unfin.union(idxU, idxV);
				arestasAdicionadas++;
				
				if (arestasAdicionadas == this.numVertices - 1) {
					break;
				}
				
			}
			
		}
		
		if (arestasAdicionadas < this.numVertices - 1 && this.numVertices > 1) {
			
			System.err.println("Grafo desconexo, Kruskal Max não pode formar uma árvore geradora completa. Retornando uma floresta geradora.");
			
		}
		
		return listaMaxSt;
		
	}

	public List<Aresta> primMst(String verticeInicial) {

		List<Aresta> listaMst = new ArrayList<>();

		if (this.numVertices == 0)
			return listaMst;

		int idxInicial = getIndiceVertice(verticeInicial);
		if (idxInicial == -1) {
			System.err.println("Vértice inicial não encontrado para Prim.");
			return listaMst;
		}

		int[] pesos = new int[this.numVertices]; // pesos baratos
		int[] verticesPai = new int[this.numVertices]; // vértices pais do vértice em Mst
		boolean[] estaEmMst = new boolean[this.numVertices]; // vértices visitados :) || :(

		for (int i = 0; i < this.numVertices; i++) {

			pesos[i] = Integer.MAX_VALUE;
			estaEmMst[i] = false;

		}

		pesos[idxInicial] = 0;
		verticesPai[idxInicial] = -1;

		for (int cont = 0; cont < this.numVertices - 1; cont++) {

			int u = -1;
			int pesoMin = Integer.MAX_VALUE;

			for (int v = 0; v < this.numVertices; v++) {

				if (!estaEmMst[v] && pesos[v] < pesoMin) {
					pesoMin = pesos[v];
					u = v;
				}

			}

			if (u == -1) {
				System.err.println("Grafo desconexo, Prim não pode formar uma árvore geradora completa.");
				break;
			}

			estaEmMst[u] = true;

			for (int v = 0; v < this.numVertices; v++) {

				if (this.matrizAdjacencia[u][v] > 0 && !estaEmMst[v] && this.matrizAdjacencia[u][v] < pesos[v]) {

					verticesPai[v] = u;
					pesos[v] = this.matrizAdjacencia[u][v];

				}

			}

		}

		for (int i = 0; i < this.numVertices; i++) {

			if (i != idxInicial) {

				if (verticesPai[i] != -1) {
					
					listaMst.add(new Aresta(this.listaVertices[verticesPai[i]], this.listaVertices[i],
							this.matrizAdjacencia[verticesPai[i]][i]));
					
				}
				
			}

		}

		return listaMst;

	}

	public List<Aresta> primMaxST(String verticeInicial) {

		List<Aresta> listaMaxSt = new ArrayList<>();

		if (this.numVertices == 0)
			return listaMaxSt;

		int idxInicial = getIndiceVertice(verticeInicial);
		if (idxInicial == -1) {
			System.err.println("Vértice inicial não encontrado para Prim Max.");
			return listaMaxSt;
		}

		int[] pesos = new int[this.numVertices];
		int[] verticesPai = new int[this.numVertices];
		boolean[] estaEmMaxSt = new boolean[this.numVertices];

		for (int i = 0; i < this.numVertices; i++) {

			pesos[i] = Integer.MIN_VALUE;
			estaEmMaxSt[i] = false;

		}

		pesos[idxInicial] = 0;
		verticesPai[idxInicial] = -1;

		for (int cont = 0; cont < this.numVertices; cont++) {

			int u = -1;
			int pesoMax = Integer.MIN_VALUE;

			for (int v = 0; v < this.numVertices; v++) {

				if (!estaEmMaxSt[v] && pesos[v] > pesoMax) {

					pesoMax = pesos[v];
					u = v;

				}

			}

			if (u == -1) {
				System.err.println("Grafo desconexo, Prim Max não pode formar uma árvore geradora completa.");
				break;
			}

			estaEmMaxSt[u] = true;

			for (int v = 0; v < this.numVertices; v++) {

				if (this.matrizAdjacencia[u][v] > 0 && !estaEmMaxSt[v] && this.matrizAdjacencia[u][v] > pesos[v]) {

					verticesPai[v] = u;
					pesos[v] = this.matrizAdjacencia[u][v];

				}

			}

		}

		for (int i = 0; i < this.numVertices; i++) {

			if (verticesPai[i] != -1) {
				listaMaxSt.add(new Aresta(this.listaVertices[verticesPai[i]], this.listaVertices[verticesPai[i]],
						this.matrizAdjacencia[verticesPai[i]][i]));
			}

		}

		return listaMaxSt;

	}

	public int getGrau(int idxVertice) {

		int grau = 0;

		for (int i = 0; i < this.numVertices; i++) {

			if (this.matrizAdjacencia[idxVertice][i] > 0) {
				grau++;
			}

		}

		if (this.matrizAdjacencia[idxVertice][idxVertice] > 0)
			grau++;

		return grau;

	}

	private void dfsToConectividade(int idxVertice, boolean[] listaVerticesVisitados) {

		listaVerticesVisitados[idxVertice] = true;

		for (int i = 0; i < this.numVertices; i++) {

			if (this.matrizAdjacencia[idxVertice][i] > 0 && !listaVerticesVisitados[i]) {
				dfsToConectividade(i, listaVerticesVisitados);
			}

		}

	}

	public boolean isConexo() {

		if (this.numVertices == 0)
			return true;

		int verticeInicial = -1;

		for (int i = 0; i < this.numVertices; i++) {

			if (getGrau(i) > 0) {
				verticeInicial = i;
				break;
			}

		}

		if (verticeInicial == -1)
			return this.numVertices <= 1;

		boolean[] listaVerticesVisitados = new boolean[this.numVertices];

		dfsToConectividade(verticeInicial, listaVerticesVisitados);

		for (int i = 0; i < this.numVertices; i++) {

			if (getGrau(i) > 0 && !listaVerticesVisitados[i])
				return false;

		}

		return true;

	}

	public String verificarEuleriano() {

		if (!isConexo()) {
			return "Não é Euleriano, porque não é conexo.";
		}

		int quantGrausImpar = 0;

		for (int i = 0; i < this.numVertices; i++) {

			if (getGrau(i) % 2 != 0)
				quantGrausImpar++;

		}

		if (quantGrausImpar == 0) {
			return "É um grafo Euleriano.";
		} else if (quantGrausImpar == 2) {
			return "É um grafo semi-euleriano, possui uma trilha Euleriana.";
		} else {
			return "Não é Euleriano, porque possui " + quantGrausImpar + " vértices de grau ímpar.";
		}

	}

	public List<String> encontrarPasseio(String verticeInicial, int maxComprimento) {

		List<Integer> listaIndicesPasseio = new ArrayList<>();
		int idxInicial = getIndiceVertice(verticeInicial);

		if (idxInicial != -1) {
			dfsPasseio(idxInicial, listaIndicesPasseio, maxComprimento);
		}

		return indicesToVertices(listaIndicesPasseio);

	}

	private void dfsPasseio(int idxVertice, List<Integer> listaPasseioAtual, int maxComprimento) {

		listaPasseioAtual.add(idxVertice);

		if (listaPasseioAtual.size() >= maxComprimento)
			return;

		for (int v = 0; v < this.numVertices; v++) {

			if (this.matrizAdjacencia[idxVertice][v] > 0) {
				dfsPasseio(v, listaPasseioAtual, maxComprimento);
				return; // pra não morrer aqui
			}

		}

	}

	public List<String> encontrarTrilha(String verticeInicial) {

		List<Integer> listaIndicesTrilha = new ArrayList<>();

		int[][] matrizAux = new int[this.numVertices][this.numVertices];

		for (int i = 0; i < this.numVertices; i++) {

			matrizAux[i] = this.matrizAdjacencia[i].clone();

		}

		int idxInicial = getIndiceVertice(verticeInicial);

		if (idxInicial != -1) {
			dfsTrilha(idxInicial, listaIndicesTrilha, matrizAux);
		}

		return indicesToVertices(listaIndicesTrilha);

	}

	private void dfsTrilha(int idxVertice, List<Integer> listaTrilhaAtual, int[][] matriz) {

		listaTrilhaAtual.add(idxVertice);

		for (int v = 0; v < this.numVertices; v++) {

			if (matriz[idxVertice][v] > 0) {
				matriz[idxVertice][v]--;
				matriz[v][idxVertice]--;
				dfsTrilha(v, listaTrilhaAtual, matriz);
				return;
			}

		}

	}

	public List<String> encontrarCaminho(String verticeInicial) {

		List<Integer> listaIndiceCaminho = new ArrayList<>();
		boolean[] listaVerticesVisitados = new boolean[this.numVertices];
		int idxVerticeInicial = getIndiceVertice(verticeInicial);

		if (idxVerticeInicial != -1) {
			dfsCaminho(idxVerticeInicial, listaIndiceCaminho, listaVerticesVisitados);
		}

		return indicesToVertices(listaIndiceCaminho);

	}

	private void dfsCaminho(int idxVertice, List<Integer> listaCaminhoAtual, boolean[] listaVerticesVisitados) {

		listaCaminhoAtual.add(idxVertice);
		listaVerticesVisitados[idxVertice] = true;

		for (int v = 0; v < this.numVertices; v++) {

			if (this.matrizAdjacencia[idxVertice][v] > 0 && !listaVerticesVisitados[v]) {
				dfsCaminho(v, listaCaminhoAtual, listaVerticesVisitados);
				return;
			}

		}

	}

	private List<String> indicesToVertices(List<Integer> listaIndices) {

		List<String> listaVerticesStr = new ArrayList<>();

		for (int indice : listaIndices) {
			listaVerticesStr.add(this.listaVertices[indice]);
		}

		return listaVerticesStr;

	}

	private int getIndiceVertice(String vertice) {

		for (int i = 0; i < this.numVertices; i++) {

			if (this.listaVertices[i].equals(vertice)) {
				return i;
			}

		}

		return -1;

	}

}
