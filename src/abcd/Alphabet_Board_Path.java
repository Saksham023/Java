package abcd;

public class Alphabet_Board_Path {
    public static void main(String[] args) {

    }

    public String alphabetBoardPath(String target) {
        int row = 0, col = 0;
        StringBuilder ans = new StringBuilder();
        for(int i=0; i<target.length(); i++){
            char ch = target.charAt(i);
            int id = ch - 'a';
            int cr = id/5;
            int cc = id%5;

            if(ch=='z'){
                if(cc > col){
                    int diff = cc-col;
                    for(int x=0; x<diff; x++){
                        ans.append('R');
                    }
                }
                else if(cc < col){
                    int diff = col-cc;
                    for(int x=0; x<diff; x++){
                        ans.append('L');
                    }
                }

                if(cr > row){
                    int diff = cr-row;
                    for(int x=0; x<diff; x++){
                        ans.append('D');
                    }
                }
                else if(cr < row){
                    int diff = row-cr;
                    for(int x=0; x<diff; x++){
                        ans.append('U');
                    }
                }
            }
            else{
                if(cr > row){
                    int diff = cr-row;
                    for(int x=0; x<diff; x++){
                        ans.append('D');
                    }
                }
                else if(cr < row){
                    int diff = row-cr;
                    for(int x=0; x<diff; x++){
                        ans.append('U');
                    }
                }

                if(cc > col){
                    int diff = cc-col;
                    for(int x=0; x<diff; x++){
                        ans.append('R');
                    }
                }
                else if(cc < col){
                    int diff = col-cc;
                    for(int x=0; x<diff; x++){
                        ans.append('L');
                    }
                }
            }
            row = cr;
            col = cc;

            ans.append('!');
        }

        return ans.toString();
    }
}
