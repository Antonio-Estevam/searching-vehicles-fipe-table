package pt.devfilho.search_tabela_fipe.service;

import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.type.CollectionType;

import java.util.Collections;
import java.util.List;

public class DataConvert implements IDataConvert {
    private ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T getData(String json, Class<T> tclass) {
        try {
            return mapper.readValue(json, tclass);
        } catch (JacksonException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public <T> List<T> getList(String json, Class<T> tclass) {
        CollectionType list = mapper.getTypeFactory()
                .constructCollectionType(List.class, tclass);
        try {
        return mapper.readValue(json, list);
        }catch (RuntimeException ex){
            throw  new RuntimeException(ex);
        }
    }
}
