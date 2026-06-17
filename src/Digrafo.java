import java.io.BufferedReader;
import java.io.InputStreamReader;


	public class Digrafo {
		// Propriedades da clase
		private boolean[][] matrizAdjacencias = null;
		
		//Métodos construtores da classe
		public Digrafo(int qtdVertices) {
			matrizAdjacencias = new boolean[qtdVertices][qtdVertices];
			
		}
		// Métodos da classe
		public void construir(boolean aleatorio) {
			BufferedReader leitor = new BufferedReader(
									new InputStreamReader(System.in));
			
			
			for (int i = 0 ; i < matrizAdjacencias.length ; i++) {
				for (int j = 0 ; j < matrizAdjacencias.length ; j++) {
					boolean adjacencia = false;
					if (aleatorio) {
						adjacencia = (((int) (2 * Math.random())) == 1);
						
					}else {
						try {
						System.out.print("Digite <1> se " + i +
										"for vizinho de " + j + ": ");
						adjacencia = (Integer.parseInt(leitor.readLine()) == 1);
						}catch (Exception e) {}	
						
					}
						
					matrizAdjacencias[i][j] = adjacencia;
				}
			}
		}
		private void ordenarTopologicoRecursivo(boolean visitado[], int vertice) {
		visitado[vertice] = true;
				for (int i = 0 ; i < matrizAdjacencias.length ; i++) {
				if (matrizAdjacencias[vertice][i]) {
				if (! visitado[i]) {
				ordenarTopologicoRecursivo(visitado, i);
				}
				}
				}
				System.out.print(vertice + "\t");
				}
		
		public void ordenarTopologico() {
			boolean[] visitado = new boolean[matrizAdjacencias.length];
			for (int vertice = 0 ; vertice < matrizAdjacencias.length ; vertice++) {
				if (! visitado[vertice]) {
					ordenarTopologicoRecursivo(visitado, vertice);
					
				}
			}
			System.out.println();
			
		}

}
