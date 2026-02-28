package abcd;

public class Defanging_an_IP_Address {
    public static void main(String[] args) {

    }

    public String defangIPaddr(String address) {
        return address.replace(".","[.]");
    }

//    public String defangIPaddr(String address) {
//        String fi = "[.]";
//        for(int i=0; i<address.length(); i++){
//            if(address.charAt(i) == '.'){
//                String t1 = address.substring(0, i);
//                String t2 = address.substring(i+1);
//                address = t1 + fi + t2;
//                i +=2;
//            }
//        }
//        return address;
//    }
}
