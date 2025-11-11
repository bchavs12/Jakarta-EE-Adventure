import org.json.JSONArray;
import org.json.JSONObject;

public class Main {
    public static void main(String[] args) {
        /* JSONArray METHODS */

        // 1. Adding Elements
        JSONArray jsonArray = new JSONArray();
        jsonArray.put("Apple");
        jsonArray.put(123);
        jsonArray.put(true);
        jsonArray.put(new JSONObject().put("key", "value")); // Adding a nested JSONObject

        /* 2. Retrieving Elements
         * Elements can be retrieved by their index using methods like
         * get(),
         * getString(),
         * getInt(),
         * getBoolean(),
         * getJSONObject()
         * */
        String fruit = jsonArray.getString(0); // "Apple";
        int number = jsonArray.getInt(1);
        boolean status = jsonArray.getBoolean(2);
        JSONObject nestedObject = jsonArray.getJSONObject(3);

        /* 3. Iterating through a JSONArray
         * It can be interate over the elements of a JSONArray using a loop
         * */
        for (int i = 0; i < jsonArray.length(); i++) {
            Object element = jsonArray.get(i);
            System.out.println(element);
        }

        /* 4. Converting to String
        * To get JSON String reprentation of a JSONArray:
        * */
        String jsonOutput = jsonArray.toString();
        // Example: "[ \"apple\", 123, true, { \"key\": \"value\" } ]"
    }
}
