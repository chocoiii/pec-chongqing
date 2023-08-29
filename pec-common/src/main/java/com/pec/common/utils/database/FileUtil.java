package com.pec.common.utils.database;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import javax.swing.JFileChooser;
import javax.swing.JLabel;

/**
 * 此类中封装一些常用的文件操作。 所有方法都是静态方法，不需要生成此类的实例， 为避免生成此类的实例，构造方法被申明为private类型的。
 */

public class FileUtil {
	/**
	 * 私有构造方法，防止类的实例化，因为工具类不需要实例化。
	 */
	private FileUtil() {

	}

	/**
	 * 创建目录
	 * 
	 * @param filePath
	 * @return boolean
	 */
	public static final boolean createDirectory(String filePath) {
		File file = new File(filePath);
		if (!file.exists()) {
			return file.mkdirs();
		}
		return true;
	}

	/**
	 * 向文件中写入内容
	 * 
	 * @param filePath 要生成文件的绝对路径
	 * @modulecontent 文件的内容
	 */
	public static final void writeContentToFile(String filePath,
			String modulecontent) throws Exception {
		try {

			File file = new File(filePath);
			if (!file.exists()) {
				file.createNewFile();
			}

			// 建立BufferedWriter对象，并实例化writer
			BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(
					new FileOutputStream(filePath, true), "GBK"));
			// 将字符串写入文件
			writer.write(modulecontent);

			writer.close();

		} catch (IOException e) {
			System.out.println("文件写入出错,错误信息：" + e.getMessage());
			e.printStackTrace();
		}
	}

	/**
	 * 读取文件的内容 读取指定文件的内容
	 * 
	 * @param path
	 *            为要读取文件的绝对路径
	 * @return 以行读取文件后的内容。
	 * @since 1.0
	 */
	public static final String getFileContent(String path) throws IOException {
		String filecontent = "";
		try {
			File f = new File(path);
			if (f.exists()) {
				FileReader fr = new FileReader(path);
				BufferedReader br = new BufferedReader(fr); // 建立BufferedReader对象，并实例化为br
				String line = br.readLine(); // 从文件读取一行字符串
				// 判断读取到的字符串是否不为空
				while (line != null) {
					filecontent += line + "\n";
					line = br.readLine(); // 从文件中继续读取一行数据
				}
				br.close(); // 关闭BufferedReader对象
				fr.close(); // 关闭文件.
			}

		} catch (IOException e) {
			throw e;
		}
		return filecontent;
	}

	/**
	 * 读取项目中文件的内容
	 * 
	 * @return 以行读取文件后的内容。
	 * @since 1.0
	 */
	public static final String getFileContent() throws IOException {
		String filecontent = "";
		BufferedReader br = null;
		InputStream inputStream = null;
		try {
			inputStream = FileUtil.class
					.getResourceAsStream("/createProcedure.txt");
			br = new BufferedReader(new InputStreamReader(inputStream)); // 建立BufferedReader对象，并实例化为br
			String line = br.readLine(); // 从文件读取一行字符串
			// 判断读取到的字符串是否不为空
			while (line != null) {
				filecontent += line + "\n";
				line = br.readLine(); // 从文件中继续读取一行数据
			}
			br.close(); // 关闭BufferedReader对象
		} catch (IOException e) {
			throw e;
		}
		return filecontent;
	}
	
	
	/*
	 * 获取文件夹路径
	*/
	public static final String getDirectoryPath() {
		JFileChooser jfc=new JFileChooser();  
		jfc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);  
		jfc.showDialog(new JLabel(), "选择");  
		File file=jfc.getSelectedFile();
		if(file != null){
			return file.getAbsolutePath();
		} else {
			return null;
		}
	}
	
	/*
	 * 获取文件路径
	*/
	public static final String getFilePath() {
		JFileChooser jfc = new JFileChooser();
		jfc.setVisible(true);
		jfc.setFileSelectionMode(JFileChooser.FILES_ONLY);
		jfc.showOpenDialog(new JLabel());
//		jfc.showDialog(new JLabel(), "选择");
		File file=jfc.getSelectedFile();
		if(file != null){
			return file.getAbsolutePath();
		} else {
			return null;
		}
	}
	
	/*
	 * 将ByteArrayOutputStream 转换成 InputStreamk
	*/
	public static final ByteArrayInputStream streamTran(ByteArrayOutputStream in) {
        return new ByteArrayInputStream(in.toByteArray());
    }
	

	public static void main(String[] args) {
		try {
			String createSql = getFileContent();
			System.out.println("创建语句：" + createSql);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}