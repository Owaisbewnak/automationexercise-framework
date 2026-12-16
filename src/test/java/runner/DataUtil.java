package runner;

import java.io.File;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class DataUtil {

    public int getDataSets(String filePath, String dataflag) throws Exception {
        JSONParser parser = new JSONParser();
        JSONObject json = (JSONObject) parser.parse(new FileReader(filePath));
        JSONArray testDataSet = (JSONArray) json.get("testdata");
        if (testDataSet == null) return -1;

        for (Object obj : testDataSet) {
            JSONObject testData = (JSONObject) obj;
            String dataFlag = (String) testData.get("flag");
            if (dataFlag != null && dataFlag.equalsIgnoreCase(dataflag)) {
                JSONArray dataSets = (JSONArray) testData.get("data");
                return dataSets == null ? 0 : dataSets.size();
            }
        }
        return -1;
    }

    public JSONObject getTestData(String filePath, String dataflag, int iterationNumber) throws Exception {
        JSONParser parser = new JSONParser();
        JSONObject json = (JSONObject) parser.parse(new FileReader(filePath));
        JSONArray testDataSet = (JSONArray) json.get("testdata");
        if (testDataSet == null) return null;

        for (Object obj : testDataSet) {
            JSONObject testData = (JSONObject) obj;
            String dataFlag = (String) testData.get("flag");
            if (dataFlag != null && dataFlag.equalsIgnoreCase(dataflag)) {
                JSONArray dataSets = (JSONArray) testData.get("data");
                if (dataSets == null || iterationNumber < 0 || iterationNumber >= dataSets.size()) {
                    return null;
                }
                return (JSONObject) dataSets.get(iterationNumber);
            }
        }
        return null;
    }

    public Map<String, String> loadClassMethods() throws Exception {
        Map<String, String> classMethodMap = new HashMap<>();
        String classPath = System.getProperty("user.dir")
                + "/src/test/resources/projectJSONs/classmethods.json";
        JSONParser parser = new JSONParser();
        JSONObject classJSON = (JSONObject) parser.parse(new FileReader(new File(classPath)));
        JSONArray classDetails = (JSONArray) classJSON.get("classdetails");

        for (Object obj : classDetails) {
            JSONObject classDetail = (JSONObject) obj;
            String className = (String) classDetail.get("class");
            JSONArray methods = (JSONArray) classDetail.get("methods");
            if (methods == null) continue;
            for (Object m : methods) {
                classMethodMap.put((String) m, className);
            }
        }
        return classMethodMap;
    }
}