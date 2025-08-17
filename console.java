import java.util.ArrayList;

public class console{   
    ArrayList<String> file = new ArrayList<String>();
    String prefix = "";
    String path = "";
    boolean flag_a = false,
            flag_s = false,
            flag_f = false;

    public console(String[] args){
        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-a":     
                    flag_a = true;
                    break;
                case "-p":
                    prefix = args[i+1];
                    break;
                case "-o":
                    path = args[i+1];
                    break;
                case "-s":
                    flag_s = true;
                    break;
                case "-f":
                    flag_f = true;
                    break;
                default:
                    if(args[i].contains(".txt"))
                        file.add(args[i]);
                        
            }
        }

        if(file.size() == 0)
            System.out.println("не указан не один .txt файл");

    }


    public ArrayList<String> get_file(){
        return file;
    }

    public String get_prefix(){
        return prefix;
    }

    public String get_path(){
        return path;
    }

    public boolean flag_a(){
        return flag_a;
    }

    public boolean flag_s(){
        return flag_s;
    }

    public boolean flag_f(){
        return flag_f;
    }

    public void info(){
        System.out.println("-a: " + flag_a);
        System.out.println("-s: " + flag_s);
        System.out.println("-f: " + flag_f);
        System.out.println("-p: " + prefix);
        System.out.println("-o: " + path);
    }
}