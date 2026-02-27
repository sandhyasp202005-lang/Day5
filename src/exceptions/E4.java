package exceptions;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class E4 {
    static void main(String[] args) throws IOException {
        String str;
        //try()-> try with resource
        try(BufferedReader br=new BufferedReader(new InputStreamReader(System.in))) {
            System.out.println("Enter any Data");
            str=br.readLine();
            System.out.println(str);
            br.close();  //Not needed-Closed Automatically by Autocloseable
        }
    }
}
