public class main {

    public static void main(String[] args)   {

        console cons = new console(args);
        stat stat_ = new stat();
        driver_file driv = new driver_file(cons.get_file(),
                                        cons.flag_a(),
                                        cons.get_prefix(),
                                        cons.get_path(),
                                        stat_);
        stat_.stat_show(cons.flag_s(),cons.flag_f());
        //cons.info();
    } 
}







