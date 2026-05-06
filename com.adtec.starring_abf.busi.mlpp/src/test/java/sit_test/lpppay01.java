package sit_test;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.UnknownHostException;

//测试代码，缴费（lpppay01）
public class lpppay01 {
	public static void main(String[] args) throws Exception {
		String req1str16="                ";//通用DTA的报文MAC值 16位(目前为空)
		String req2str20="0302025090167718054 ";//报文编号 19真值 + 1位预留空格
		String req3str8="lpppay01";//通用DTA的服务名 8位
		String req4str6="000060";//超时时间 6位
		String req5str12="            ";//终端号 12位(目前为空)
		String req6str3="030";//发送渠道编号 3位
		String req7str3="030";//渠道号 3位
		String req8str3="800";//申请渠道号 3位
		String req9str1=" ";//核对密码标志 1位(目前为空)
		String req10str44="                                            ";//保留键 44位
		String reqStrsvc=req1str16 + req2str20 + req3str8 + req4str6 + req5str12 + req6str3 + req7str3 + req8str3 + req9str1 + req10str44; 
		String reqStrXml="<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
				+ "<root>"
					+ "<object name=\"input\">"
						+ "<field name=\"mert_tp\" value=\"20\"/>"
						+ "<field name=\"mert_no\" value=\"12345678\"/>"
						+ "<field name=\"pay_no\" value=\"1111111\"/>"
						+ "<field name=\"month\" value=\"000000\"/>"
						+ "<field name=\"cust_no\" value=\"01000107805643\"/>"
						+ "<field name=\"chnl_no\" value=\"030\"/>"
						+ "<field name=\"tot_amt\" value=\"10\"/>"
						+ "<field name=\"prctl_amt\" value=\"10\"/>"
						+ "<field name=\"dct_amt\" value=\"\"/>"  //不为0时，list不能为空
						+ "<field name=\"late_fee_amt\" value=\"\"/>"
						+ "<field name=\"fee_amt\" value=\"0\"/>"
						+ "<field name=\"late_fee_amt\" value=\"\"/>"
						+ "<field name=\"mobile\" value=\"13800010001\"/>"
						+ "<field name=\"cust_name\" value=\"测试缴费\"/>"
						+ "<field name=\"cust_addr\" value=\"ADDR123456\"/>"
						+ "<field name=\"acct\" value=\"6230730032089121\"/>"
						+ "<field name=\"acct_name\" value=\"苏红\"/>"
						+ "<field name=\"cash_tf_flg\" value=\"1\"/>"
						+ "<field name=\"acct_tp\" value=\"0\"/>"
						+ "<field name=\"acct_ser\" value=\"0001\"/>"
						+ "<field name=\"wdr_meth\" value=\"0\"/>"
						+ "<field name=\"vch_tp\" value=\"\"/>"
						+ "<field name=\"cert_tp\" value=\"1\"/>"
						+ "<field name=\"cert_no\" value=\"111111111\"/>"
						+ "<field name=\"rmrk1\" value=\"\"/>"
						+ "<field name=\"rmrk2\" value=\"\"/>"
						+ "<field name=\"rmrk3\" value=\"0\"/>"
//						+ "<field name=\"msg_clob\" value=\"eyJTRVBBX0ZMRyI6IlkiLCJTVFVfQ0xBU1MiOiIzIiwiTElTVCI6W3siQlVTSV9OTyI6IjAxMDAwNTAwMDIiLCJQUk9KX05BTUUiOiLoh6rkuLvnvLTotLkxIiwiU1VCX1NFUiI6MCwiQlVTSV9OQU1FIjoi6Z2e6IGU572R57y06LS5IiwiRENUX0FNVCI6MC4wLCJPV0VfTU9OVEgiOiIyMTIzNDUiLCJUT1RfQU1UIjo4MC4wfSx7IkJVU0lfTk8iOiIwMTAwMDUwMDAyIiwiUFJPSl9OQU1FIjoi6Ieq5Li757y06LS5MiIsIlNVQl9TRVIiOjAsIkJVU0lfTkFNRSI6IumdnuiBlOe9kee8tOi0uSIsIkRDVF9BTVQiOjAuMCwiT1dFX01PTlRIIjoiMjEyMzQ1IiwiVE9UX0FNVCI6MjAuMH1dLCJOQU1FIjoi5byg5LiJIiwiU1RVX0lEIjoiMjAyNDA1MTAwMSIsIlBST0pfVFAiOiIwMSIsIlJFQ19OVU0iOjIsIk9XRV9NT05USCI6IiJ9\"/>"
//						+ "<array name=\"discountInfoList\" length=\"1\">"   //优惠信息列表
//							+ "<object name=\"\">"
//							+ "<field name=\"discounId\" value=\"202402261420000571372160\"/>"
//							+ "<field name=\"discountName\" value=\"廊坊银行商户支付随机减免1-99\"/>"
//							+ "<field name=\"discountType\" value=\"10\"/>"
//							+ "<field name=\"discountSubType\" value=\"91\"/>"
//							+ "<field name=\"discountQuota\" value=\"8.04\"/>"
//							+ "<field name=\"discountAmount\" value=\"0\"/>"
//							+ "</object>"
//						+ "</array>"
					+ "</object>"
					+ "<object name=\"sys\">"
						+ "<field name=\"prcscd\" value=\"lpppay01\"/>" //服务代码
						+ "<field name=\"debug\" value=\"0\"/>"  //调试标志
						+ "<field name=\"timeout\" value=\"60\"/>"  //timeout
					+ "</object>"
					+ "<object name=\"comm_req\">"
						+ "<field name=\"huihuaid\" value=\"\"/>"  //会话ID
						+ "<field name=\"qudaohao\" value=\"030\"/>"   //渠道号
						+ "<field name=\"farendma\" value=\"9999\"/>"  //法人代码
						+ "<field name=\"jiaoyirq\" value=\"20240701\"/>" //交易日期
						+ "<field name=\"jiaoyijg\" value=\"688002\"/>"  //交易机构
						+ "<field name=\"jiaoyigy\" value=\"QJ0024\"/>"  //柜员号
						+ "<field name=\"jiaoyima\" value=\"lpppay01\"/>"  //服务代码
						+ "<field name=\"waibclma\" value=\"\"/>"   //第三方交易码
						+ "<field name=\"waibjymc\" value=\"\"/>"  //第三方交易名称
						+ "<field name=\"waiblius\" value=\"" + TestPubUtil.getWaiblius(req7str3, "wych") + "\"/>"  //第三方流水
						+ "<field name=\"waibriqi\" value=\"20240701\"/>"  //第三方日期
						+ "<field name=\"jiaoyilx\" value=\"1\"/>"   //交易类型
						+ "<field name=\"ipdizhii\" value=\"\"/>"  //IP
						+ "<field name=\"zhongdhm\" value=\"\"/>"   //终端号
						+ "<field name=\"querenbz\" value=\"\"/>"   //确认标志
						+ "<field name=\"yanyinjg\" value=\"\"/>"   //验印结果
						+ "<field name=\"sfzhecjg\" value=\"\"/>"   //身份证核查结果
						+ "<field name=\"ercdxinx\" value=\"\"/>"   //二磁道信息
						+ "<field name=\"sacdxinx\" value=\"\"/>"   //三磁道信息
						+ "<field name=\"f55yxinx\" value=\"\"/>"   //IC卡数据
						+ "<field name=\"f55yzrxx\" value=\"\"/>"   //F55域(转入)信息
						+ "<field name=\"iccdsybs\" value=\"\"/>"   //IC卡使用标识
						+ "<field name=\"zhaiyodm\" value=\"\"/>"   //摘要代码
						+ "<field name=\"zhaiyoms\" value=\"\"/>"   //摘要描述
						+ "<field name=\"shoqlius\" value=\"\"/>"   //授权流水
						+ "<field name=\"shoqguiy\" value=\"\"/>"   //授权柜员
						+ "<field name=\"shoqjigo\" value=\"\"/>"   //授权密码
						+ "<field name=\"kaxulieh\" value=\"\"/>"   //卡序列编号
						+ "<field name=\"youwkabz\" value=\"\"/>"   //有无卡标志
						+ "<array name=\"jiamixxlst\" length=\"1\">"//加密信息列表
							+ "<object name=\"\">"
								+ "<field name=\"jiamizdm\" value=\"kehuzhao\"/>" //加密字段名
								+ "<field name=\"mimazidm\" value=\"王云成\"/>"  //密码字段名
							+ "</object>"
						+ "</array>"
					+ "</object>"
				+ "</root>";
//		System.out.println(reqStrXml.length());
		int reqStrLen = reqStrXml.length()+reqStrsvc.length() +TestPubUtil.matchesNum(reqStrXml)*2;
		String reqStrLenStr=new String().format("%08d", reqStrLen);
//		System.out.println("reqStrLenStr:" + reqStrLenStr);
//		String reqStr="00001673                0302023061367718054 lppqry0160                030030800                                             <?xml version=\"1.0\" encoding=\"UTF-8\"?><root><object name=\"input\"><field name=\"mert_tp\" value=\"1\"/><field name=\"mert_no\" value=\"0100040001\"/><field name=\"pay_no\" value=\"111111\"/><field name=\"month\" value=\"000000\"/></object><object name=\"sys\"><field name=\"prcscd\" value=\"1650\"/><field name=\"debug\" value=\"\"/><field name=\"timeout\" value=\"60\"/></object><object name=\"comm_req\"><field name=\"huihuaid\" value=\"\"/><field name=\"qudaohao\" value=\"030\"/><field name=\"farendma\" value=\"9999\"/><field name=\"jiaoyirq\" value=\"20230613\"/><field name=\"jiaoyijg\" value=\"688002\"/><field name=\"jiaoyigy\" value=\"QJ0024\"/><field name=\"jiaoyima\" value=\"1650\"/><field name=\"waibclma\" value=\"\"/><field name=\"waibjymc\" value=\"\"/><field name=\"waiblius\" value=\"02720230613067718055\"/><field name=\"waibriqi\" value=\"20230613\"/><field name=\"jiaoyilx\" value=\"1\"/><field name=\"ipdizhii\" value=\"\"/><field name=\"zhongdhm\" value=\"\"/><field name=\"querenbz\" value=\"\"/><field name=\"yanyinjg\" value=\"\"/><field name=\"sfzhecjg\" value=\"\"/><field name=\"ercdxinx\" value=\"\"/><field name=\"sacdxinx\" value=\"\"/><field name=\"f55yxinx\" value=\"\"/><field name=\"f55yzrxx\" value=\"\"/><field name=\"iccdsybs\" value=\"\"/><field name=\"zhaiyodm\" value=\"\"/><field name=\"zhaiyoms\" value=\"\"/><field name=\"shoqlius\" value=\"\"/><field name=\"shoqguiy\" value=\"\"/><field name=\"shoqjigo\" value=\"\"/><field name=\"kaxulieh\" value=\"\"/><field name=\"youwkabz\" value=\"\"/><array name=\"jiamixxlst\" length=\"1\"><object name=\"\"><field name=\"jiamizdm\" value=\"kehuzhao\"/><field name=\"mimazidm\" value=\"jiaoymma\"/></object></array></object></root>";
		String reqStr = reqStrLenStr + reqStrsvc + reqStrXml;
		TestPubUtil.SocketToMlppDev(reqStr,"DEV");
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public static void main1(String[] args) throws UnknownHostException, IOException {
		//1.创建socket对象
		Socket sc=new Socket("40.16.31.72",10001);

		//2从连接通道中获取输出流
		OutputStream os = sc.getOutputStream();
		
		//写入数据，并将字符串转为字节
		String reqStr="00001673                0302023061367718054 lppqry0160                030030800                                             <?xml version=\"1.0\" encoding=\"UTF-8\"?><root><object name=\"input\"><field name=\"mert_tp\" value=\"1\"/><field name=\"mert_no\" value=\"0100040001\"/><field name=\"pay_no\" value=\"111111\"/><field name=\"month\" value=\"000000\"/></object><object name=\"sys\"><field name=\"prcscd\" value=\"1650\"/><field name=\"debug\" value=\"\"/><field name=\"timeout\" value=\"60\"/></object><object name=\"comm_req\"><field name=\"huihuaid\" value=\"\"/><field name=\"qudaohao\" value=\"030\"/><field name=\"farendma\" value=\"9999\"/><field name=\"jiaoyirq\" value=\"20230613\"/><field name=\"jiaoyijg\" value=\"688002\"/><field name=\"jiaoyigy\" value=\"QJ0024\"/><field name=\"jiaoyima\" value=\"1650\"/><field name=\"waibclma\" value=\"\"/><field name=\"waibjymc\" value=\"\"/><field name=\"waiblius\" value=\"02720230613067718055\"/><field name=\"waibriqi\" value=\"20230613\"/><field name=\"jiaoyilx\" value=\"1\"/><field name=\"ipdizhii\" value=\"\"/><field name=\"zhongdhm\" value=\"\"/><field name=\"querenbz\" value=\"\"/><field name=\"yanyinjg\" value=\"\"/><field name=\"sfzhecjg\" value=\"\"/><field name=\"ercdxinx\" value=\"\"/><field name=\"sacdxinx\" value=\"\"/><field name=\"f55yxinx\" value=\"\"/><field name=\"f55yzrxx\" value=\"\"/><field name=\"iccdsybs\" value=\"\"/><field name=\"zhaiyodm\" value=\"\"/><field name=\"zhaiyoms\" value=\"\"/><field name=\"shoqlius\" value=\"\"/><field name=\"shoqguiy\" value=\"\"/><field name=\"shoqjigo\" value=\"\"/><field name=\"kaxulieh\" value=\"\"/><field name=\"youwkabz\" value=\"\"/><array name=\"jiamixxlst\" length=\"1\"><object name=\"\"><field name=\"jiamizdm\" value=\"kehuzhao\"/><field name=\"mimazidm\" value=\"jiaoymma\"/></object></array></object></root>";
		String reqStr1="你好 你好";
		os.write(reqStr.getBytes());
		//os.write(reqStr1.getBytes());
		
		//创建字节输出流
		InputStream is =sc.getInputStream();
		byte[] b = new byte[4096];
		int len =is.read(b);
		String bStr=new String(b,0,len);
		System.out.println("响应报文原字节转字符串后：" + bStr);
		String resbefor=bStr.substring(0,123);
		System.out.println("响应报文前部分：" + resbefor + "结束（结束两个字不算）");
		String resXmlStr=bStr.substring(124, bStr.length());
		System.out.println("响应报文XML：" + resXmlStr);

		String resXmlStrFmt=TestPubUtil.prettyfmt(resXmlStr,2,false);
		System.out.println("响应报文XML格式化后：\n" + resXmlStrFmt);
		
		//3.释放资源
		is.close();
		os.close();
		sc.close();
		
//		sc.shutdownOutput();
	}
	
}
