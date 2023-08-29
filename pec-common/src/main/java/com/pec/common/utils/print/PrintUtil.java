package com.pec.common.utils.print;

import java.awt.print.Book;
import java.awt.print.PageFormat;
import java.awt.print.Paper;
import java.awt.print.PrinterJob;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import javax.print.Doc;
import javax.print.DocFlavor;
import javax.print.DocPrintJob;
import javax.print.PrintException;
import javax.print.PrintService;
import javax.print.SimpleDoc;
import javax.print.attribute.HashPrintRequestAttributeSet;
import javax.print.attribute.PrintRequestAttributeSet;
import javax.print.attribute.standard.Copies;
import javax.print.attribute.standard.Sides;

import com.pec.common.utils.StrUtil;
import org.apache.pdfbox.io.RandomAccessBuffer;
import org.apache.pdfbox.pdfparser.PDFParser;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.printing.PDFPrintable;
import org.apache.pdfbox.printing.Scaling;

/*
 * 打印工具类
 */
public class PrintUtil {

	/**
	 * @param file:传入文件
	 * @param printerName: 打印机名称
	 */
	public static void JPGPrint(File file,String printerName) throws PrintException {
		if (file == null) {
			System.err.println("缺少打印文件");
		}
		InputStream fis = null;
		try {
			// 设置打印格式，如果未确定类型，可选择autosense
			DocFlavor flavor = DocFlavor.INPUT_STREAM.JPEG;
			// 设置打印参数
			PrintRequestAttributeSet aset = new HashPrintRequestAttributeSet();
			aset.add(new Copies(1)); //份数
			//aset.add(MediaSize.ISO.A4); //纸张
			// aset.add(Finishings.STAPLE);//装订
			aset.add(Sides.DUPLEX);//单双面
			// 定位打印服务
			PrintService printService = null;
			if (printerName != null) {
				//获得本台电脑连接的所有打印机
				PrintService[] printServices = PrinterJob.lookupPrintServices();
				if(printServices == null || printServices.length == 0) {
					System.out.print("打印失败，未找到可用打印机，请检查。");
					return ;
				}
				//匹配指定打印机
				for (int i = 0;i < printServices.length; i++) {
					System.out.println(printServices[i].getName());
					if (printServices[i].getName().contains(printerName)) {
						printService = printServices[i];
						break;
					}
				}
				if(printService==null){
					System.out.print("打印失败，未找到名称为" + printerName + "的打印机，请检查。");
					return ;
				}
			}
			fis = new FileInputStream(file); // 构造待打印的文件流
			Doc doc = new SimpleDoc(fis, flavor, null);
			DocPrintJob job = printService.createPrintJob(); // 创建打印作业
			job.print(doc, aset);
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		} finally {
			// 关闭打印的文件流
			if (fis != null) {
				try {
					fis.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}

	/**
	 * @param file:传入文件
	 * @param printerName: 打印机名称
	 */
	public static void PDFprint(File file ,String printerName) throws Exception {
		PDDocument document = null;
		try {
			document = PDDocument.load(file);
			PrinterJob printJob = PrinterJob.getPrinterJob();
			printJob.setJobName(file.getName());
			if (printerName != null) {
				// 查找并设置打印机
				//获得本台电脑连接的所有打印机
				PrintService[] printServices = PrinterJob.lookupPrintServices();                			 
				if(printServices == null || printServices.length == 0) {
					System.out.print("打印失败，未找到可用打印机，请检查。");
					return ;
				}
				PrintService printService = null;
				//匹配指定打印机
				for (int i = 0;i < printServices.length; i++) {
					System.out.println(printServices[i].getName());
					if (printServices[i].getName().contains(printerName)) {
						printService = printServices[i];
						break;
					}
				}
				if(printService!=null){
					printJob.setPrintService(printService);
				}else{
					System.out.print("打印失败，未找到名称为" + printerName + "的打印机，请检查。");
					return ;
				}
				//设置纸张及缩放
				PDFPrintable pdfPrintable = new PDFPrintable(document, Scaling.ACTUAL_SIZE);
				//设置多页打印
				Book book = new Book();
				PageFormat pageFormat = new PageFormat();
				//设置打印方向
				pageFormat.setOrientation(PageFormat.PORTRAIT);//纵向
				pageFormat.setPaper(getPaper());//设置纸张
				book.append(pdfPrintable, pageFormat, document.getNumberOfPages());
				printJob.setPageable(book);
				printJob.setCopies(1);//设置打印份数
				//添加打印属性
				HashPrintRequestAttributeSet pars = new HashPrintRequestAttributeSet();
				pars.add(Sides.DUPLEX); //设置单双页
				printJob.print(pars);
			}
		}finally {
			if (document != null) {
				try {
					document.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}


	/**
	 * @param inputStream:文件流信息
	 * @param fileName：文件名称
	 * @param printerName: 打印机名称
	 * @param printNum: 打印份数
	 * @param printSided: 单双页属性
	 */
	public static void PDFprint(InputStream inputStream ,String fileName,String printerName,String printNum ,String printSided) throws Exception {
		PDDocument document = null;
		try {
			//加载 pdf 文档
			PDFParser parser = new PDFParser(new RandomAccessBuffer(inputStream));
			parser.parse();
			document = parser.getPDDocument();
			PrinterJob printJob = PrinterJob.getPrinterJob();
			printJob.setJobName(fileName);
			if (printerName != null) {
				// 查找并设置打印机
				//获得本台电脑连接的所有打印机
				PrintService[] printServices = PrinterJob.lookupPrintServices();                			 
				if(printServices == null || printServices.length == 0) {
					System.out.print("打印失败，未找到可用打印机，请检查。");
					return ;
				}
				PrintService printService = null;
				//匹配指定打印机
				System.out.println("开始遍历打印机，查看是否有符合要求的");
				for (int i = 0;i < printServices.length; i++) {
					System.out.println(printServices[i].getName());
					if (printServices[i].getName().contains(printerName)) {
						System.out.println("符合要求的打印机名称："+printServices[i].getName());
						printService = printServices[i];
						break;
					}
				}
				if(printService!=null){
					printJob.setPrintService(printService);
				}else{
					System.out.print("打印失败，未找到名称为" + printerName + "的打印机，请检查。");
					return ;
				}
				//设置纸张及缩放
				PDFPrintable pdfPrintable = new PDFPrintable(document, Scaling.ACTUAL_SIZE);
				//设置多页打印
				Book book = new Book();
				PageFormat pageFormat = new PageFormat();
				//设置打印方向
				pageFormat.setOrientation(PageFormat.PORTRAIT);//纵向
				pageFormat.setPaper(getPaper());//设置纸张
				book.append(pdfPrintable, pageFormat, document.getNumberOfPages());
				printJob.setPageable(book);
				if(StrUtil.isEmpty(printNum)){ //设置打印份数
					printJob.setCopies(1);
				} else {
					printJob.setCopies(StrUtil.ObjToInt(printNum));
				}
				//添加打印属性
				HashPrintRequestAttributeSet pars = new HashPrintRequestAttributeSet();
				if(StrUtil.isEmpty(printSided) || "1".equals(printSided)){ //设置单双页
					pars.add(Sides.ONE_SIDED); //设置单页
				} else if("2".equals(printSided)){
					pars.add(Sides.DUPLEX); //设置双页
				}
				System.out.println("开始执行打印任务");
				printJob.print(pars);
				System.out.println("打印完成");
			}
		}finally {
			if (document != null) {
				try {
					document.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}


//	public static void printWord(String filePath, String printerName){
//		//      初始化线程
//		ComThread.InitSTA();
//		ActiveXComponent word = new ActiveXComponent("Word.Application");
//		//设置打印机名称
//		word.setProperty("ActivePrinter", new Variant(printerName));
//		// 这里Visible是控制文档打开后是可见还是不可见，若是静默打印，那么第三个参数就设为false就好了
//		Dispatch.put(word, "Visible", new Variant(false));
//		// 获取文档属性
//		Dispatch document = word.getProperty("Documents").toDispatch();
//		// 打开激活文挡
//		Dispatch doc=Dispatch.call(document, "Open", filePath).toDispatch();
//		//Dispatch doc = Dispatch.invoke(document, "Open", Dispatch.Method,
//		//  new Object[] { filePath }, new int[1]).toDispatch();
//		try{
//			Dispatch.callN(doc, "PrintOut");
//			System.out.println("打印成功！");
//		}catch (Exception e){
//			e.printStackTrace();
//			System.out.println("打印失败");
//		}finally {
//			try {
//				if (doc != null) {
//					Dispatch.call(doc, "Close", new Variant(0));//word文档关闭
//				}
//			} catch (Exception e2) {
//				e2.printStackTrace();
//			}
//			//退出
//			word.invoke("Quit", new Variant[0]);
//			//释放资源
//			ComThread.Release();
//			ComThread.quitMainSTA();
//		}
//	}

	//word转化pdf，传入转换前的文件路径（例："E:\\a.docx"）和转换后的文件路径（例："E:\\a.pdf"）
//	public static void wordToPDF(String sFilePath,String toFilePath) {
//		System.out.println("启动 Word...");
//		long start = System.currentTimeMillis();
//		ActiveXComponent app = null;
//		Dispatch doc = null;
//		try {
//			app = new ActiveXComponent("Word.Application");
//			app.setProperty("Visible", new Variant(false));
//			Dispatch docs = app.getProperty("Documents").toDispatch();
//			doc = Dispatch.call(docs, "Open", sFilePath).toDispatch();
//			System.out.println("打开文档:" + sFilePath);
//			System.out.println("转换文档到 PDF:" + toFilePath);
//			File tofile = new File(toFilePath);
//			if (tofile.exists()) {
//				tofile.delete();
//			}
//			Dispatch.call(doc, "SaveAs", toFilePath, // FileName
//					17);//17是pdf格式
//			long end = System.currentTimeMillis();
//			System.out.println("转换完成..用时：" + (end - start) + "ms.");
//
//		} catch (Exception e) {
//			System.out.println("========Error:文档转换失败：" + e.getMessage());
//		} finally {
//			Dispatch.call(doc, "Close", false);
//			System.out.println("关闭文档");
//			if (app != null)
//				app.invoke("Quit", new Variant[]{});
//		}
//		// 如果没有这句话,winword.exe进程将不会关闭
//		ComThread.Release();
//	}


	public static Paper getPaper() {
		Paper paper = new Paper();
		// 默认为A4纸张，对应像素宽和高分别为 595, 842
		int width = 595;
		int height = 842;
		// 设置边距，单位是像素，10mm边距，对应 28px
		int marginLeft = 10;
		int marginRight = 0;
		int marginTop = 10;
		int marginBottom = 0;
		paper.setSize(width, height);
		// 下面一行代码，解决了打印内容为空的问题
		paper.setImageableArea(marginLeft, marginRight, width - (marginLeft + marginRight), height - (marginTop + marginBottom));
		return paper;
	}


	public static void main(String[] args) {
		//获得本台电脑连接的所有打印机
		PrintService[] printServices = PrinterJob.lookupPrintServices();
		if(printServices == null || printServices.length == 0) {
			System.out.print("打印失败，未找到可用打印机，请检查。");
		}
	}
}
