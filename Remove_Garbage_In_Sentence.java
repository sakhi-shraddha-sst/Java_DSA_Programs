import java.util.ArrayList;

public class Remove_Garbage_In_Sentence {

    public static void main(String[] args){
        String sentence = "i am@ inte#1rested& in te@st3in$g";
        // i am interested in testing

        String arr_sentence[] = sentence.split(" ");
        int len_arr_sentence = arr_sentence.length;

        StringBuilder string_builder_clean = new StringBuilder();
        StringBuilder string_builder_junk = new StringBuilder();

        ArrayList<String> clean = new ArrayList<>();

        for(int i = 0; i < len_arr_sentence; i++){
            String word = arr_sentence[i];
            int len_word = word.length();

            for(int j=0; j<len_word; j++){
                char letter = word.charAt(j);
                boolean test1 = Character.isLetter(letter);

                if(test1)
                {
                    string_builder_clean.append(letter);
                }
                else{
                    string_builder_junk.append(letter);

                }
            }

            String clean_word = string_builder_clean.toString();
            clean.add(clean_word);
            string_builder_clean.setLength(0);


        }
        System.out.println(clean);
        System.out.println(String.join(" ", clean));

        String junk_word = string_builder_junk.toString();
        System.out.println(junk_word);
    }
}
