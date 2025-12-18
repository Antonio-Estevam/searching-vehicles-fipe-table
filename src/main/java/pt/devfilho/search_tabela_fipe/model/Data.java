package pt.devfilho.search_tabela_fipe.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)

public record Data(
        @JsonAlias("codigo") String cod,
        @JsonAlias("nome") String name
) {
}
