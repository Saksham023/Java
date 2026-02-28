package abcd;

public class Day_of_the_Week {
    public static void main(String[] args) {

    }

    public String dayOfTheWeek(int day, int month, int year) {
        String [] days = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
        int y = 2023;
        int dy = 0;

        int [] mon = {3,3,6,1,4,6,2,5,0,3,5};
        int [] leap = {3,4,0,2,5,0,3,6,1,4,6};

        if(year < y){
            int count = 0;
            for(int i=year; i<y; i++){
                if(i%4 == 0){
                    count++;
                }
                count++;
            }
            dy = ((-count)%7) + 7;
            if(month > 1){
                if(year%4 == 0){
                    dy += leap[month-2];
                }
                else{
                    dy += mon[month-2];
                }
            }
            dy += (day - 1);
            int fi = dy%7;
            return days[fi];
        }

        if(year == y){
            if(month > 1){
                if(year%4 == 0){
                    dy += leap[month-2];
                }
                else{
                    dy += mon[month-2];
                }
            }
            dy += (day - 1);
            int fi = dy%7;
            return days[fi];
        }

        // yaer > y
        int count = 0;
        for(int i=y; i<year; i++){
            if(i%4 == 0){
                count++;
            }
            count++;
        }
        dy = count%7;
        if(month > 1){
            if(year%4 == 0 && year != 2100){
                dy += leap[month-2];
            }
            else{
                dy += mon[month-2];
            }
        }
        dy += (day - 1);
        int fi = dy%7;
        return days[fi];
    }
}