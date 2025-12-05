package primkruskal.palmeirahigor.com.github;

public class UnionFind {
	
	private int[] pais;
	private int[] rank;
	
	public UnionFind(int n) {
		
		this.pais = new int[n];
		this.rank = new int[n];
		
		for (int i=0; i<n; i++) {
			this.pais[i] = i;
			this.rank[i] = 0;
		}
		
	}
	
	public int find(int i) {
		
		if (this.pais[i] == i) {
			return i;
		}
		
		return this.pais[i] = find(this.pais[i]);
		
	}
	
	public void union(int i, int j) {
		
		int raizI = find(i);
		int raizJ = find(j);
		
		if (raizI != raizJ) {
			
			if (this.rank[raizI] < this.rank[raizJ]) {

				this.pais[raizI] = raizJ;
				
			} else if (this.rank[raizI] > this.rank[raizJ]) {
				
				this.pais[raizJ] = raizI;
				
			} else {
				
				this.pais[raizJ] = raizI;
				this.rank[raizI]++;
				
			}
			
		}
		
	}

}
