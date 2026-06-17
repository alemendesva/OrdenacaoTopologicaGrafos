
public class PrincipalDigrafo {
	public static void main(String[] args) {
		Digrafo objDigrafo = new Digrafo(8);

		objDigrafo.construir(false);
		
		objDigrafo.ordenarTopologico();
	}

}
