public class OrganizadorCatalogo {

    /**
     * TODO 1: Organizar el conjunto de datos de menor a mayor por codigo.
     * Implemente un algoritmo de ordenamiento de la Unidad 3
     * (por ejemplo, Insertion Sort, Selection Sort o Merge Sort)
     * apoyandose en compareTo(...).
     */
    public void ordenarPorCodigo(LoteProducto[] catalogo) {
        if (catalogo == null || catalogo.length <= 1) {
            return;
        }
        for (int i = 1; i < catalogo.length; i++) {
            LoteProducto actual = catalogo[i];
            int j = i - 1;
            while (j >= 0 && catalogo[j].compareTo(actual) > 0) {
                catalogo[j + 1] = catalogo[j];
                j--;
            }
            catalogo[j + 1] = actual;
        }
    }

    /**
     * TODO 2: Aplicar busqueda binaria sobre el conjunto previamente ordenado.
     * Retorne el indice del lote cuyo codigo coincida con codigoBuscado,
     * o -1 si no existe en el arreglo.
     */
    public int buscarPorCodigoBinaria(LoteProducto[] catalogoOrdenado, int codigoBuscado) {
        if (catalogoOrdenado == null || catalogoOrdenado.length == 0) {
            return -1;
        }
        int inicio = 0;
        int fin = catalogoOrdenado.length - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            int codigoMedio = catalogoOrdenado[medio].getCodigo();

            if (codigoMedio == codigoBuscado) {
                return medio;
            } else if (codigoMedio < codigoBuscado) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return -1;
    }
}
