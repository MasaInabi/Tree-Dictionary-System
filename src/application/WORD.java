package application;
//MASA AHMAD
//1231024
public class WORD {


	    private String word;
	    private String englishMeaning;
	    private String arabicMeaning;
	    private String example;
	    private String type;

	    public WORD(String word, String englishMeaning, String arabicMeaning,String example, String type) {
	        this.word = word;
	        this.englishMeaning = englishMeaning;
	        this.arabicMeaning = arabicMeaning;
	        this.example = example;
	        this.type = type;
	    }

	    public String getWord() {
	        return word;
	    }

	    public String getEnglishMeaning() {
	        return englishMeaning;
	    }

	    public String getArabicMeaning() {
	        return arabicMeaning;
	    }

	    public String getExample() {
	        return example;
	    }

	    public String getType() {
	        return type;
	    }

	    public void setEnglishMeaning(String englishMeaning) {
	        this.englishMeaning = englishMeaning;
	    }

	    public void setArabicMeaning(String arabicMeaning) {
	        this.arabicMeaning = arabicMeaning;
	    }

	    public void setExample(String example) {
	        this.example = example;
	    }

	    public void setType(String type) {
	        this.type = type;
	    }

	    @Override
	    public String toString() {
	        return word + " - " + englishMeaning + " - " + arabicMeaning;
	    }
	}
