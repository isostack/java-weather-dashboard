import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.fxml.FXMLLoader;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.Parent;
import java.io.IOException;
import javafx.scene.Node;

public class WxController implements Initializable {
    private Stage stage;
    private Scene scene;
    private Parent parent;
    
    @FXML
    private Button btnGetWx;
    @FXML
    private Button btnGetWx2;
    @FXML
    private TextField txtZipcode;
    @FXML
    private ImageView Logo1;
    @FXML
    private ImageView Logo2;

    @FXML
    private Label lblCity;
    
    //===============================================================

    // 7 DAY CONDITIONS
    @FXML
    private Label lblConditions1f;
    @FXML
    private Label lblConditions2f;
    @FXML
    private Label lblConditions3f;
    @FXML
    private Label lblConditions4f;
    @FXML
    private Label lblConditions5f;
    @FXML
    private Label lblConditions6f;
    @FXML
    private Label lblConditions7f;
    
    // 7 DAY HIGHS
    @FXML
    private Label lblHigh1f;
    @FXML
    private Label lblHigh2f;
    @FXML
    private Label lblHigh3f;
    @FXML
    private Label lblHigh4f;
    @FXML
    private Label lblHigh5f;
    @FXML
    private Label lblHigh6f;
    @FXML
    private Label lblHigh7f;
    
    // 7 DAY LOWS
    @FXML
    private Label lblLow1f;
    @FXML
    private Label lblLow2f;
    @FXML
    private Label lblLow3f;
    @FXML
    private Label lblLow4f;
    @FXML
    private Label lblLow5f;
    @FXML
    private Label lblLow6f;
    @FXML
    private Label lblLow7f;
    
    // 7 DAY ICONS
    @FXML
    private ImageView iconWx1f;
    @FXML
    private ImageView iconWx2f;
    @FXML
    private ImageView iconWx3f;
    @FXML
    private ImageView iconWx4f;
    @FXML
    private ImageView iconWx5f;
    @FXML
    private ImageView iconWx6f;
    @FXML
    private ImageView iconWx7f;
    
    // 7 DAY DATES
    @FXML
    private Label lblDay1f;
    @FXML
    private Label lblDay2f;
    @FXML
    private Label lblDay3f;
    @FXML
    private Label lblDay4f;
    @FXML
    private Label lblDay5f;
    @FXML
    private Label lblDay6f;
    @FXML
    private Label lblDay7f;
    
    //===============================================================
    
    // 5 DAY CONDITIONS
    @FXML
    private Label lblConditions1h;
    @FXML
    private Label lblConditions2h;
    @FXML
    private Label lblConditions3h;
    @FXML
    private Label lblConditions4h;
    @FXML
    private Label lblConditions5h;
    
    // 5 DAY HIGHS
    @FXML
    private Label lblHigh1h;
    @FXML
    private Label lblHigh2h;
    @FXML
    private Label lblHigh3h;
    @FXML
    private Label lblHigh4h;
    @FXML
    private Label lblHigh5h;
    
    // 5 DAY LOWS
    @FXML
    private Label lblLow1h;
    @FXML
    private Label lblLow2h;
    @FXML
    private Label lblLow3h;
    @FXML
    private Label lblLow4h;
    @FXML
    private Label lblLow5h;
    
    // 5 DAY ICONS
    @FXML
    private ImageView iconWx1h;
    @FXML
    private ImageView iconWx2h;
    @FXML
    private ImageView iconWx3h;
    @FXML
    private ImageView iconWx4h;
    @FXML
    private ImageView iconWx5h;
    
    // 5 DAY DATES
    @FXML
    private Label lblDay1h;
    @FXML
    private Label lblDay2h;
    @FXML
    private Label lblDay3h;
    @FXML
    private Label lblDay4h;
    @FXML
    private Label lblDay5h;
    
    public void switchToScene1(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("./WxView.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    
    public void switchToScene2(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("./WxView2.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    
    @FXML
    private void handleButtonAction(ActionEvent e) {
        WxModel weather = new WxModel();
    
        // check if the button is pressed
        if (e.getSource() == btnGetWx) {
            // acquire zip code
            String zipcode = txtZipcode.getText();

            // check if the zipcode is valid, print weather report
            if (weather.getWxCords(zipcode)) {
                lblCity.setText(weather.getLocation());
                Logo1.setImage(new Image("openweathermapslogo.png"));
                
                //DAY 1/7 FORECAST
                iconWx1f.setImage(new Image(weather.getImagef(0)));
                lblConditions1f.setText(weather.getConditionsf(0));
                lblHigh1f.setText(weather.getHighf(0)+"°");
                lblLow1f.setText(weather.getLowf(0)+"°");
                lblDay1f.setText(weather.getDayf(0));
                
                //DAY 2/7 FORECAST
                iconWx2f.setImage(new Image(weather.getImagef(1)));
                lblConditions2f.setText(weather.getConditionsf(1));
                lblHigh2f.setText(weather.getHighf(1)+"°");
                lblLow2f.setText(weather.getLowf(1)+"°");
                lblDay2f.setText(weather.getDayf(1));
                
                //DAY 3/7 FORECAST
                iconWx3f.setImage(new Image(weather.getImagef(2)));
                lblConditions3f.setText(weather.getConditionsf(2));
                lblHigh3f.setText(weather.getHighf(2)+"°");
                lblLow3f.setText(weather.getLowf(2)+"°");
                lblDay3f.setText(weather.getDayf(2));
                
                //DAY 4/7 FORECAST
                iconWx4f.setImage(new Image(weather.getImagef(3)));
                lblConditions4f.setText(weather.getConditionsf(3));
                lblHigh4f.setText(weather.getHighf(3)+"°");
                lblLow4f.setText(weather.getLowf(3)+"°");
                lblDay4f.setText(weather.getDayf(3));
                
                //DAY 5/7 FORECAST
                iconWx5f.setImage(new Image(weather.getImagef(4)));
                lblConditions5f.setText(weather.getConditionsf(4));
                lblHigh5f.setText(weather.getHighf(4)+"°");
                lblLow5f.setText(weather.getLowf(4)+"°");
                lblDay5f.setText(weather.getDayf(4));
                
                //DAY 6/7 FORECAST
                iconWx6f.setImage(new Image(weather.getImagef(5)));
                lblConditions6f.setText(weather.getConditionsf(5));
                lblHigh6f.setText(weather.getHighf(5)+"°");
                lblLow6f.setText(weather.getLowf(5)+"°");
                lblDay6f.setText(weather.getDayf(5));
                
                //DAY 7/7 FORECAST
                iconWx7f.setImage(new Image(weather.getImagef(6)));
                lblConditions7f.setText(weather.getConditionsf(6));
                lblHigh7f.setText(weather.getHighf(6)+"°");
                lblLow7f.setText(weather.getLowf(6)+"°");
                lblDay7f.setText(weather.getDayf(6));
                
                // ===================================================================================
    
            }
            
            else {
                lblCity.setText("Invalid Zipcode");
                Logo1.setImage(new Image("badzipcode.png"));
                
                iconWx1f.setImage(new Image("badzipcode.png"));
                lblConditions1f.setText("ERROR");
                lblHigh1f.setText("!!");
                lblLow1f.setText("!!");
                lblDay1f.setText("!!");
                
                iconWx2f.setImage(new Image("badzipcode.png"));
                lblConditions2f.setText("ERROR");
                lblHigh2f.setText("!!");
                lblLow2f.setText("!!");
                lblDay2f.setText("!!");
                
                iconWx3f.setImage(new Image("badzipcode.png"));
                lblConditions3f.setText("ERROR");
                lblHigh3f.setText("!!");
                lblLow3f.setText("!!");
                lblDay3f.setText("!!"); 
                
                iconWx4f.setImage(new Image("badzipcode.png"));
                lblConditions4f.setText("ERROR");
                lblHigh4f.setText("!!");
                lblLow4f.setText("!!");
                lblDay4f.setText("!!");
                
                iconWx5f.setImage(new Image("badzipcode.png"));
                lblConditions5f.setText("ERROR");
                lblHigh5f.setText("!!");
                lblLow5f.setText("!!");
                lblDay5f.setText("!!");
                
                iconWx6f.setImage(new Image("badzipcode.png"));
                lblConditions6f.setText("ERROR");
                lblHigh6f.setText("!!");
                lblLow6f.setText("!!");
                lblDay6f.setText("!!");
                
                iconWx7f.setImage(new Image("badzipcode.png"));
                lblConditions7f.setText("ERROR");
                lblHigh7f.setText("!!");
                lblLow7f.setText("!!");
                lblDay7f.setText("!!");
            }
        }
        
        if (e.getSource() == btnGetWx2) {
            // acquire zip code
            String zipcode = txtZipcode.getText();

            // check if the zipcode is valid, print weather report
            if (weather.getWxCords(zipcode)) {
                lblCity.setText(weather.getLocation());
                Logo2.setImage(new Image("openweathermapslogo.png"));
                    
                //DAY 6/5 TODAY
                iconWx1f.setImage(new Image(weather.getImagef(0)));
                lblConditions1f.setText(weather.getConditionsf(0));
                lblHigh1f.setText(weather.getHighf(0)+"°");
                lblLow1f.setText(weather.getLowf(0)+"°");
                lblDay1f.setText(weather.getDayf(0));
                
                // create a list of days in order                
                int[] unixArray = new int[5];
                for (int i=0; i<=4; i++)  {
                    unixArray[i] = weather.getTimestamph(i);
                }
                Integer[] sortedDays = weather.sortIndices(unixArray);
                
                //DAY 5/5 HISTORICAL (LATEST, BIG UNIX)
                iconWx5h.setImage(new Image(weather.getImageh(sortedDays[4])));
                lblConditions5h.setText(weather.getConditionsh(sortedDays[4]));
                lblHigh5h.setText(weather.getHighh(sortedDays[4])+"°");
                lblLow5h.setText(weather.getLowh(sortedDays[4])+"°");
                lblDay5h.setText(weather.getDayh(sortedDays[4]));
                
                //DAY 4/5 HISTORICAL
                iconWx4h.setImage(new Image(weather.getImageh(sortedDays[3])));
                lblConditions4h.setText(weather.getConditionsh(sortedDays[3]));
                lblHigh4h.setText(weather.getHighh(sortedDays[3])+"°");
                lblLow4h.setText(weather.getLowh(sortedDays[3])+"°");
                lblDay4h.setText(weather.getDayh(sortedDays[3]));
                
                //DAY 3/5 HISTORICAL
                iconWx3h.setImage(new Image(weather.getImageh(sortedDays[2])));
                lblConditions3h.setText(weather.getConditionsh(sortedDays[2]));
                lblHigh3h.setText(weather.getHighh(sortedDays[2])+"°");
                lblLow3h.setText(weather.getLowh(sortedDays[2])+"°");
                lblDay3h.setText(weather.getDayh(sortedDays[2]));
                
                //DAY 2/5 HISTORICAL
                iconWx2h.setImage(new Image(weather.getImageh(sortedDays[1])));
                lblConditions2h.setText(weather.getConditionsh(sortedDays[1]));
                lblHigh2h.setText(weather.getHighh(sortedDays[1])+"°");
                lblLow2h.setText(weather.getLowh(sortedDays[1])+"°");
                lblDay2h.setText(weather.getDayh(sortedDays[1]));
                
                //DAY 1/5 HISTORICAL (EARLIEST, SMALL UNIX)
                iconWx1h.setImage(new Image(weather.getImageh(sortedDays[0])));
                lblConditions1h.setText(weather.getConditionsh(sortedDays[0]));
                lblHigh1h.setText(weather.getHighh(sortedDays[0])+"°");
                lblLow1h.setText(weather.getLowh(sortedDays[0])+"°");
                lblDay1h.setText(weather.getDayh(sortedDays[0]));
            } 
            
            else {
                lblCity.setText("Invalid Zipcode");
                Logo2.setImage(new Image("badzipcode.png"));
                
                iconWx1f.setImage(new Image("badzipcode.png"));
                lblConditions1f.setText("ERROR");
                lblHigh1f.setText("!!");
                lblLow1f.setText("!!");
                lblDay1f.setText("!!");
                
                iconWx1h.setImage(new Image("badzipcode.png"));
                lblConditions1h.setText("ERROR");
                lblHigh1h.setText("!!");
                lblLow1h.setText("!!");
                lblDay1h.setText("!!");
                
                iconWx2h.setImage(new Image("badzipcode.png"));
                lblConditions2h.setText("ERROR");
                lblHigh2h.setText("!!");
                lblLow2h.setText("!!");
                lblDay2h.setText("!!");
                
                iconWx3h.setImage(new Image("badzipcode.png"));
                lblConditions3h.setText("ERROR");
                lblHigh3h.setText("!!");
                lblLow3h.setText("!!");
                lblDay3h.setText("!!"); 
                
                iconWx4h.setImage(new Image("badzipcode.png"));
                lblConditions4h.setText("ERROR");
                lblHigh4h.setText("!!");
                lblLow4h.setText("!!");
                lblDay4h.setText("!!");
                
                iconWx5h.setImage(new Image("badzipcode.png"));
                lblConditions5h.setText("ERROR");
                lblHigh5h.setText("!!");
                lblLow5h.setText("!!");
                lblDay5h.setText("!!");
            }
        }
    }  
    
     @Override
     public void initialize(URL url, ResourceBundle rb) {
      // ?????????????
     }    
  
}