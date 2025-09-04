public class FP_RegistroTemperaturas {

    public static void main(String[] args) {

        // Ciudades, días y semanas
        String[] ciudades = {"Santo Domingo de los Tsáchilas", "Zamora-Chinchipe"};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        int numSemanas = 2;

        // Matriz 3D [ciudad][día][semana]
        double[][][] temperaturas = new double[ciudades.length][dias.length][numSemanas];

        // Temperaturas aproximadas (°C)
        double[][] santoDomingo = {
            {25, 26, 24.5, 26, 25.5, 26, 25.8}, // Semana 1
            {26, 25.5, 26, 26.2, 25.7, 26, 26.1} // Semana 2
        };

        double[][] zamora = {
            {22, 22.5, 23, 22.8, 23, 22.7, 22.9}, // Semana 1
            {23, 23.1, 23.3, 23, 23.2, 23.1, 23.3} // Semana 2
        };

        // Llenar matriz con los datos
        for (int s = 0; s < numSemanas; s++) {
            for (int d = 0; d < dias.length; d++) {
                temperaturas[0][d][s] = santoDomingo[s][d];
                temperaturas[1][d][s] = zamora[s][d];
            }
        }

        // Calcular y mostrar promedio por ciudad y semana
        for (int c = 0; c < ciudades.length; c++) {
            System.out.println("Ciudad: " + ciudades[c]);
            for (int s = 0; s < numSemanas; s++) {
                double suma = 0;
                for (int d = 0; d < dias.length; d++) {
                    suma += temperaturas[c][d][s];
                }
                double promedio = suma / dias.length;
                System.out.printf("  Semana %d - Promedio: %.2f °C%n", (s + 1), promedio);
            }
            System.out.println();
        }
    }
}
