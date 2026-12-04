package com.efren.halstead;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;


public class MainActivity extends AppCompatActivity {

    //Delimitadores
    static String[] delimitadores = {"\\(", "\\)", "\\[", "\\]", "\\{", "\\}", "\\,", "\\.", "\\;", "\\@", "\\'", "\\'"};
    //Mapa de Operadores
    static HashMap<String, Integer> operadores = new HashMap<String, Integer>();
    //Mapa de Operandos
    static HashMap<String, Integer> operandos = new HashMap<String, Integer>();
    //Inicializar Variables Metricas
    static float n1 = 0;
    static float n2 = 0;
    static float N1 = 0;
    static float N2 = 0;
    static int LoC = 0;
    static int CLoC = 0;
    //Archivo a Evaluar
    static String fileToTest = "";
    //LOG E
    private static final String FILE_LOG = "Log.txt";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE},1);


        String[] archivos = new String[8];
        int total = 0;

        final AssetManager assetManager = getAssets();
        try {
            String[] filelist = assetManager.list("");
            if (filelist == null) {
            } else {
                for (int i=0; i<filelist.length; i++) {
                    if(filelist[i].contains(".rtf")){
                        archivos[total] = filelist[i];
                        total++;
                    }
                }
                String cadena = "";
                for(int i=0; i<total;i++){
                    cadena = cadena + archivos[i]+"/n";
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    public void loadFile(View v){
        TextView tp = (TextView) findViewById(R.id.textView2);
        String nombre = v.getTag().toString();
        String contenidoArchivo = "";
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(
                    new InputStreamReader(getAssets().open(nombre), "UTF-8"));
            String mLine;
            while ((mLine = reader.readLine()) != null) {
                contenidoArchivo = contenidoArchivo+mLine+ "\n";
            }
        } catch (IOException e) {
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                }
            }
        }
        tp.setText(contenidoArchivo);
        tp.setMovementMethod(new ScrollingMovementMethod());
        Button testBtn = (Button) findViewById(R.id.Test);
        testBtn.setEnabled(true);
        fileToTest = nombre;
    }


    public void loadLog(View v){
        TextView tp = (TextView) findViewById(R.id.textView2);
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = openFileInput(FILE_LOG);
            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            String LineaTexto;
            StringBuilder stringBuilder = new StringBuilder();
            while ((LineaTexto =bufferedReader.readLine())!=null){
                stringBuilder.append(LineaTexto).append("\n");
            }
            tp.setText(stringBuilder);
            tp.setMovementMethod(new ScrollingMovementMethod());
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(fileInputStream != null){
                try {
                    fileInputStream.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
        //tp.setText(contenidoArchivo);
        //tp.setMovementMethod(new ScrollingMovementMethod());
        /*String contenidoArchivo = "";
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(
                    new InputStreamReader(getAssets().open("Log.txt"), "UTF-8"));
            String mLine;
            while ((mLine = reader.readLine()) != null) {
                contenidoArchivo = contenidoArchivo+mLine+ "\n";
            }
        } catch (IOException e) {
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                }
            }
        }
        */
    }
    public void aboutUS(View v){
        TextView tp = (TextView) findViewById(R.id.textView2);
        String contenidoArchivo = "\n          Analizador de Halstead\n\n         Metricas de Software\n\n    Programa diseñado por:\n\n    Efren Mejia Rios\n\n    Miguel Maximiliano Reducindo Bernal";
        tp.setText(contenidoArchivo);
        tp.setMovementMethod(new ScrollingMovementMethod());
        Button testBtn = (Button) findViewById(R.id.Test);
        testBtn.setEnabled(false);
    }

    public void testFile(View v){
        //Inicializar Variables Metricas
        n1 = 0;
        n2 = 0;
        N1 = 0;
        N2 = 0;
        LoC = 0;
        CLoC = 0;
        //Inicializar Operadores
        operadores.put("=", 0);
        operadores.put("+", 0);
        operadores.put("-", 0);
        operadores.put("*", 0);
        operadores.put("/", 0);
        operadores.put("%", 0);
        operadores.put("@", 0);
        operadores.put("&", 0);
        operadores.put("|", 0);
        operadores.put("^", 0);
        operadores.put("~", 0);
        operadores.put("<", 0);
        operadores.put(">", 0);
        operadores.put(":", 0);
        operadores.put("**", 0);
        operadores.put("//", 0);
        operadores.put("<<", 0);
        operadores.put(">>", 0);
        operadores.put("<=", 0);
        operadores.put(">=", 0);
        operadores.put("==", 0);
        operadores.put("!=", 0);
        operadores.put("->", 0);
        operadores.put("+=", 0);
        operadores.put("-=", 0);
        operadores.put("*=", 0);
        operadores.put("/=", 0);
        operadores.put("%=", 0);
        operadores.put("&=", 0);
        operadores.put("@=", 0);
        operadores.put("|=", 0);
        operadores.put("^=", 0);
        operadores.put("//=", 0);
        operadores.put(">>=", 0);
        operadores.put("<<=", 0);
        operadores.put("**=", 0);
        operadores.put("False" , 0);
        operadores.put("None" , 0);
        operadores.put("True" , 0);
        operadores.put("and" , 0);
        operadores.put("as" , 0);
        operadores.put("assert" , 0);
        operadores.put("break" , 0);
        operadores.put("class" , 0);
        operadores.put("continue" , 0);
        operadores.put("def" , 0);
        operadores.put("del" , 0);
        operadores.put("elif" , 0);
        operadores.put("else" , 0);
        operadores.put("except" , 0);
        operadores.put("finally" , 0);
        operadores.put("for" , 0);
        operadores.put("from" , 0);
        operadores.put("global" , 0);
        operadores.put("if" , 0);
        operadores.put("import" , 0);
        operadores.put("global" , 0);
        operadores.put("if" , 0);
        operadores.put("import" , 0);
        operadores.put("in" , 0);
        operadores.put("is" , 0);
        operadores.put("lambda" , 0);
        operadores.put("nonlocal" , 0);
        operadores.put("not" , 0);
        operadores.put("or" , 0);
        operadores.put("pass" , 0);
        operadores.put("raise" , 0);
        operadores.put("return" , 0);
        operadores.put("try" , 0);
        operadores.put("while" , 0);
        operadores.put("with" , 0);
        operadores.put("yield" , 0);

        operandos = new HashMap<String, Integer>();

        TextView tp = (TextView) findViewById(R.id.textView2);

        //Abrir Archivo
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(
                    new InputStreamReader(getAssets().open(fileToTest), "UTF-8"));
            String lineaActual;
            while ((lineaActual = reader.readLine()) != null) {
                //System.out.println("--------"+lineaActual);
                if (lineaActual.contains("#")) {
                    lineaActual = anularComentarioSharp(lineaActual);
                }
                if (lineaActual.length() > 0) {// No es Linea Vacia
                    LoC++; // Es Linea de Codigo
                    lineaActual = eliminaDelimitadores(lineaActual);
                    //System.out.println("--------"+lineaActual);
                    String[] palabrasDeLinea = separaEnPalabras(lineaActual);
                    for (String palabra : palabrasDeLinea) {
                        System.out.println("--------"+palabra);
                        if (operadores.containsKey(palabra)) {
                            System.out.println("operadores");
                            int valor = operadores.get(palabra);
                            System.out.println("valor: "+valor);
                            if (valor == 0) {
                                n1++;
                            }
                            N1++;
                            valor++;
                            operadores.put(palabra, valor);
                        } else {
                            System.out.println("no operador");
                            N2++;
                            try {
                                if (operandos.containsKey(palabra)) {
                                    int valor = operandos.get(palabra);
                                    valor++;
                                    operandos.put(palabra, valor);
                                } else {
                                    //int valor = operandos.get(palabra);
                                    int valor = 1;
                                    operandos.put(palabra, valor);
                                    n2++;
                                }
                            } catch (Exception e) {
                                System.out.println("Esto no existe Efren");
                            }
                        }
                    }
                }

            }

            }catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }


        float H = n1 * log(n1, 2) + n2 * log(n2, 2);
        float N = N1 + N2;
        float n = n1 + n2;
        float V = N * log(n, 2);
        float D = (n1 / 2) * (N2 / n2);
        float L = 1 / D;
        float E = V * D;
        float T = E / 18;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault());
        String currentDateandTime = sdf.format(new Date());
        String contenidoArchivo = "Resultados Metricas de "+fileToTest+"\n";
        contenidoArchivo = contenidoArchivo +" Prueba realizada: " + currentDateandTime+"\n";
        contenidoArchivo = contenidoArchivo +"A. Número de Operadores: " + n1+"\n";
        contenidoArchivo = contenidoArchivo +"B. Número de Operandos: " + n2+"\n";
        contenidoArchivo = contenidoArchivo +"C. Total de ocurrencias de los Operadores: " + N1+"\n";
        contenidoArchivo = contenidoArchivo +"D. Total de ocurrencias de los Operandos: " + N2+"\n";
        contenidoArchivo = contenidoArchivo +"1. Longitud Halstead o Densidad del Codigo: " + H+"\n";
        contenidoArchivo = contenidoArchivo +"2. Longitud del programa: " + N+"\n";
        contenidoArchivo = contenidoArchivo +"3. Tamaño del Vocabulario del programa: " + n+"\n";
        contenidoArchivo = contenidoArchivo +"4. Volumen del programa: " + V+"\n";
        contenidoArchivo = contenidoArchivo +"5. Nivel de Dificultad: " + D+"\n";
        contenidoArchivo = contenidoArchivo +"6. Dificultad del Programa: " + L+"\n";
        contenidoArchivo = contenidoArchivo +"7. Esfuerzo de Implementacion: " + E+"\n";
        contenidoArchivo = contenidoArchivo +"8. Tiempo de Implementacion: " + T+"\n";
        contenidoArchivo = contenidoArchivo +"9. Total Líneas de Codigo: " + LoC+"\n";
        contenidoArchivo = contenidoArchivo +"10. Total Líneas de Codigo Comentadas: " + CLoC+"\n";
        tp.setText(contenidoArchivo);
        tp.setMovementMethod(new ScrollingMovementMethod());
        //Guardar en LOG
        //String textoASalvar = contenidoArchivo;
        FileOutputStream fileOutputStream = null;
        FileInputStream fileInputStream = null;
        String historial = "";
        //Recuperando lo anterior
        //TextView tp = (TextView) findViewById(R.id.textView2);
        //FileInputStream fileInputStream = null;
        try {
            fileInputStream = openFileInput(FILE_LOG);
            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            String LineaTexto;
            StringBuilder stringBuilder = new StringBuilder();
            while ((LineaTexto =bufferedReader.readLine())!=null){
                stringBuilder.append(LineaTexto).append("\n");
            }
            historial = stringBuilder.toString();
            //tp.setMovementMethod(new ScrollingMovementMethod());
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(fileInputStream != null){
                try {
                    fileInputStream.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
        String textoASalvar = historial + "\n\n" + contenidoArchivo;
        //Guardado total
        try{
            fileOutputStream = openFileOutput(FILE_LOG,MODE_PRIVATE);
            fileOutputStream.write(textoASalvar.getBytes());
            Log.d("TAG1","Log Salvado en: " + getFilesDir() + "/" + FILE_LOG);
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(fileOutputStream != null){
                try{
                    fileOutputStream.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
        //Pre
        //appendStrToFile(getAssets()+""/*fileToTest*/,contenidoArchivo);
        /*
        tp.setText(contenidoArchivo);
        tp.setMovementMethod(new ScrollingMovementMethod());

        String textoASalvar = contenidoArchivo;
        FileOutputStream fileOutputStream =null;
        //fileOutputStream = openFileOutput(FILE_LOG, MODE_PRIVATE);
        try{
            fileOutputStream = openFileOutput(FILE_LOG,MODE_PRIVATE);
            fileOutputStream.write(textoASalvar.getBytes());
            Log.d("TAG1","Log Salvado en: " + getFilesDir() + "/" + FILE_LOG);
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(fileOutputStream != null){
                try{
                    fileOutputStream.close();
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }*/

        //Pre
        //appendStrToFile(getAssets()+""/*fileToTest*/,contenidoArchivo);

    }
    public static String anularComentarioSharp(String linea) {
        CLoC++;
        linea = linea.substring(0, linea.indexOf("#"));
        return linea;
    }

    public static String eliminaDelimitadores(String linea) {
        for (String delimitador : delimitadores) {
            linea = linea.replaceAll(delimitador, " ");
        }
        return linea;
    }

    public static String[] separaEnPalabras(String linea) {
        String[] palabras;
        String lineaNueva = linea;
        lineaNueva = lineaNueva.trim();
        lineaNueva = lineaNueva.replaceAll("\\s+", " ");
        palabras = lineaNueva.split(" ");

        return palabras;
    }

    static public float log(float valor, float base) {
        return (float) (Math.log(valor) / Math.log(base));
    }

    public static void appendStrToFile(String fileName, String str) {
        try {
            //FileWriter myWriter = new FileWriter(fileName);
            FileWriter myWriter = new FileWriter(fileName+"log.txt");
            myWriter.write(str);
            myWriter.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }


}