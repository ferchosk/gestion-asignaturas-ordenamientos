/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package asignaturas;

/**
 *
 * @author fercho
 */
public class RegistroAsignaturas {

    private Asignatura[] vector;
    private int n;

    public RegistroAsignaturas(int n) {
        this.n = n;
        vector = new Asignatura[n];
    }

    public void setAsignatura(int pos, Asignatura a) {
        vector[pos] = a;
    }

    public Asignatura getAsignatura(int pos) {
        return vector[pos];
    }

    public int getN() {
        return n;
    }

    public void cambiar(int p1, int p2) {
        Asignatura temp = vector[p1];
        vector[p1] = vector[p2];
        vector[p2] = temp;
    }

    // 🔵 Selección por créditos (mayor a menor)
    public void ordenarPorCreditosSeleccion() {
        for (int i = 0; i < n; i++) {
            int posMayor = i;
            for (int j = i + 1; j < n; j++) {
                if (vector[j].getCreditos() > vector[posMayor].getCreditos()) {
                    posMayor = j;
                }
            }
            cambiar(i, posMayor);
        }
    }

    // 🟡 Shell por nombre (alfabético)
    public void ordenarPorNombreShell() {
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                for (int j = i - gap; j >= 0; j -= gap) {
                    if (vector[j].getNombre()
                            .compareToIgnoreCase(vector[j + gap].getNombre()) > 0) {
                        cambiar(j, j + gap);
                    }
                }
            }
        }
    }

    // 🔴 Burbuja por código (menor a mayor)
    public void ordenarPorCodigoBurbuja() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - 1; j++) {
                if (vector[j].getCodigo() > vector[j + 1].getCodigo()) {
                    cambiar(j, j + 1);
                }
            }
        }
    }

    public String listar() {
        String s = "";
        for (int i = 0; i < n; i++) {
            s += vector[i].toString() + "\n";
        }
        return s;
    }
}