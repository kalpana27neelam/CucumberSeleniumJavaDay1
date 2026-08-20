package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    static{
        try{
            String configFilePath="./src/test/resources/configurations/config.properties";
            FileInputStream fis=new FileInputStream(configFilePath);
            prop=new Properties();
            prop.load(fis);
            fis.close();

        }catch(Exception e)
        {
            System.out.println("Error message :"+e.getMessage());
        }
    }

    public static String getPropertyValue(String key)
    {
        //geting properties value from system runtime ..mvn test -Dkey="hi"
        String systemPropertyValue=System.getProperty(key);
        if (systemPropertyValue!=null)
        {
            return systemPropertyValue;
        }
        String value=prop.getProperty(key);
        if (value==null)
        {
            throw new RuntimeException("key :"+key+" is missing the properties file. please check");
        }
        return value;
    }
}
