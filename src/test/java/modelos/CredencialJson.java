package modelos;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

//ESTA CLASE ME HACE UNA PLANTILLA PARA QUE SE PARSEEN LOS DATOS DEL JSON A MAP
public class CredencialJson {
    @JsonProperty("credentials")
    private Map<String, Credencial> mapCredenciales;

    public Map<String, Credencial> getMapCredenciales() {
        return mapCredenciales;
    }
}




