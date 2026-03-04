import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import javafx.scene.image.Image;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import javax.swing.*;
import javax.swing.JPanel;
import javafx.stage.Stage;
import javafx.application.Application;
import java.io.*;

/**
 * The test class WxTest.
 */

public class WxModelTest extends WxMain
{
    WxModel weather = new WxModel();

    // Test invalid zipcode '00', returns false
    @Test
    public void testGetWx2() {
        assertFalse(weather.getWxCords("00"));
    }

    // Test valid zipcode '94102', returns true
    @Test
    public void testGetWx1() {
        assertTrue(weather.getWxCords("94102"));
    }

    // Test getLocation, use 94102 as a valid zipcode and validate getLocation returns "San Francisco"
    @Test
    public void testGetLocation() {
        weather.getWxCords("94102");
        assertEquals(weather.getLocation(), "San Francisco");
    }
    
    // temperatures test (historical&forecast), check to see if temperatures return a number between 0 and 120 degrees farenheight
    @Test
    public void testHighsLowsData() {
        weather.getWxCords("94102");
        
        // highs, 7 day forecast
        assertTrue( (Double.parseDouble((weather.getHighf(0))) > 0.0) && (Double.parseDouble((weather.getHighf(0))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getHighf(1))) > 0.0) && (Double.parseDouble((weather.getHighf(1))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getHighf(2))) > 0.0) && (Double.parseDouble((weather.getHighf(2))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getHighf(3))) > 0.0) && (Double.parseDouble((weather.getHighf(3))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getHighf(4))) > 0.0) && (Double.parseDouble((weather.getHighf(4))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getHighf(5))) > 0.0) && (Double.parseDouble((weather.getHighf(5))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getHighf(6))) > 0.0) && (Double.parseDouble((weather.getHighf(6))) < 120.0) );
        // lows, 7 day forecast
        assertTrue( (Double.parseDouble((weather.getLowf(0))) > 0.0) && (Double.parseDouble((weather.getLowf(0))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getLowf(1))) > 0.0) && (Double.parseDouble((weather.getLowf(1))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getLowf(2))) > 0.0) && (Double.parseDouble((weather.getLowf(2))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getLowf(3))) > 0.0) && (Double.parseDouble((weather.getLowf(3))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getLowf(4))) > 0.0) && (Double.parseDouble((weather.getLowf(4))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getLowf(5))) > 0.0) && (Double.parseDouble((weather.getLowf(5))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getLowf(6))) > 0.0) && (Double.parseDouble((weather.getLowf(6))) < 120.0) );
        // highs, 5 day historical
        assertTrue( (Double.parseDouble((weather.getHighh(0))) > 0.0) && (Double.parseDouble((weather.getHighh(0))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getHighh(1))) > 0.0) && (Double.parseDouble((weather.getHighh(1))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getHighh(2))) > 0.0) && (Double.parseDouble((weather.getHighh(2))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getHighf(3))) > 0.0) && (Double.parseDouble((weather.getHighh(3))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getHighh(4))) > 0.0) && (Double.parseDouble((weather.getHighh(4))) < 120.0) );
        // lows, 5 day historical
        assertTrue( (Double.parseDouble((weather.getLowh(0))) > 0.0) && (Double.parseDouble((weather.getLowh(0))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getLowh(1))) > 0.0) && (Double.parseDouble((weather.getLowh(1))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getLowh(2))) > 0.0) && (Double.parseDouble((weather.getLowh(2))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getLowh(3))) > 0.0) && (Double.parseDouble((weather.getLowh(3))) < 120.0) );
        assertTrue( (Double.parseDouble((weather.getLowh(4))) > 0.0) && (Double.parseDouble((weather.getLowh(4))) < 120.0) );
    }
    
    // conditions test (historical&forecast), check to see if conditions actually return weather conditions like clear/clouds/squall rain etc.
    @Test
    public void testConditionsData() {
        weather.getWxCords("94102");
        
        // test 7 day forecast conditions
        assertTrue(weather.getConditionsf(0).matches("Thunderstorm|Drizzle|Rain|Snow|Mist|Smoke|Haze|Dust|Fog|Sand|Dust|Ash|Squall|Tornado|Clear|Clouds|"));
        assertTrue(weather.getConditionsf(1).matches("Thunderstorm|Drizzle|Rain|Snow|Mist|Smoke|Haze|Dust|Fog|Sand|Dust|Ash|Squall|Tornado|Clear|Clouds|"));
        assertTrue(weather.getConditionsf(2).matches("Thunderstorm|Drizzle|Rain|Snow|Mist|Smoke|Haze|Dust|Fog|Sand|Dust|Ash|Squall|Tornado|Clear|Clouds|"));
        assertTrue(weather.getConditionsf(3).matches("Thunderstorm|Drizzle|Rain|Snow|Mist|Smoke|Haze|Dust|Fog|Sand|Dust|Ash|Squall|Tornado|Clear|Clouds|"));
        assertTrue(weather.getConditionsf(4).matches("Thunderstorm|Drizzle|Rain|Snow|Mist|Smoke|Haze|Dust|Fog|Sand|Dust|Ash|Squall|Tornado|Clear|Clouds|"));
        assertTrue(weather.getConditionsf(5).matches("Thunderstorm|Drizzle|Rain|Snow|Mist|Smoke|Haze|Dust|Fog|Sand|Dust|Ash|Squall|Tornado|Clear|Clouds|"));
        assertTrue(weather.getConditionsf(6).matches("Thunderstorm|Drizzle|Rain|Snow|Mist|Smoke|Haze|Dust|Fog|Sand|Dust|Ash|Squall|Tornado|Clear|Clouds|"));
        
        // test 5 day historical conditions
        assertTrue(weather.getConditionsf(0).matches("Thunderstorm|Drizzle|Rain|Snow|Mist|Smoke|Haze|Dust|Fog|Sand|Dust|Ash|Squall|Tornado|Clear|Clouds|"));
        assertTrue(weather.getConditionsf(1).matches("Thunderstorm|Drizzle|Rain|Snow|Mist|Smoke|Haze|Dust|Fog|Sand|Dust|Ash|Squall|Tornado|Clear|Clouds|"));
        assertTrue(weather.getConditionsf(2).matches("Thunderstorm|Drizzle|Rain|Snow|Mist|Smoke|Haze|Dust|Fog|Sand|Dust|Ash|Squall|Tornado|Clear|Clouds|"));
        assertTrue(weather.getConditionsf(3).matches("Thunderstorm|Drizzle|Rain|Snow|Mist|Smoke|Haze|Dust|Fog|Sand|Dust|Ash|Squall|Tornado|Clear|Clouds|"));
        assertTrue(weather.getConditionsf(4).matches("Thunderstorm|Drizzle|Rain|Snow|Mist|Smoke|Haze|Dust|Fog|Sand|Dust|Ash|Squall|Tornado|Clear|Clouds|"));
    }
    
    // images test, check if they contain images from openweathermap (historical&forecast)
    @Test
    public void testImagesData() {
        weather.getWxCords("94102");
        
        // test 7 day forecast images
        assertTrue(weather.getImagef(0).contains("http://openweathermap.org/img/w/"));
        assertTrue(weather.getImagef(1).contains("http://openweathermap.org/img/w/"));
        assertTrue(weather.getImagef(2).contains("http://openweathermap.org/img/w/"));
        assertTrue(weather.getImagef(3).contains("http://openweathermap.org/img/w/"));
        assertTrue(weather.getImagef(4).contains("http://openweathermap.org/img/w/"));
        assertTrue(weather.getImagef(5).contains("http://openweathermap.org/img/w/"));
        assertTrue(weather.getImagef(6).contains("http://openweathermap.org/img/w/"));
        
        // test 5 day historical images
        
        assertTrue(weather.getImageh(0).contains("http://openweathermap.org/img/w/"));
        assertTrue(weather.getImageh(1).contains("http://openweathermap.org/img/w/"));
        assertTrue(weather.getImageh(2).contains("http://openweathermap.org/img/w/"));
        assertTrue(weather.getImageh(3).contains("http://openweathermap.org/img/w/"));
        assertTrue(weather.getImageh(4).contains("http://openweathermap.org/img/w/"));
    }
    
    // dates test, check if they contain any day in may (historical&forecast)
    @Test
    public void testDatesData() {
        weather.getWxCords("94102");
        
        // test 7 day forecast conditions
        assertTrue(weather.getDayf(0).contains("5/"));
        assertTrue(weather.getDayf(1).contains("5/"));
        assertTrue(weather.getDayf(2).contains("5/"));
        assertTrue(weather.getDayf(3).contains("5/"));
        assertTrue(weather.getDayf(4).contains("5/"));
        assertTrue(weather.getDayf(5).contains("5/"));
        assertTrue(weather.getDayf(6).contains("5/"));
        
        // test 5 day historical conditions
        assertTrue(weather.getDayh(0).contains("5/"));
        assertTrue(weather.getDayh(1).contains("5/"));
        assertTrue(weather.getDayh(2).contains("5/"));
        assertTrue(weather.getDayh(3).contains("5/"));
        assertTrue(weather.getDayh(4).contains("5/"));
    }
}
