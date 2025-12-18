package pt.devfilho.search_tabela_fipe.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DataVehicle(
        @JsonAlias("TipoVeiculo") Integer typeVehicle,
        @JsonAlias("Valor") String price,
        @JsonAlias("Marca") String mark,
        @JsonAlias("Modelo") String model,
        @JsonAlias("AnoModelo") Integer yearModel,
        @JsonAlias("Combustivel") String fuel,
        @JsonAlias("CodigoFipe") String codFipe,
        @JsonAlias("MesReferencia") String referenceMonth,
        @JsonAlias("SiglaCombustivel") char fuelAcronym
) {
}
