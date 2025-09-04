import accidentes.Carro;
import accidentes.Dueno;
import accidentes.Incidente;
import accidentes.Marca;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static void MostrarMenu(){
        System.out.println("----------Seleccione una opción---------");
        System.out.println("1. Añadir Carro");
        System.out.println("2. Añadir Marca");
        System.out.println("3. Añadir Dueño");
        System.out.println("4. Añadir Incidente");
        System.out.println("5. Asignar Marca a carro");
        System.out.println("6. Vincular carro a dueño");
        System.out.println("7. Vincular dueño a incidente");
        System.out.println("8. Averiguar la marca más vendida");
        System.out.println("9. Averiguar la marca con más incidentes");
        System.out.println("10. Averiguar el país de origen más común");
        System.out.println("11. Mostrar incidentes por dueño");
        System.out.println("12. Salir");

    }
    static void MarcaMasVentas(){
        ArrayList<Marca> marcas = new ArrayList<>();
        ArrayList<Carro> carros = new ArrayList<Carro>();
        int[] mrcs = new int[marcas.size()];
        int maxm = 0;
        for (int i = 0; i<marcas.size(); i++){
            for (int j = 0; j<carros.size(); j++){
                if (carros.get(j).getMarca().equals(marcas.get(i))){
                    mrcs[i] = j;

                }
            }
            if (mrcs[i]>maxm){
                maxm = mrcs[i];
            }
        }
        if(maxm==mrcs[0]){
            System.out.println("La marca con más ventas es: "+marcas.get(0).getNombre());
        } else if(maxm==mrcs[1]){
            System.out.println("La marca con más ventas es: "+marcas.get(1).getNombre());
        }  else if(maxm==mrcs[2]){
            System.out.println("La marca con más ventas es: "+marcas.get(2).getNombre());
        }
    }

    static void MarcaMasIncidentes(){
        ArrayList<Marca> marcas = new ArrayList<>();
        ArrayList<Carro> carros = new ArrayList<>();
        ArrayList<Incidente> incidentes = new ArrayList<>();
        ArrayList<Dueno> duenos = new ArrayList<>();
        int[] mr = new int[marcas.size()];
        int maxIn = 0;
        for (int i = 0; i<incidentes.size(); i++){
            if (duenos.get(i).getIncidentes()!=null){
                for (int j = 0; j<duenos.get(i).getCarros().size(); j++){
                    for (int k = 0; k<marcas.size(); k++){
                        if (duenos.get(i).getCarros().get(j).getMarca().equals(marcas.get(k))){
                            mr[k] = i;
                            if (mr[k] > maxIn){
                                maxIn = mr[k];
                            }
                        }
                    }
                }
            }

        }
        if(maxIn==mr[0]){
            System.out.println("La marca con más incidentes es: "+marcas.get(0).getNombre());
        } else if(maxIn==mr[1]){
            System.out.println("La marca con más incidentes es: "+marcas.get(1).getNombre());
        }  else if(maxIn==mr[2]){
            System.out.println("La marca con más incidentes es: "+marcas.get(2).getNombre());
        }
    }

    static void paisMasComun(){
        ArrayList<Marca> marcas = new ArrayList<>();
        ArrayList<Carro> carros = new ArrayList<>();
        int[] pp = new int[marcas.size()];
        int maxP = 0;
        int[] conP=new int[marcas.size()];
        for (int i = 0; i<marcas.size(); i++){
            for (int j = 0; j<carros.size(); j++){
                if (carros.get(j).getMarca().getPais().equals(marcas.get(i).getPais())){
                    pp[i] = j;
                    conP[i]++;
                }
            }
            if (pp[i]>maxP){
                maxP = pp[i];
            }
        }
        if(maxP==pp[0]){
            System.out.println("El país de origen más común es: "+marcas.get(0).getPais()+", con "+conP[0]+" carros");
        } else if(maxP==pp[1]){
            System.out.println("El país de origen más común es: "+marcas.get(1).getPais()+", con "+conP[1]+" carros");
        }  else if(maxP==pp[2]){
            System.out.println("El país de origen más común es: "+marcas.get(2).getPais()+", con "+conP[2]+" carros");
        }

    }

    static void incidentesDueno(){
        ArrayList<Incidente> incidentes = new ArrayList<>();
        ArrayList<Dueno> duenos = new ArrayList<>();
        for (int i = 0; i<duenos.size(); i++){
            System.out.println(duenos.get(i).getNombre()+": "+duenos.get(i).getIncidentes());
        }
    }

    public static void main(String[] args) {
        //todo menu y las consultas
        Scanner scan = new Scanner(System.in);
        ArrayList<Carro> carroos = new ArrayList<Carro>();

        Carro carro = new Carro("AAA000","2030", 1984);
        Carro carro2 = new Carro("AAA001","2031",1983);
        Carro carro3 = new Carro("AAA002","2032",1982);
        Carro carro4 = new Carro("ZZZ999", "1904",2015);
        Carro carro5 = new Carro("ZZZ998", "1903",2016);
        Carro carro6 = new Carro("NNN555", "2001",2000);
        carroos.add(carro);
        carroos.add(carro2);
        carroos.add(carro3);
        carroos.add(carro4);
        carroos.add(carro5);
        carroos.add(carro6);


        Marca marca1 = new Marca(123,"jaguar","UK");
        Marca marca2 = new Marca(321, "toyota", "Japón");
        Marca marca3 = new Marca(666, "bentley", "UK");

        marca1.agregarCarro(carro);
        marca1.agregarCarro(carro2);
        marca1.agregarCarro(carro3);
        marca2.agregarCarro(carro4);
        marca2.agregarCarro(carro5);
        marca3.agregarCarro(carro6);
        ArrayList<Marca> marcaas = new ArrayList<>();
        marcaas.add(marca1);
        marcaas.add(marca2);
        marcaas.add(marca3);

        Dueno dueno1 = new Dueno(1036449848L, "Juan", "Atehortua", "3101234567");
        Dueno dueno2 = new Dueno(8489446301L, "Nauj", "Autroheta", "3107654321");
        Dueno dueno3 = new Dueno(12345678L, "Tony", "Stark", "2129704133");
        ArrayList<Dueno> duenoos = new ArrayList<>();
        duenoos.add(dueno1);
        duenoos.add(dueno2);
        duenoos.add(dueno3);

        dueno1.vincularCarro(carro);
        dueno1.vincularCarro(carro3);
        dueno2.vincularCarro(carro2);
        dueno3.vincularCarro(carro4);
        dueno3.vincularCarro(carro5);
        dueno3.vincularCarro(carro6);

        Incidente incidente = new Incidente(111, "Exceso de velócidad", "19/6/2025", "3187522785");
        Incidente incidente1 = new Incidente(222, "desconocido", "11/09/2001", "3102371987");
        Incidente incidente2 = new Incidente(333, "Parquear en una intersección", "4/9/2025", "3101234567");
        ArrayList<Incidente> incidentees = new ArrayList<>();
        incidentees.add(incidente);
        incidentees.add(incidente1);
        incidentees.add(incidente2);

        dueno1.agregarIncidente(incidente);
        dueno2.agregarIncidente(incidente1);
        dueno3.agregarIncidente(incidente2);

        //1. a
        System.out.println("1. a) marca con más ventas");
        int[] nms = new int[marcaas.size()];
        int max = 0;
        for (int i = 0; i<marcaas.size(); i++){
            for (int j = 0; j<carroos.size(); j++){
                if (carroos.get(j).getMarca().equals(marcaas.get(i))){
                    nms[i] = j;

                }
            }
            if (nms[i]>max){
                max = nms[i];
            }
        }
        if(max==nms[0]){
            System.out.println("La marca con más ventas es: "+marcaas.get(0).getNombre());
        } else if(max==nms[1]){
            System.out.println("La marca con más ventas es: "+marcaas.get(1).getNombre());
        }  else if(max==nms[2]){
            System.out.println("La marca con más ventas es: "+marcaas.get(2).getNombre());
        }

        //1. b
        System.out.println("\n"+"1. b) Marca con más incidentes");
        int[] m = new int[marcaas.size()];
        int maxInc = 0;
        for (int i = 0; i<incidentees.size(); i++){
            if (duenoos.get(i).getIncidentes()!=null){
                for (int j = 0; j<duenoos.get(i).getCarros().size(); j++){
                    for (int k = 0; k<marcaas.size(); k++){
                        if (duenoos.get(i).getCarros().get(j).getMarca().equals(marcaas.get(k))){
                            m[k] = i;
                            if (m[k] > maxInc){
                                maxInc = m[k];
                            }
                        }
                    }
                }
            }

        }
        if(maxInc==m[0]){
            System.out.println("La marca con más incidentes es: "+marcaas.get(0).getNombre());
        } else if(maxInc==m[1]){
            System.out.println("La marca con más incidentes es: "+marcaas.get(1).getNombre());
        }  else if(maxInc==m[2]){
            System.out.println("La marca con más incidentes es: "+marcaas.get(2).getNombre());
        }

        //1.c
        System.out.println("\n"+"1. c) Pais de origen más común y cantidad");
        int[] nn = new int[marcaas.size()];
        int maxN = 0;
        int[] contP=new int[marcaas.size()];
        for (int i = 0; i<marcaas.size(); i++){
            for (int j = 0; j<carroos.size(); j++){
                if (carroos.get(j).getMarca().getPais().equals(marcaas.get(i).getPais())){
                    nn[i] = j;
                    contP[i]++;
                }
            }
            if (nn[i]>maxN){
                maxN = nn[i];
            }
        }
        if(maxN==nn[0]){
            System.out.println("El país de origen más común es: "+marcaas.get(0).getPais()+", con "+contP[0]+" carros");
        } else if(maxN==nn[1]){
            System.out.println("El país de origen más común es: "+marcaas.get(1).getPais()+", con "+contP[1]+" carros");
        }  else if(maxN==nn[2]){
            System.out.println("El país de origen más común es: "+marcaas.get(2).getPais()+", con "+contP[2]+" carros");
        }

        //1.d
        System.out.println("\n"+"1. c) Mostrar incidentes de cada dueño");

        for (int i = 0; i<duenoos.size(); i++){
            System.out.println(duenoos.get(i).getNombre()+": "+duenoos.get(i).getIncidentes());
        }

        //1.e
        System.out.println("\n"+"1. d) Menú para insertar datos y realizar consultas");
        int opcion=0;
        ArrayList<Marca> marcas = new ArrayList<>();
        ArrayList<Carro> carros = new ArrayList<>();
        ArrayList<Incidente> incidentes = new ArrayList<>();
        ArrayList<Dueno> duenos = new ArrayList<>();

        boolean salir = false;
        while (!salir){
            MostrarMenu();
            opcion = Integer.parseInt(scan.nextLine());
            switch (opcion){
                case 1:
                    System.out.println("Ingrese la placa del carro");
                    String placa = scan.nextLine();
                    System.out.println("Ingrese el modelo del carro");
                    String modelo = scan.nextLine();
                    System.out.println("Ingrese el año del carro");
                    int anioLanzamiento = Integer.parseInt(scan.nextLine());
                    Carro c = new Carro(placa, modelo, anioLanzamiento);
                    carros.add(c);
                    break;
                case 2:
                    System.out.println("Ingrese el id de la marca");
                    long idMarca = Long.parseLong(scan.nextLine());
                    System.out.println("Ingrese el nombre de la marca");
                    String nombreMarca = scan.nextLine();
                    System.out.println("Ingrese el pais de la marca");
                    String paisMarca = scan.nextLine();
                    Marca ma = new Marca(idMarca, nombreMarca, paisMarca);
                    marcas.add(ma);
                    break;
                case 3:
                    System.out.println("Ingrese la cedula del dueño");
                    long cedula = Long.parseLong(scan.nextLine());
                    System.out.println("Ingrese el nombre del dueño");
                    String nombre = scan.nextLine();
                    System.out.println("Ingrese el apellido del dueño");
                    String apellido = scan.nextLine();
                    System.out.println("Ingrese el teléfono del dueño");
                    String tel = scan.nextLine();
                    Dueno d = new Dueno(cedula, nombre, apellido, tel);
                    duenos.add(d);
                    break;
                case 4:
                    System.out.println("Ingrese el código del incidente");
                    long codigo = Long.parseLong(scan.nextLine());
                    System.out.println("Ingrese el tipo del incidente");
                    String tipoIncidente = scan.nextLine();
                    System.out.println("Ingrese la fecha del incidente");
                    String fechaIncidente = scan.nextLine();
                    System.out.println("Ingrese el telefono del incidente");
                    String telefono = scan.nextLine();
                    Incidente inc = new Incidente(codigo, tipoIncidente, fechaIncidente, telefono);
                    incidentes.add(inc);
                    break;
                case 5:
                    for (int i = 0; i < marcas.size(); i++){
                        System.out.println("Ingresar la placa del carro perteneciente a la marca: "+marcas.get(i).getNombre());
                        String placaa = scan.nextLine();
                        for (int j = 0; j < carros.size(); j++){
                            if (placaa.equals(carros.get(j).getPlaca())){
                                marcas.get(i).agregarCarro(carros.get(j));
                            }
                        }
                    }
                    break;
                case 6:
                    for (int i = 0; i < duenos.size(); i++){
                        System.out.println("Ingresar la placa del carro que se va a vincular");
                        String plac = scan.nextLine();
                        for (int j = 0; j<carros.size(); j++){
                            if (plac.equals(carros.get(j).getPlaca())){
                                duenos.get(i).vincularCarro(carros.get(j));
                            }
                        }
                    }
                    break;
                case 7:
                    for (int i = 0; i < duenos.size(); i++){
                    System.out.println("Ingresar código del incidente a ser vinculado con el dueño");
                    String cod = scan.nextLine();
                    for (int j = 0; j < incidentes.size(); j++){
                        if (cod.equals(incidentes.get(j).getCodigo())){
                            duenos.get(i).agregarIncidente(incidentes.get(j));
                        }
                    }
                    }
                    break;
                case 8:
                    MarcaMasVentas();
                    break;
                case 9:
                    MarcaMasIncidentes();
                    break;
                case 10:
                    paisMasComun();
                    break;
                case 11:
                    incidentesDueno();
                    break;
                case 12:
                    salir = true;
                    break;
                default:
                    System.out.println("Opcion no permitida");
                    break;
            }


        }












    }
}
