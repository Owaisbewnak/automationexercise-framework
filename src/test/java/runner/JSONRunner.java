package runner;

import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JSONRunner {

    public static void main(String[] args) throws Exception {
        Map<String, String> classMethods = new DataUtil().loadClassMethods();

        String classPath = System.getProperty("user.dir")
                + "/src/test/resources/projectJSONs/testconfig.json";
        JSONParser parser = new JSONParser();
        JSONObject classJSON = (JSONObject) parser.parse(new FileReader(new File(classPath)));

        String parallelSuites = (String) classJSON.get("parallelsuites");
        JSONArray testSuites = (JSONArray) classJSON.get("testsuites");

        TestNGRunner testNG = new TestNGRunner(Integer.parseInt(parallelSuites));

        for (Object suiteObj : testSuites) {
            JSONObject testSuite = (JSONObject) suiteObj;
            String runMode = (String) testSuite.get("runmode");
            if (runMode == null || !runMode.equalsIgnoreCase("Yes")) continue;

            String suiteName = (String) testSuite.get("name");
            String parallelTests = (String) testSuite.get("paralleltests");
            String testdatajsonfile = (String) testSuite.get("testdatajsonfile");
            String suiteFilename = (String) testSuite.get("suitefilename");

            boolean pTest = "Yes".equalsIgnoreCase(parallelTests);
            testNG.createSuite(suiteName, pTest);
            testNG.addListener("listner.MyTestNGListener");
            System.out.println("Execution Test Suite --- " + suiteName);

            String suitePath = System.getProperty("user.dir")
                    + "/src/test/resources/projectJSONs/" + suiteFilename;
            JSONObject suiteJson = (JSONObject) parser.parse(new FileReader(new File(suitePath)));
            JSONArray suiteTestCases = (JSONArray) suiteJson.get("testcases");

            for (Object testCaseObj : suiteTestCases) {
                JSONObject suiteTestCase = (JSONObject) testCaseObj;
                JSONArray parameterNames = (JSONArray) suiteTestCase.get("parameternames");
                JSONArray executions = (JSONArray) suiteTestCase.get("executions");

                for (Object execObj : executions) {
                    JSONObject testCase = (JSONObject) execObj;
                    String execRunMode = (String) testCase.get("runmode");
                    if (execRunMode != null && !execRunMode.equalsIgnoreCase("Yes")) continue;

                    String executionName = (String) testCase.get("executionname");
                    String dataFlag = (String) testCase.get("dataflag");

                    String testDataJSONPath = System.getProperty("user.dir")
                            + "/src/test/resources/projectJSONs/" + testdatajsonfile;
                    int dataSets = new DataUtil().getDataSets(testDataJSONPath, dataFlag);
                    if (dataSets <= 0) {
                        System.out.println("No datasets for flag " + dataFlag + ", skipping " + executionName);
                        continue;
                    }

                    for (int dataSetID = 0; dataSetID < dataSets; dataSetID++) {
                        JSONArray parameterValues = (JSONArray) testCase.get("parametervalues");
                        JSONArray methods = (JSONArray) testCase.get("methods");

                        System.out.println("Execution Test Case :: " + executionName
                                + " [DataSet " + (dataSetID + 1) + "]");
                        testNG.addTest(suiteName + " : " + executionName + " " + (dataSetID + 1));

                        if (parameterNames != null && parameterValues != null) {
                            for (int p = 0; p < parameterNames.size(); p++) {
                                testNG.addTestParameter((String) parameterNames.get(p),
                                        (String) parameterValues.get(p));
                            }
                        }
                        testNG.addTestParameter("testdatajsonfile", testDataJSONPath);
                        testNG.addTestParameter("dataflag", dataFlag);
                        testNG.addTestParameter("dataSetID", String.valueOf(dataSetID));
                        testNG.addTestParameter("suiteName", suiteName);

                        List<String> includeMethods = new ArrayList<String>();
                        if (methods != null) {
                            for (int methodId = 0; methodId < methods.size(); methodId++) {
                                String methodName = (String) methods.get(methodId);
                                String className = classMethods.get(methodName);
                                if (className == null) {
                                    throw new RuntimeException(
                                            "Method not mapped in classmethods.json: " + methodName);
                                }
                                if (methodId == methods.size() - 1) {
                                    includeMethods.add(methodName);
                                    testNG.addTestClass(className, includeMethods);
                                    includeMethods = new ArrayList<String>();
                                } else {
                                    String nextMethod = (String) methods.get(methodId + 1);
                                    String nextClass = classMethods.get(nextMethod);
                                    if (!className.equals(nextClass)) {
                                        includeMethods.add(methodName);
                                        testNG.addTestClass(className, includeMethods);
                                        includeMethods = new ArrayList<String>();
                                    } else {
                                        includeMethods.add(methodName);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        testNG.run();
    }
}