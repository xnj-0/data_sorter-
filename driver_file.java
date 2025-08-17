import java.util.ArrayList;

import java.util.Scanner;
import java.io.*;

public class driver_file{
    driver_file(ArrayList<String> file, boolean flag_a, String prefix, String path, stat stat_) {
        for(int j = 0; j < file.size(); j++)
            try{
            Scanner scanner = new Scanner(new File(file.get(j)));

            File path_int = new File(path+prefix+"int.txt");
            File path_flo = new File(path+prefix+"float.txt");
            File path_str = new File(path+prefix+"string.txt");

            PrintWriter int_pw = new PrintWriter(new FileWriter(path_int, flag_a));
            PrintWriter flo_pw = new PrintWriter(new FileWriter(path_flo, flag_a));
            PrintWriter str_pw = new PrintWriter(new FileWriter(path_str, flag_a));

            while(scanner.hasNextLine()){   
                String str = scanner.nextLine();
                if(int_check(str)){
                    int_pw.println(str);
                    stat_.num_int_add(Long.parseLong(str));
                }else if(float_check(str)){
                    flo_pw.println(str);
                    stat_.num_float_add(Double.parseDouble(str));
                }else{
                    str_pw.println(str);
                    stat_.num_string_add(str);
                }
            }

            int_pw.close();
            flo_pw.close();
            str_pw.close();
            scanner.close();
            flag_a = true;

            empty_file(path_int);
            empty_file(path_flo);
            empty_file(path_str);

            }catch(FileNotFoundException e){
                e.printStackTrace();
            }
            catch(IOException e){
                e.printStackTrace();
            }
    }

    void empty_file(File file){
        if(file.length() == 0) 
            file.delete();
    }

    public static boolean int_check(String str){

        try{
            long longValue = Long.parseLong(str);
            return true;
        } catch (NumberFormatException e){
            return false;
        }

        }  


    public static boolean float_check(String str){

        try{
            double doubleValue = Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e){
            return false;
        }
         
        } 
          
}
