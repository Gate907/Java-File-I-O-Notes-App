
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileIO {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
			File fp=new File("todo.txt");
			
			if(fp.createNewFile()) {
				System.out.println("File Created");
			}
			else {
				System.out.println("File Already Exists..");
			}
			
			
			
		int ch;
		do{
			System.out.println();
			System.out.println("1. Write Data "+"\n"+"2. Read Data"+"\n"+"3. Delete All Notes");
			System.out.println("Enter your Choice :");
			
			ch=sc.nextInt();
			sc.nextLine();
			switch(ch){
				case 1:{
					FileWriter fw=new FileWriter(fp,true);
					System.out.println("Enter Text Here :");
					String str=sc.nextLine();
					fw.write(str + System.lineSeparator());
					System.out.println("File are Writed...");
					fw.close();
					break;
				}
				case 2:
					{
						Scanner reader=new Scanner(fp);
						
						if(reader.hasNextLine()){
							
						while(reader.hasNextLine()) {
							String data=reader.nextLine();
							System.out.println(data);
						}
						reader.close();
						}
						break;
					}

				case 3 :
					{if(fp.delete()){
						System.out.print("File Are Deleted");
					}else{
						System.out.println("Failed in deleting the file.");
					}
						break;
					}
				default:
					System.out.print("Invalid Choice.... "); break;
			
			}
		}while(ch!=4);
		sc.close();

}
}
