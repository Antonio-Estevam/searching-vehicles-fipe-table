package pt.devfilho.search_tabela_fipe.main;

import pt.devfilho.search_tabela_fipe.model.Data;
import pt.devfilho.search_tabela_fipe.model.ModelsVeiculos;
import pt.devfilho.search_tabela_fipe.service.ConsumingApi;
import pt.devfilho.search_tabela_fipe.service.DataConvert;

import java.util.Comparator;
import java.util.Scanner;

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

        System.out.println("Informe o codigo da maraca desejada;");
        var brandCod = input.nextLine();

        webAddress = webAddress+ "/" + brandCod + "/modelos";
        json = consumingApi.getData(webAddress);
        var modelList = convert.getData(json, ModelsVeiculos.class);
        System.out.println("\n Modelos dessa marca: ");
        modelList.models().stream()
                .sorted(Comparator.comparing(Data::cod))
                .forEach(System.out::println);
    }
}
