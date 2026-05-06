package sit_test;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.net.Socket;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Pattern;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.xml.sax.InputSource;

public class TestPubUtil {
	public static String prettyfmt(String xmlString,int indent,boolean ignoreDeclaration ) {
		String xmlStringFmt="";
		try {
			InputSource src=new InputSource(new StringReader(xmlString));
			Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(src);
			
			TransformerFactory transformerFactory = TransformerFactory.newInstance();
			transformerFactory.setAttribute("indent-number", indent);
			Transformer transformer =transformerFactory.newTransformer();
			transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
			transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, ignoreDeclaration ? "yes" : "no");
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
			
			Writer out = new StringWriter();
			transformer.transform(new DOMSource(document), new StreamResult(out));
			xmlStringFmt = out.toString();
			return xmlStringFmt;
			
		} catch (Exception e) {
			// TODO: handle exception
			throw new RuntimeException( " Error occurs when prettyfmt xml:\n" + xmlString,e);
		}
	}
	
	
	public static String SocketToMlppDev(String reqStr,String runStr) throws Exception {

		String ipStr ="";
		int port =0;
		if("DEV".equals(runStr)){
			ipStr ="40.16.31.72";
			port = 10001;			
		}else if("SIT".equals(runStr)){
			ipStr ="40.16.31.241";
			port = 10001;	
		}else if("UAT".equals(runStr)){
//			ipStr ="40.16.200.2";
			ipStr ="40.16.31.52";
//			ipStr ="40.16.31.89";
			port = 10001;
		}else if("PRE".equals(runStr)){
			ipStr ="40.16.31.137";
			port = 10001;	
		}else{
			throw new Exception("环境错误");
		}
			
		
		
		//1.创建socket对象
		Socket sc=new Socket(ipStr,port);

		//2从连接通道中获取输出流
		OutputStream os = sc.getOutputStream();
		
		//写入数据，并将字符串转为字节
//		String reqStr="00001673                0302023061367718054 lppqry0160                030030800                                             <?xml version=\"1.0\" encoding=\"UTF-8\"?><root><object name=\"input\"><field name=\"mert_tp\" value=\"1\"/><field name=\"mert_no\" value=\"0100040001\"/><field name=\"pay_no\" value=\"111111\"/><field name=\"month\" value=\"000000\"/></object><object name=\"sys\"><field name=\"prcscd\" value=\"1650\"/><field name=\"debug\" value=\"\"/><field name=\"timeout\" value=\"60\"/></object><object name=\"comm_req\"><field name=\"huihuaid\" value=\"\"/><field name=\"qudaohao\" value=\"030\"/><field name=\"farendma\" value=\"9999\"/><field name=\"jiaoyirq\" value=\"20230613\"/><field name=\"jiaoyijg\" value=\"688002\"/><field name=\"jiaoyigy\" value=\"QJ0024\"/><field name=\"jiaoyima\" value=\"1650\"/><field name=\"waibclma\" value=\"\"/><field name=\"waibjymc\" value=\"\"/><field name=\"waiblius\" value=\"02720230613067718055\"/><field name=\"waibriqi\" value=\"20230613\"/><field name=\"jiaoyilx\" value=\"1\"/><field name=\"ipdizhii\" value=\"\"/><field name=\"zhongdhm\" value=\"\"/><field name=\"querenbz\" value=\"\"/><field name=\"yanyinjg\" value=\"\"/><field name=\"sfzhecjg\" value=\"\"/><field name=\"ercdxinx\" value=\"\"/><field name=\"sacdxinx\" value=\"\"/><field name=\"f55yxinx\" value=\"\"/><field name=\"f55yzrxx\" value=\"\"/><field name=\"iccdsybs\" value=\"\"/><field name=\"zhaiyodm\" value=\"\"/><field name=\"zhaiyoms\" value=\"\"/><field name=\"shoqlius\" value=\"\"/><field name=\"shoqguiy\" value=\"\"/><field name=\"shoqjigo\" value=\"\"/><field name=\"kaxulieh\" value=\"\"/><field name=\"youwkabz\" value=\"\"/><array name=\"jiamixxlst\" length=\"1\"><object name=\"\"><field name=\"jiamizdm\" value=\"kehuzhao\"/><field name=\"mimazidm\" value=\"jiaoymma\"/></object></array></object></root>";
//		String reqStr1="你好 你好";
		os.write(reqStr.getBytes());
		os.flush();
		//os.write(reqStr1.getBytes());
		
		//创建字节输出流
		DataInputStream is =new DataInputStream(sc.getInputStream());
//		byte[] b = new byte[8];
//		is.read(b);
//		String lendata = new String (b);
//		int length = Integer.parseInt(lendata);
		//byte [] data = Integer.parseInt(length);
		ByteArrayOutputStream outSteam = new ByteArrayOutputStream();
		byte[] data=new byte[409600000];
		int len=-1;
		while ((len = is.read(data)) != -1){
			outSteam.write(data,0,len);
		}
		String bStr=new String(outSteam.toByteArray(),"UTF-8");
		System.out.println("响应报文原字节转字符串后：" + bStr);
		
		
		String resbefor=bStr.substring(0,123);
//		System.out.println("响应报文前部分：" + resbefor + "结束（结束两个字不算）");
		String resXmlStr=bStr.substring(124, bStr.length());
//		System.out.println("响应报文XML：" + resXmlStr);
//		System.out.println("响应报文XML格式化后：\n" + bStr.substring(124, bStr.length()));
		String resXmlStrFmt=TestPubUtil.prettyfmt(bStr.substring(124, bStr.length()),2,false);
		System.out.println("响应报文XML格式化后：\n" + resXmlStrFmt);
//		resXmlStrFmt="响应报文XML格式化后：\n" + resXmlStrFmt;
		
		//3.释放资源
		is.close();
		os.close();
		sc.close();
		return resXmlStrFmt;
		
//		sc.shutdownOutput();
	}
	
	//计算字符串中汉字个数,（计算utf8长度的话，是3，所以在原有长度基础上增加需要加 两倍 个数的汉字，加上原字符串中已经算了1倍汉字个数）
	public static int matchesNum(String reqStr) {
		int amount = 0;
		for (int i=0; i< reqStr.length();i++){
			boolean matches = Pattern.matches("^[\u4E00-\u9FA5]{0,}$", "" + reqStr.charAt(i));
			if (matches){
				amount++;
			}
			
		}
		return amount;
		
//		sc.shutdownOutput();
	}
	
	//获取外部流水号
	public static String getWaiblius(String qudaohao,String testStr) {
//	public static void main(String[] args) {
		
		String waiblius = "";
		Date date=new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
		String newDate = sdf.format(date);
		String day = newDate.substring(0, 8);
		String time = newDate.substring(8, 14);
		String seq3Str = newDate.substring(14, 17);
		waiblius=qudaohao + day + time + testStr +seq3Str;
		
		System.out.println("拼装流水号-waiblius:" + waiblius);
		return waiblius;
	}

}
