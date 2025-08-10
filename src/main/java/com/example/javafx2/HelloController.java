package com.example.javafx2;

import javafx.embed.swing.SwingFXUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HelloController {
    @FXML private ImageView ImgView;
    @FXML private Label lbl;
    @FXML private VBox inputContainer;
    @FXML private VBox outputContainer;

    @FXML private CheckBox i_png;
    @FXML private CheckBox i_jpg;

    @FXML private CheckBox o_png;
    @FXML private CheckBox o_jpg;

    @FXML private Button convBtn;

    private String outFile;
    private File file;
    List<CheckBox> inputStorage;
    List<CheckBox> outputStorage;

    @FXML
    public void initialize(){
        inputStorage = new ArrayList<>();
        outputStorage = new ArrayList<>();
        for(Node node : inputContainer.getChildren()){
            if (node instanceof CheckBox){
                inputStorage.add((CheckBox) node);
            }
        }
        for(Node node : outputContainer.getChildren()){
            if (node instanceof CheckBox){
                outputStorage.add((CheckBox) node);
            }
        }
        convBtn.setVisible(false);
    }
    @FXML
    protected void onInputCheckBoxAct(ActionEvent event){
        while(inputStorage==null){
            System.err.println("CBSTORAGE is empty!");
        }
        CheckBox source = (CheckBox) event.getSource();
        if (source.isSelected()){
            if(source.getParent() == inputContainer){
                for(CheckBox ch : inputStorage){
                    if(ch!=source){
                        ch.setSelected(!source.isSelected());
                    }
                }
            }else{
                for(CheckBox ch : outputStorage){
                    if(ch!=source){
                        ch.setSelected(!source.isSelected());
                    }
                }
            }
        }

    }

    protected void png_to_jpg(BufferedImage input, String outputPATH){
        try{
            BufferedImage rgbImage = new BufferedImage(input.getWidth(),input.getHeight(),BufferedImage.TYPE_INT_RGB);
            Graphics2D g = rgbImage.createGraphics();
            g.drawImage(input,0,0,null);
            g.dispose();
            File output = new File(outputPATH);
            ImageIO.write(rgbImage,"jpg",output);
            lbl.setText("Conversion succesful: "+outputPATH);
        }catch (IOException e){
            System.err.println(e.getMessage());
        }
    }
    protected void jpg_to_png(BufferedImage input, String outputPATH){
        try{
            File output = new File(outputPATH);
            ImageIO.write(input,"png",output);
            lbl.setText("Conversion Succesful!");
        }catch(IOException e){
            System.err.println(e.getMessage());
        }

    }
    protected void setupConversion(String format){
        String inputPath = file.getAbsolutePath();
        if(inputPath.contains(".")){
            outFile = inputPath.substring(0,inputPath.lastIndexOf('.')) +"."+format;
        }else{
            outFile = inputPath+"."+format;
        }
    }
    @FXML protected void onConvertBtn(ActionEvent event){
        Image fxImage = ImgView.getImage();
        BufferedImage bi = SwingFXUtils.fromFXImage(fxImage,null);
        if(i_png.isSelected() && o_jpg.isSelected()){
            setupConversion("jpg");
            png_to_jpg(bi,outFile);
        }else{
            if(i_jpg.isSelected() && o_png.isSelected()){
                setupConversion("png");
                jpg_to_png(bi,outFile);
            }
        }
    }
    @FXML protected void onImgChooseBtn(ActionEvent event){
        FileChooser fc = new FileChooser();
        fc.setTitle("Choose an image!");
        file = fc.showOpenDialog(null);
        if(file!=null){
            Image img = new Image(file.toURI().toString());
            ImgView.setImage(img);
            lbl.setText(file.getName());
            convBtn.setVisible(true);
        }
    }
}