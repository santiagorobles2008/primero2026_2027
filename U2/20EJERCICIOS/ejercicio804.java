import java.util.Scanner;

public class ejercicio804 {

    //FUNCION QUE LEE UN NUMERO SI EL USUARIO ESCRIBE OTRA COSA DEVUELVE MENOS UNO QUE ES INVALIDO EN TODOS LOS RANGOS


    public int leerNumero(Scanner sc) {
        int numero = -1;
        if (sc.hasNextInt()) {
            numero = sc.nextInt();
        } else {
            sc.next();
        }
        return numero;
    }

    //FUNCION PARA CLASIFICAR SEGUN EL PROMEDIO DEL PACIENTE


    public String clasificar(float promedio) {
        String texto;
        if (promedio <= 25) {
            texto = "Bajo";
        } else if (promedio <= 50) {
            texto = "Medio";
        } else if (promedio <= 75) {
            texto = "Alto";
        } else {
            texto = "Crítico";
        }
        return texto;
    }

    //FUNCION PARA EL PORCENTAJE SIN DIVISION ENTRE 0

    public float porcentaje(int parte, int base) {
        float resultado = 0.0f;
        if (base > 0) {
            resultado = parte * 100.0f / base;
        }
        return resultado;
    }

    //FUNCION PRINCIPAL

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ejercicio804 hospital = new ejercicio804();

        //DECLARAMOS VARIABLES
        int opcion = 0;
        int pacientes = 0;
        int prioridad = 0;
        int validos = 0;
        int rechazados = 0;
        int total = 0;
        int suma_general = 0;
        int mayor = 0;
        int menor = 0;
        int prioritarios_general = 0;
        int inmediatas = 0;
        int bajo = 0;
        int medio = 0;
        int alto = 0;
        int critico = 0;
        int suma_partes = 0;
        int suma_grupo = 0;
        int rechazados_grupo = 0;
        int prioritarios_grupo = 0;
        int mayor_grupo = 0;
        int menor_grupo = 0;
        int paciente_mayor = 0;
        int suma_paciente_mayor = 0;
        int paciente_menor = 0;
        int suma_paciente_menor = 0;
        float promedio = 0.0f;
        float promedio_grupo = 0.0f;
        boolean hay_datos = false;
        boolean mostrar = false;
        boolean salir = false;
        String confirmar = "";

        //CICLO DO PARA EL MENU

        do {
            mostrar = false;
            System.out.println("----MENÚ SISTEMA HOSPITALARIO -----");
            System.out.println("1. Procesar un nuevo lote de pacientes");
            System.out.println("2. Consultar el informe general");
            System.out.println("3. Finalizar");
            opcion = hospital.leerNumero(sc);

            //SE VALIDA QUE LAS OPCIONES INGRESADAS POR EL USUARIO SEAN VALIDAS

            while (opcion < 1 || opcion > 3) {
                System.out.println("Dato inválido. Debe estar entre 1 y 3.");
                opcion = hospital.leerNumero(sc);
            }

            //SWITCH PARA LA OPCION ELEGIDA

            switch (opcion) {
                case 1:
                    //REINICIO DE ACUMULADORES Y CONTADORES
                    suma_general = 0;
                    validos = 0;
                    rechazados = 0;
                    total = 0;
                    prioritarios_general = 0;
                    inmediatas = 0;
                    suma_partes = 0;
                    bajo = 0;
                    medio = 0;
                    alto = 0;
                    critico = 0;
                    mayor = 0;
                    menor = 101;

                    System.out.println("¿Cuántos pacientes va a procesar? Ingrese (1 a 10)");
                    pacientes = hospital.leerNumero(sc);

                    //VALIDA QUE LOS DATOS INGRESADOS SEAN CORRECTOS
                    while (pacientes < 1 || pacientes > 10) {
                        System.out.println("Dato inválido. Debe estar entre 1 y 10.");
                        pacientes = hospital.leerNumero(sc);
                    }

                    //CICLO QUE RECORRE A LOS PACIENTES
                    for (int g = 1; g <= pacientes; g++) {
                        suma_grupo = 0;
                        rechazados_grupo = 0;
                        prioritarios_grupo = 0;
                        mayor_grupo = 0;
                        menor_grupo = 101;
                        System.out.println("--- Paciente " + g + " ---");

                        //CICLO QUE RECORRE LOS REGISTROS
                        for (int r = 1; r <= 8; r++) {
                            System.out.println("Paciente " + g + " | Registro " + r + " (nivel de prioridad en puntos, 1-100):");
                            prioridad = hospital.leerNumero(sc);
                            total = total + 1;

                            //VALIDA QUE LA PRIORIDAD ESTE DENTRO DEL RANGO CORRECTO
                            while (prioridad < 1 || prioridad > 100) {
                                System.out.println("Dato inválido. Debe estar entre 1 y 100.");
                                rechazados = rechazados + 1;
                                rechazados_grupo = rechazados_grupo + 1;
                                total = total + 1;
                                prioridad = hospital.leerNumero(sc);
                            }

                            validos = validos + 1;
                            suma_general = suma_general + prioridad;
                            suma_grupo = suma_grupo + prioridad;

                            //ACTUALIZACION DEL VALOR MAYOR Y MENOR
                            if (prioridad > mayor) {
                                mayor = prioridad;
                            }
                            if (prioridad < menor) {
                                menor = prioridad;
                            }
                            if (prioridad > mayor_grupo) {
                                mayor_grupo = prioridad;
                            }
                            if (prioridad < menor_grupo) {
                                menor_grupo = prioridad;
                            }

                            //IF PARA CUANDO LA ATENCION SEA PRIORITARIA

                            if (prioridad > 50) {
                                prioritarios_general = prioritarios_general + 1;
                                prioritarios_grupo = prioritarios_grupo + 1;
                                System.out.println("Atención prioritaria");
                            } else {
                                System.out.println("Atención programable");
                            }

                            //CLASIFICACION DEL REGISTRO SEGUN LA PRIORIDAD
                            if (prioridad <= 25) {
                                bajo = bajo + 1;
                            } else if (prioridad <= 50) {
                                medio = medio + 1;
                            } else if (prioridad <= 75) {
                                alto = alto + 1;
                            } else {
                                critico = critico + 1;

                                //DEPENDE DEL VALOR Y DEL ESTADO DEL PACIENTE
                                if (prioridad > 90) {
                                    inmediatas = inmediatas + 1;
                                    System.out.println("Alerta! requiere atención inmediata");
                                } else if (prioritarios_grupo >= 3) {
                                    System.out.println("Alerta! paciente con prioridad elevada reiterada");
                                } else {
                                    System.out.println("Prioridad crítica en observación");
                                }
                            }
                        }

                        //INFORME PARCIAL POR PACIENTE
                        promedio_grupo = (float) suma_grupo / 8;
                        System.out.println("--- Informe parcial paciente " + g + " ---");
                        System.out.println("Total: " + suma_grupo + " | Promedio: " + promedio_grupo + " | Rechazados: " + rechazados_grupo);
                        System.out.println("Mayor: " + mayor_grupo + " | Menor: " + menor_grupo + " | Prioritarios: " + prioritarios_grupo);
                        System.out.println("Clasificación del paciente: " + hospital.clasificar(promedio_grupo));

                        //COMPARACION ENTRE PACIENTES

                        suma_partes = suma_partes + suma_grupo;
                        if (g == 1 || suma_grupo > suma_paciente_mayor) {
                            paciente_mayor = g;
                            suma_paciente_mayor = suma_grupo;
                        }
                        if (g == 1 || suma_grupo < suma_paciente_menor) {
                            paciente_menor = g;
                            suma_paciente_menor = suma_grupo;
                        }
                    }

                    hay_datos = true;
                    mostrar = true;
                    break;

                 //EN CASO DE QUE NO SE HAYA INGRESADO LOS DATOS
                case 2:
                    if (hay_datos) {
                        mostrar = true;
                    } else {
                        System.out.println("Aún no hay resultados. Procese un lote con la opción 1.");
                    }
                    break;

                default:
                    System.out.println("¿Seguro que desea finalizar? (Si/No)");
                    confirmar = sc.next();
                    if (confirmar.equalsIgnoreCase("Si")) {
                        salir = true;
                    }
                    break;
            }

            //SE PRESENTA EL INFORME GENERAL AL USUARIO
            
            if (mostrar) {
                if (validos > 0) {
                    promedio = (float) suma_general / validos;
                } else {
                    promedio = 0;
                }

                System.out.println("------INFORME GENERAL----");
                System.out.println("Pacientes: " + pacientes + " | Total procesado: " + total);
                System.out.println("Registros válidos: " + validos + " | Rechazados: " + rechazados);
                System.out.println("Total de puntos: " + suma_general + " | Promedio: " + promedio);
                System.out.println("Mayor: " + mayor + " | Menor: " + menor);
                System.out.println("Registros prioritarios (>50): " + prioritarios_general + " | Atenciones inmediatas (>90): " + inmediatas);
                System.out.println("Bajo: " + bajo + " (" + hospital.porcentaje(bajo, validos) + "%)");
                System.out.println("Medio: " + medio + " (" + hospital.porcentaje(medio, validos) + "%)");
                System.out.println("Alto: " + alto + " (" + hospital.porcentaje(alto, validos) + "%)");
                System.out.println("Crítico: " + critico + " (" + hospital.porcentaje(critico, validos) + "%)");
                System.out.println("Rechazados sobre el total procesado: " + hospital.porcentaje(rechazados, total) + "%");
                System.out.println("Clasificación final: " + hospital.clasificar(promedio));
                System.out.println("Paciente con más puntos: " + paciente_mayor + " (" + suma_paciente_mayor + ")");
                System.out.println("Paciente con menos puntos: " + paciente_menor + " (" + suma_paciente_menor + ")");
                if (suma_partes == suma_general && validos == pacientes * 8) {
                    System.out.println("Verificación: parciales = generales");
                } else {
                    System.out.println("Verificación: inconsistencia");
                }
            }
        } while (!salir);

        System.out.println("Programa finalizado");
        sc.close();
    }
}