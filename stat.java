public class stat{
    Long min_int, max_int, sum_int = 0L;      
    int  num_int  = 0;
    double min_float, max_float, sum_float = 0;      
    int num_float = 0;
    int min_string, max_string, num_string  = 0;

    public void num_int_add(Long x){
        sum_int = sum_int + x;
        num_int = num_int + 1;
        if(num_int == 1){
            min_int = x;
            max_int = x;
        }

        if(x < min_int)
            min_int = x;
        if(x > max_int )
            max_int = x; 
    }

    public void num_float_add(double x){
        sum_float = sum_float + x;
        num_float = num_float + 1;
        if(num_float == 1){
            min_float = x;
            max_float = x;
        }

        if(x < min_float)
            min_float = x;
        if(x > max_float )
            max_float = x; 
    }

    public void num_string_add(String str){
        num_string = num_string + 1;
        if(num_string == 1){
            min_string = str.length();
            max_string = str.length();
        }
        if(str.length() < min_string)
            min_string = str.length();
        if(str.length() > max_string)
            max_string = str.length();
    }

    public void stat_show(boolean flag_s,boolean flag_f){
        if((flag_s | flag_f) & num_int != 0)
            System.out.println("в int.txt    записано: "+num_int);
        if(flag_f & num_int != 0)
            System.out.println( "min: "+min_int+
                                "\nmax: "+max_int+
                                "\nсумма: "+sum_int+
                                "\nсреднее: "+sum_int/num_int+
                                "\n--------");
        if((flag_s | flag_f) & num_float != 0)
            System.out.println("в float.txt  записано: "+num_float);
        if((flag_f | flag_f) & num_float != 0)
            System.out.println( "min: "+min_float+
                                "\nmax: "+max_float+
                                "\nсумма: "+sum_float+
                                "\nсреднее: "+sum_float/num_float+
                                "\n--------");
        if((flag_s | flag_f) & num_string != 0)
            System.out.println("в string.txt записано: "+num_string);
        if(flag_f & num_string != 0)
            System.out.println( "min длина строки: "+min_string+
                                "\nmax длина строки: "+max_string);
    }
}