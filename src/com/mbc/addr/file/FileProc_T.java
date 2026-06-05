package com.mbc.addr.file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import com.mbc.addr.dto.AddressBookDTO_T;

public class FileProc_T {
	private File file;
	
	public FileProc_T(String filename) {
		file = new File("C:/tmp/"+filename+".txt");
		
		try {
			if( file.createNewFile()) {
				System.out.println("파일 생성 성공");
			}else {
				System.out.println("파일 생성 실패");
			}// 사실 else문은 굳이 필요가 없다. 이미 파일 있으면 생성을 안 하고 얘가 떠버리니까1!!!!!!
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	// data save
	public void save(String[] arr) {
		try {
			PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(file)));
			
			for(String str:arr) {
				pw.println(str);
			}
			pw.close();
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	// data load
	public String[] load() {
		
		List<String> strList = new ArrayList<String>();
		
		try {
			BufferedReader br = new BufferedReader(new FileReader(file));
			
			String str = "";
			while((str = br.readLine())!=null) {
				strList.add(str);
			}
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		String[] arr = new String[strList.size()];
		for (int i = 0; i < strList.size(); i++) {
			arr[i]=strList.get(i);
		}
		
		return arr;
	}
	
}
