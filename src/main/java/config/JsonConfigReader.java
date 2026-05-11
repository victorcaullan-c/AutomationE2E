package config;

import io.cucumber.core.internal.com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;


public class JsonConfigReader {
    private static final String JSON_PATH="src/test/resources/testdata/users.json";


    public static ConfigTestData getTestData(){
       ObjectMapper mapper= new ObjectMapper();
       try {
            return mapper.readValue(new File(JSON_PATH), ConfigTestData.class);

       }catch (IOException exception){
           throw new RuntimeException("No se pudo leer el archivo json " + JSON_PATH, exception);
       }
   }


}
