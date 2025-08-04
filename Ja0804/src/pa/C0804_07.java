package pa;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class C0804_07 {

	public static void main(String[] args) throws Exception {
		
		//파일복사
		File f = new File("c:/aaa/bbb.jpeg");
		FileInputStream fis = new FileInputStream(f);
		FileOutputStream fos = new FileOutputStream("c:/bbb/a2.jpeg");
		
		while(true) {
			int read = fis.read();
			if(read == -1) break;
			fos.write(read);
		}
		fis.close();
		fos.close();
		System.out.println("파일복사완료");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		// FileInputStream을 이용한 문자출력
//		File f = new File("c:/aaa/a1.txt");
//		try {
//			FileInputStream fis = new FileInputStream(f);
//			int read = 0;
//			while((read = fis.read()) != -1 ) {
//				System.out.print((char)read);
//			}
//			System.out.println();
//			fis.close();
//		} catch (Exception e) {e.printStackTrace();}
//			
//		System.out.println("프로그램 종료");
//		
//		
		
	}

}
