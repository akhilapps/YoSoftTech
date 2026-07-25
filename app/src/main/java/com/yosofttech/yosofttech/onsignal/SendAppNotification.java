package com.yosofttech.yosofttech.onsignal;

import android.os.AsyncTask;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Scanner;


public class SendAppNotification extends AsyncTask<ArrayList<String>, Void, ArrayList<String>> {


    private Exception exception;

    protected ArrayList<String> doInBackground(ArrayList<String>... passing) {
        ArrayList<String> result = new ArrayList<String>();
        try {
            ArrayList<String> userList = passing[0]; //get passed arraylist
            ArrayList<String> message = passing[1];
            sendNotification(userList,message.get(0));
        } catch (Exception e) {
            this.exception = e;
            return null;
        } finally {

        }

        /*protected void onPostExecute(String akhil){
            // TODO: check this.exception
            // TODO: do something with the feed
        }*/
        return result;
    }

    public String sendNotification(ArrayList<String> userList,String msg) {
        try {
            String jsonResponse;

            URL url = new URL("https://onesignal.com/api/v1/notifications");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setUseCaches(false);
            con.setDoOutput(true);
            con.setDoInput(true);

            con.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            con.setRequestProperty("Authorization", "Basic YWRmMjE2OTktNGI3ZC00ZTE0LWJjNDktNDY4YjdkNDFjYjU2");
            con.setRequestMethod("POST");

          /*  String strJsonBody = "{"
                    + "\"app_id\": \"5af239e1-a6b7-46f6-b5e5-92d0b609930f\","
                    + "\"included_segments\": [\"Subscribed Users\"],"
                    + "\"data\": {\"foo\": \"bar\"},"
                    + "\"contents\": {\"en\": \"English Message\"}"
                    + "}";*/

            JSONArray playerIds = new JSONArray();
            for(int i=0;i<userList.size();i++) {
                if(userList.get(i)!=null){
                    playerIds.put(userList.get(i));
                }

            }

            JSONObject notification = new JSONObject();

            notification.put("include_player_ids", playerIds);


            System.out.println(notification);
            String strJsonBody1 = notification.toString();


            String strJsonBody = "{"
                    + "\"app_id\": \"78498fc3-dc86-4148-98f3-0bfe7401b49e\","
                    + "\"include_player_ids\":" + playerIds.toString() + ","
                    + "\"data\": {\"foo\": \"bar\"},"
                    + "\"contents\": {\"en\": \"" + msg + "\"}"
                    + "}";

           /* String strJsonBody = "{"
                    + "\"app_id\": \"439e9289-ed3b-4639-be01-fa4df8cc4294\","
                    + "\"include_player_ids\": [\"fa12678e-0624-4868-995f-f1665ad0ebee\"],"
                    + "\"data\": {\"foo\": \"bar\"},"
                    + "\"contents\": {\"en\": \"" + msg + "\"}"
                    + "}";
*/
           /* "app_id": "5eb5a37e-b458-11e3-ac11-000c2940e62c",
                    "include_external_user_ids": ["YOUR_USER_ID"],
            "data": {"foo": "bar"},
            "contents": {"en": "English Message"}*/


            System.out.println("strJsonBody:\n" + strJsonBody);
            System.out.println("strJsonBody1:\n" + strJsonBody1);

            byte[] sendBytes = strJsonBody.getBytes("UTF-8");
            con.setFixedLengthStreamingMode(sendBytes.length);

            OutputStream outputStream = con.getOutputStream();
            outputStream.write(sendBytes);

            int httpResponse = con.getResponseCode();
            System.out.println("httpResponse: " + httpResponse);

            if (httpResponse >= HttpURLConnection.HTTP_OK
                    && httpResponse < HttpURLConnection.HTTP_BAD_REQUEST) {
                Scanner scanner = new Scanner(con.getInputStream(), "UTF-8");
                jsonResponse = scanner.useDelimiter("\\A").hasNext() ? scanner.next() : "";
                scanner.close();
            } else {
                Scanner scanner = new Scanner(con.getErrorStream(), "UTF-8");
                jsonResponse = scanner.useDelimiter("\\A").hasNext() ? scanner.next() : "";
                scanner.close();
            }
            System.out.println("jsonResponse:\n" + jsonResponse);

        } catch (Throwable t) {
            t.printStackTrace();
        }
        return "";
    }
}

