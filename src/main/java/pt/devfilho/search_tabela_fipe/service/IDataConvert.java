package pt.devfilho.search_tabela_fipe.service;

import java.util.List;

public interface IDataConvert {
    <T> T getData(String json, Class<T> tclass);
    <T> List<T> getList(String json, Class<T> tclass);

}
