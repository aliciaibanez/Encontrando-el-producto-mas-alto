package productomasalto;

import java.util.ArrayList;

public class Actividad4343 {
	private int[] serie;
	ArrayList<Integer> serieLista = new ArrayList<>();

	public Actividad4343(String serieNumericaDeOrigen) {
		char[] numerosSeparados = serieNumericaDeOrigen.toCharArray();
		serie = new int[numerosSeparados.length];
		for (int i = 0; i < numerosSeparados.length; i++) {
			serie[i] = Character.getNumericValue(numerosSeparados[i]);
		}

		for (int numero : serie) {
			serieLista.add(numero);
		}
		// Ahora ya tengo un ArrayList serieLista con cada numero se serie

	}

	public long encontrarProductoMasAlto(int cantidadNumerosConsecutivos) {

		if (cantidadNumerosConsecutivos > serieLista.size() || serieLista.isEmpty()
				|| cantidadNumerosConsecutivos <= 0) {
			return -1;
		}

		long productoMasAlto = 0;

		// si cantidadNumerosConsecutivos = 3,
		// i llega de 0 a 3 en primera vuelta,
		// 1 a 4 en segunda, 2 a 5 en tercera, etc
		for (int i = 0; i <= serieLista.size() - cantidadNumerosConsecutivos; i++) {
			long producto = 1;

			// sobre la serie de 0 a 3, itero por i+j,
			// o sea 0+0, 0+1,0+2.

			for (int j = 0; j < cantidadNumerosConsecutivos; j++) {
				producto *= serieLista.get(i + j);
			}
			if (producto > productoMasAlto) {
				productoMasAlto = producto;
			}
			// ahora i = 1, etc.
		}

		return productoMasAlto;
	}

}