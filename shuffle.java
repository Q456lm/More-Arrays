public class shuffle {

    public static int random(int num1,int num2){ //Generates a random number between two values
        int num3=(num2-num1)+1;
        int ran_num = (int) (Math.random()*num3)+num1;
        return ran_num;
    }

    public static String[] shuffle(String[] playlist){
        for (int index = 0; index < playlist.length; index++){
            int randy = random(0,playlist.length);

            String temp = playlist[index];
            playlist[index] = playlist[randy];
            playlist[randy] = temp;
        }
        String[] new_list = playlist;
        return new_list;
    }
    public static void main(String[] args) {
        String[] playlist = {"Shake It Off - Taylor Swift",
        "I Love You - Barney",
        "Baby Shark - Pinkfong",
        "Never Gonna Give You Up - Rick Astley",
        "Axel F (Crazy Frog) - Crazy Frog",
        "Gangnam Style - PSY",
        "What Does the Fox Say? - Ylvis"};

        playlist = shuffle(playlist);
        int count = 0;
        System.out.println("Shuffled playlist: ");
        for (String song : playlist){
            count++;
            System.out.println(count+". "+song+", ");
        }

    }
}
