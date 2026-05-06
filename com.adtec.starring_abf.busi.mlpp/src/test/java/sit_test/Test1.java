package sit_test;

import com.adtec.cache.cacheagent.exception.BaseException;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.HolidaysDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.HolidaysDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.io.*;

public class Test1 {
	public static void main(String[] args) throws IOException {
		readDatFile();
	}

	private static void readDatFile() throws IOException {
//		String logFile = PubUtil.getLogFile();
		//1.获取ods推送文件
		// 节假日文件路径 /home/fex/FEX/GDM/yyyyMMdd/a_core_kapp_jiejrb_yyyyMMdd.dat
//		String fileName = File.separator + "home" + File.separator + "fex" + File.separator + "FEX"
//				+ File.separator + "GDM" + File.separator + DateTool.getNowDate()
//				+ "a_core_kapp_jiejrb_" + DateTool.getNowDate() + ".dat";
		String fileName = "C:\\Users\\lichao2243\\Desktop\\a_core_kapp_jiejrb_20240605.dat";
		File file = new File(fileName);
		if (!file.exists()) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "节假日数据文件不存在");
		}

		String errMsg = "";
		//2.假节日文件解析入库
		HolidaysDao instance = new HolidaysDao();
		FileInputStream fin = null;
		BufferedReader br = null;
		// 文件编码
		String fileEncoding = "GBK";
		String splitMark = "\u0003";
		try {
			fin = new FileInputStream(fileName);
			br = new BufferedReader(new InputStreamReader(fin, fileEncoding));

			String line = null;
			int num = 0;
			while((line = br.readLine())!= null) {
				if(line.trim().length() == 0) {
					continue;
				}
				num++;
				String[] col = line.split(splitMark, -1);
				//法人号 国家代码 机构 币种 对公对私标志 日期 生效日期 备注 修改柜员号 修改机构 修改日期 时间戳 状态
				HolidaysDO holidaysDO = new HolidaysDO();
				holidaysDO.setLegaNo(col[0]);//法人号
				holidaysDO.setNationCode(col[1]);//国家代码
				holidaysDO.setBrch(col[2]);//机构
				holidaysDO.setCurr(col[3]);//币种
				holidaysDO.setFlg(col[4]);//对公对私标志
				holidaysDO.setDate(col[5]);//日期
				holidaysDO.setEfftDate(col[6]);//生效日期
				holidaysDO.setRmrk(col[7]);//备注
				holidaysDO.setModTlrNo(col[8]);//修改柜员号
				holidaysDO.setModBrch(col[9]);//修改机构
				holidaysDO.setModDate(col[10]);//修改日期
				holidaysDO.setTimestamp(col[11]);//时间戳
				holidaysDO.setStat(col[12]);//状态
				try{
					instance.insertHolidays(holidaysDO);
				}catch (Exception e){
					//对重复插入的报错特殊处理 不抛出异常

				}

				System.out.println(holidaysDO.getDate());
				System.out.println(holidaysDO.getStat());
			}

			System.out.println("一共有" + num + "行");


		}catch (Exception e){
			e.printStackTrace();
			if (e instanceof BaseException) {
				errMsg = ((BaseException) e).getErrorDesc();
			} else {
				errMsg = e.getMessage();
			}
			throw e;
		}finally {
			try {
				if (br != null) {
					br.close();
				}
			} catch (Exception e) {
//				TrcLog.error(logFile, "关闭文件流异常");
			}
			try {
				if (fin != null) {
					fin.close();
				}
			} catch (Exception e) {
//				TrcLog.error(logFile, "关闭文件流异常");
			}
		}
	}
}
