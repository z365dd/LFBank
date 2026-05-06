package sit_test;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * 生成批扣文件测试
 * 
 * @author sunlu8719
 *
 */
public class CreateBatFile {
	public static void main(String[] args) throws Exception {
		List<Map<String, String>> list = new ArrayList<Map<String, String>>();
		Map<String, String> map1 = new HashMap<String, String>();
		map1.put("acct", "6230730030284971");
		map1.put("acctName", "韩憘罪");
		map1.put("payNo", "14526325");
		list.add(map1);
		Map<String, String> map2 =  new HashMap<String, String>();
		map2.put("acct", "6230730001946863");
		map2.put("acctName", "钟岳湾");
		map2.put("payNo", "1526325");
		list.add(map2);
//		Map<String, String> map3 =  new HashMap<String, String>();
//		map3.put("acct", "6230730031926869");
//		map3.put("acctName", "许泽忠");
//		map3.put("payNo", "0013560");
//		list.add(map3);
		Map<String, String> map4 =  new HashMap<String, String>();
		map4.put("acct", "6230730031476717");
		map4.put("acctName", "葛卜少");
		map4.put("payNo", "589653");
		list.add(map4);

		int totnum = 12000;
		String fileName = "d:\\tmp\\DK001020241123.TXT";
		File f = new File(fileName);
//		BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f)));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f), "gb18030"));
		Random random = new Random();
		int max = list.size();
		for (int i = 0; i < totnum; i++) {
			bw.write(String.valueOf(i+1));
			bw.write("|");
			int rand = random.nextInt(max);
			Map<String, String> map = list.get(rand);
			bw.write(map.get("acctName"));
			bw.write("|");
			bw.write(map.get("acct"));
			bw.write("|");
			bw.write(map.get("payNo"));
			bw.write("|");
			bw.write(new BigDecimal(random.nextDouble()+0.005).setScale(2,BigDecimal.ROUND_HALF_UP).toString());
			bw.write("|");
			bw.write("\n");
		}
		bw.close();

	}

}
