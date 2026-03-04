import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import javafx.scene.image.Image;
import java.net.URLEncoder;
import java.net.URL;
import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Arrays;
import java.util.Properties;

import com.google.gson.*;

public class WxModel {

  private JsonElement jseCords;
  private JsonElement jse7Day;
  private JsonElement jse5Day;
  private float latitude;
  private float longitude;
  
  final private String appid;
  final private String appidWeatherBit;

  public WxModel() {
    Properties props = new Properties();
    try (FileInputStream fis = new FileInputStream("wx-secrets.properties")) {
      props.load(fis);
    } catch (java.io.IOException ignored) {
      // Local secrets file is optional; environment variables can be used instead.
    }

    appid = readSecret(props, "OPENWEATHER_API_KEY");
    appidWeatherBit = readSecret(props, "WEATHERBIT_API_KEY");
  }

  private String readSecret(Properties props, String key) {
    String value = System.getenv(key);
    if (value == null || value.trim().isEmpty()) {
      value = props.getProperty(key);
    }
    if (value == null || value.trim().isEmpty()) {
      throw new IllegalStateException(
          "Missing API key: " + key +
          ". Set it as an environment variable or in wx-secrets.properties.");
    }
    return value.trim();
  }

  // GET COORDINATES ==================================================================
  public boolean getWxCords(String zip) {
    try {
      // Construct WxStation API URL
      URL wxURL1 = new URL("http://api.openweathermap.org/geo/1.0/zip?zip=" +
                           zip + "&appid=" + appid);
                           
      // Open the URL
      InputStream isCords = wxURL1.openStream(); // throws an IOException
      BufferedReader brCords = new BufferedReader(new InputStreamReader(isCords));

      // Read the result into a JSON Element
      jseCords = new JsonParser().parse(brCords);

      // Close the connection
      isCords.close();
      brCords.close();
    } 
    catch (java.io.UnsupportedEncodingException uee) 
    {
      uee.printStackTrace();
    } 
    catch (java.net.MalformedURLException mue) 
    {
      mue.printStackTrace();
    } 
    catch (java.io.IOException ioe) 
    {
      System.out.println("ERROR: No cities match your search query");
    } 
    catch (java.lang.NullPointerException npe) {
      System.out.println("ERROR: No cities match your search query");
    }

    return isValid();
  }
  
  // check if the zipcode is valid
  public boolean isValid() {
    try {
      String name = jseCords.getAsJsonObject().get("name").getAsString();
      getWx7Day();
      getWx5Day();
      
      return true;
    } 
    catch (java.lang.NullPointerException npe) 
    {
      return false;
    }
  } 
  
  // GET 7-DAY WEATHER ================================================================
  public void getWx7Day() {
    try {
      // Construct WxStation API URL
      latitude = jseCords.getAsJsonObject().get("lat").getAsFloat();
      longitude = jseCords.getAsJsonObject().get("lon").getAsFloat();
      
      URL wxURL7Day = new URL("https://api.openweathermap.org/data/2.5/onecall?lat=" +
                           latitude + "&lon=" + longitude + 
                           "&units=imperial&exclude=hourly,minutely,current&appid=" +
                           appid);
                           
      // Open the URL
      InputStream is7Day = wxURL7Day.openStream(); // throws an IOException
      BufferedReader br7Day = new BufferedReader(new InputStreamReader(is7Day));

      // Read the result into a JSON Element
      jse7Day = new JsonParser().parse(br7Day);

      // Close the connection
      is7Day.close();
      br7Day.close();
    } 
    catch (java.io.UnsupportedEncodingException uee) 
    {
      uee.printStackTrace();
    } 
    catch (java.net.MalformedURLException mue) 
    {
      mue.printStackTrace();
    } 
    catch (java.io.IOException ioe) 
    {
      System.out.println("ERROR: No cities match your search query");
    } 
    catch (java.lang.NullPointerException npe) {
      System.out.println("ERROR: No cities match your search query");
    }
  }
  
  // GET 5-DAY WEATHER ================================================================
  public void getWx5Day() {
    try {
      // END DATE
      String timeToday = jse7Day.getAsJsonObject().get("daily").getAsJsonArray().get(0).getAsJsonObject().get("dt").getAsString();
      //converting from Unix time to regular time
      long unixTimeToday = Long.parseLong(timeToday);
      Date date = new Date(unixTimeToday * 1000L);
      SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
      // Converting date into string 
      String strDate = dateFormat.format(date); 
      
      // START DATE
      long todayTimestamp = (jse7Day.getAsJsonObject().get("daily").getAsJsonArray().get(0).getAsJsonObject().get("dt").getAsLong());
      long days5 = 432000L;
      long timestampTotal = todayTimestamp-days5;
      // convert from unix to regular time
      Date date5Days = new Date(timestampTotal * 1000L);
      SimpleDateFormat dateFormat5Days = new SimpleDateFormat("yyyy-MM-dd");
      // Converting date into string 
      String strDate5Days = dateFormat5Days.format(date5Days); 
      
      // Construct WxStation API URL
      URL wxURL5Day = new URL("https://api.weatherbit.io/v2.0/history/daily?lat=" +
                           latitude + "&lon=" + longitude + 
                           "&units=I&start_date=" + strDate5Days + "&end_date=" + strDate +
                           "&key=" + appidWeatherBit);
                           
                           
      // Open the URL
      InputStream is5Day = wxURL5Day.openStream(); // throws an IOException
      BufferedReader br5Day = new BufferedReader(new InputStreamReader(is5Day));

      // Read the result into a JSON Element
      jse5Day = new JsonParser().parse(br5Day);

      // Close the connection
      is5Day.close();
      br5Day.close();
    } 
    catch (java.io.UnsupportedEncodingException uee) 
    {
      uee.printStackTrace();
    } 
    catch (java.net.MalformedURLException mue) 
    {
      mue.printStackTrace();
    } 
    catch (java.io.IOException ioe) 
    {
      System.out.println("ERROR: No cities match your search query");
    } 
    catch (java.lang.NullPointerException npe) {
      System.out.println("ERROR: No cities match your search query");
    }
  }
  
  // GET METHODS ============================================================================================================
  
  // LOCATION  
  public String getLocation() {
    return jseCords.getAsJsonObject().get("name").getAsString();
  }
  
  // IMAGE 7 DAY FORECAST
  public String getImagef(int day) {
    JsonArray obs = jse7Day.getAsJsonObject().get("daily").getAsJsonArray().get(day).getAsJsonObject().get("weather").getAsJsonArray();
    String icon = obs.get(0).getAsJsonObject().get("icon").getAsString();
    String iconURL = "http://openweathermap.org/img/w/" + icon + ".png";
    return iconURL;
  }
  
  // CONDITIONS 7 DAY FORECAST
  public String getConditionsf(int day) {
    JsonArray obs = jse7Day.getAsJsonObject().get("daily").getAsJsonArray().get(day).getAsJsonObject().get("weather").getAsJsonArray();
    String conditions = obs.get(0).getAsJsonObject().get("main").getAsString();
    return conditions;
  }
  
  // HIGH 7 DAY FORECAST
  public String getHighf(int day) {
    JsonObject obs = jse7Day.getAsJsonObject().get("daily").getAsJsonArray().get(day).getAsJsonObject().get("temp").getAsJsonObject();
    String tempStr = obs.get("max").getAsString();
    double temp = Double.parseDouble(tempStr);
    int tempInt = (int)temp;
    String tempFmt = String.format("%d", tempInt);
    return tempFmt;
  }
  
  // LOW 7 DAY FORECAST
  public String getLowf(int day) {
    JsonObject obs = jse7Day.getAsJsonObject().get("daily").getAsJsonArray().get(day).getAsJsonObject().get("temp").getAsJsonObject();
    String tempStr = obs.get("min").getAsString();
    double temp = Double.parseDouble(tempStr);
    int tempInt = (int)temp;
    String tempFmt = String.format("%d", tempInt);
    return tempFmt;
  }
  
  // DATE 7 DAY FORECAST
  public String getDayf(int day) {
    String time = jse7Day.getAsJsonObject().get("daily").getAsJsonArray().get(day).getAsJsonObject().get("dt").getAsString();
    //converting from Unix time to regular time
    long unixTime = Long.parseLong(time);
    Date date = new Date(unixTime * 1000L);
    SimpleDateFormat dateFormat = new SimpleDateFormat("M/dd");
    // Converting date into string 
    String strDate = dateFormat.format(date);
    return strDate;
  }
  
  //================================================
  
  // IMAGE 5 DAY HISTORICAL
  public String getImageh(int day) {
    JsonObject obs = jse5Day.getAsJsonObject().get("data").getAsJsonArray().get(day).getAsJsonObject();
    String iconURL = "";
    double precip = obs.get("precip").getAsDouble();
    double snow = obs.get("snow").getAsDouble();
    int cloudCoverage = obs.get("clouds").getAsInt();
    double precipRate = precip/24;
    
    //if its not raining
    if (precip == 0) {
        // few clouds
        if ((cloudCoverage >= 11) && (cloudCoverage < 25) ) {
            iconURL = "http://openweathermap.org/img/w/02d.png";
        }
        
        // scattered clouds
        else if ((cloudCoverage >= 25) && (cloudCoverage < 50) ) {
            iconURL = "http://openweathermap.org/img/w/03d.png";
        }
        
        // broken clouds
        else if ((cloudCoverage >= 50) && (cloudCoverage < 84) ) {
            iconURL = "http://openweathermap.org/img/w/04d.png";

        }
        
        // overcast clouds
        else if ((cloudCoverage >= 84) && (cloudCoverage <= 100) ) {
            iconURL = "http://openweathermap.org/img/w/04d.png";
        }
        
        // clear sky
        else {
            iconURL = "http://openweathermap.org/img/w/02d.png";
        }
    }
    
    // Light rain/Drizzle
    else if (precipRate <= 2.5){
        iconURL = "http://openweathermap.org/img/w/09d.png";  
    }
    
    // Moderate rain
    else if ( (precipRate > 2.5) && (precipRate <= 10) ) {
        iconURL = "http://openweathermap.org/img/w/10d.png"; 
    }
    
    //  Heavy Rain
    else if ( (precipRate > 10) && (precipRate <= 50) ) {
        iconURL = "http://openweathermap.org/img/w/10d.png";
    }
    
    // Extreme Rain
    else {
        iconURL = "http://openweathermap.org/img/w/09d.png";
    }
    
    // snow
    if (snow > 0) {
        iconURL = "http://openweathermap.org/img/w/13d.png";
    }
    
    return iconURL;
  }

  // HIGH 5 DAY HISTORICAL
  public String getHighh(int day) {
    JsonObject obs = jse5Day.getAsJsonObject().get("data").getAsJsonArray().get(day).getAsJsonObject();
    String tempStr = obs.get("max_temp").getAsString();
    double temp = Double.parseDouble(tempStr);
    int tempInt = (int)temp;
    String tempFmt = String.format("%d", tempInt);
    return tempFmt;
  }
  
  // LOW 5 DAY HISTORICAL
  public String getLowh(int day) {
    JsonObject obs = jse5Day.getAsJsonObject().get("data").getAsJsonArray().get(day).getAsJsonObject();
    String tempStr = obs.get("min_temp").getAsString();
    double temp = Double.parseDouble(tempStr);
    int tempInt = (int)temp;
    String tempFmt = String.format("%d", tempInt);
    return tempFmt;
  }
  
  // CONDITIONS 5 DAY HISTORICAL
  public String getConditionsh(int day) {
    JsonObject obs = jse5Day.getAsJsonObject().get("data").getAsJsonArray().get(day).getAsJsonObject();
    double precip = obs.get("precip").getAsDouble();
    double snow = obs.get("snow").getAsDouble();
    double precipRate = precip/24;
    String conditions = "";
    int cloudCoverage = obs.get("clouds").getAsInt();
    
    //if its not raining
    if (precip == 0) {
        // cloudy?
        if (cloudCoverage >= 11){
            conditions = "Clouds";
        }
        
        // clear sky
        else {
            conditions = "Clear";
        }
    }
    
    // raining?
    else {
        conditions = "Rain";  
    }
    
    // snow
    if (snow > 0) {
        conditions = "Snow";
    }
    
    return conditions;
  }
  
  // DATE 5 DAY HISTORICAL
  public String getDayh(int day) {
    String time = jse5Day.getAsJsonObject().get("data").getAsJsonArray().get(day).getAsJsonObject().get("ts").getAsString();
    //converting from Unix time to regular time
    long unixTime = Long.parseLong(time);
    Date date = new Date(unixTime * 1000L);
    SimpleDateFormat dateFormat = new SimpleDateFormat("M/dd");
    // Converting date into string 
    String strDate = dateFormat.format(date);
    return strDate;
  }
  
  // TIMESTAMP 5 DAY HISTORICAL
  public int getTimestamph(int day) {
    String time = jse5Day.getAsJsonObject().get("data").getAsJsonArray().get(day).getAsJsonObject().get("ts").getAsString();
    int unixTime = Integer.parseInt(time);
    
    return unixTime;
  }
  
  // SORT DAYS ARRAY
  public Integer[] sortIndices(int [] input){
        Integer [] indices = new Integer[input.length];

        for (int i = 0; i <input.length ; i++) {
            indices[i]=i;
        }

        Arrays.sort(indices, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return input[o1]-input[o2];
            }
        });
        
        return indices;
  }
  
  
  
} //end class
