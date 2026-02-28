package abcd;

public class Simplify_Path {
    public static void main(String[] args) {

    }

    public String simplifyPath(String path) {
        if(path.length() == 1){
            return path;
        }
        if(path.length() > 1 && path.charAt(path.length()-1) == '/'){
            path = path.substring(0, path.length()-1);
        }

        for(int i=0; i<path.length(); i++){
            if(path.charAt(i) == '/'){
                int count = 1;
                int temp = i+1;
                while(temp < path.length() && path.charAt(temp) == '/'){
                    count++;
                    temp++;
                }
                if(count > 1){
                    path = path.substring(0, i+1) + path.substring(i+count);
                }
            }
        }

        for(int i=0; i<path.length(); i++){
            if(path.charAt(i) == '.'){
                int count = 1;
                int temp = i+1;
                while(temp < path.length() && path.charAt(temp) == '.'){
                    count++;
                    temp++;
                }
                if(count < 3){
                    path = path.substring(0, i) + path.substring(i+count);
                }
                else{
                    i += count;
                }
                i--;
            }
        }

        return path;


    }
}
