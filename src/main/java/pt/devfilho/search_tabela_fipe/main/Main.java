package pt.devfilho.search_tabela_fipe.main;

import pt.devfilho.search_tabela_fipe.model.Data;
import pt.devfilho.search_tabela_fipe.model.ModelsVeiculos;
import pt.devfilho.search_tabela_fipe.model.DataVehicle;
import pt.devfilho.search_tabela_fipe.service.ConsumingApi;
import pt.devfilho.search_tabela_fipe.service.DataConvert;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    private String option;
    private final String BASEURL = "https://parallelum.com.br/fipe/api/v1/";
    private  String searchFor = "/marcas";

    Scanner input = new Scanner(System.in);
    ConsumingApi consumingApi = new ConsumingApi();
    private DataConvert convert = new DataConvert();
    String menu = "**********OPÇÕES**********\n Carros \n Motos \n Caminões \n" +
                " ************************* \n  Digite a opção desejada";

    String webAddress;

    public void showMenu() {
        System.out.println(menu);
        option = input.nextLine();
        option = option.toLowerCase();

        if (option.contains("carr")){
                        webAddress = BASEURL+"/carros"+searchFor;
        } else if (option.contains("mot")){
                        webAddress = BASEURL+"/motos"+searchFor;
        } else {
            webAddress = BASEURL+"/caminhoes"+searchFor;
        }

        var json = consumingApi.getData(webAddress);
        var brands = convert.getList(json, Data.class);

        brands.stream()
                .sorted(Comparator.comparing(Data::cod))
                .forEach(System.out::println);

        System.out.println("Informe o codigo da maraca desejada:");
        var brandCod = input.nextLine();
        webAddress = webAddress+ "/" + brandCod + "/modelos";
        json = consumingApi.getData(webAddress);
        var modelList = convert.getData(json, ModelsVeiculos.class);
        System.out.println("\n Modelos dessa marca: ");
        modelList.models().stream()
                .sorted(Comparator.comparing(Data::cod))
                .forEach(System.out::println);

        System.out.println("Informe um trecho do nome do veiculo a ser buscado:");
        var nameVehicle = input.nextLine();

        List<Data> modelsFiltred = modelList.models().stream()
                .filter(m -> m.name().toLowerCase().contains( nameVehicle.toLowerCase()))
                .collect(Collectors.toList());

        System.out.println("\nModelos filtrados");
        modelsFiltred.forEach(System.out::println);

        System.out.println("Informe o codigo do veiculo a ser buscado:");
        var codVehicle = input.nextLine();

        webAddress = webAddress+ "/" + codVehicle + "/anos";
        json = consumingApi.getData(webAddress);

        var year = convert.getList(json, Data.class);

        year.stream()
                .sorted(Comparator.comparing(Data::cod))
                .forEach(System.out::println);

        List<DataVehicle> vehicles = new ArrayList<>();

        for (int i = 0; i < year.size(); i++){
            var addrasYear = webAddress+ "/"+year.get(i).cod();
            json = consumingApi.getData(addrasYear);
            DataVehicle vehicle = convert.getData(json, DataVehicle.class);
           vehicles.add(vehicle);
        }

        System.out.println("\nTodos os veículos filtrados com avaliação por ano:");
        vehicles.forEach(System.out::println);
    }
}
