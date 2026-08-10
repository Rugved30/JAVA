package loops;

public class Words {
	public static void main(String[] args) {
		String[] words = {"hi", "hello", "world", "Java"};
		
		int temp=0;
		int index=0;
		for(int i=0;i<words.length;i++) {
			int count=0;
			for(int j=0;j<words[i].length();j++) {
				count++;
			}
			if(count>temp) {
				temp=count;
				index=i;
			}
		}
		System.out.println(words[index]);
	}
}
