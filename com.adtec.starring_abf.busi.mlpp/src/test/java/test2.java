import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import org.apache.commons.collections.CollectionUtils;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class test2 {
    public static void main(String[] args) {


//        String time = "111 \t李朝\t15911335962  \t17.38\t4102198907124430\t111\t1";
//        String[] split = time.split("\t");
//        for (String s : split) {
//            System.out.println(s);
//        }
//        time = time.replaceAll("\n", "").replaceAll("\t", "").replaceAll("\r", "").replaceAll(" ","");
//        System.out.println(time);
//        StringBuilder sb = new StringBuilder();
//        sb.append("123456789");
//        sb.deleteCharAt(sb.length() - 1);
//        System.out.println(sb);
//        List<String> list = new ArrayList<>();
//        List<String> list1 = null;
//
//        if(CollectionUtils.isEmpty(list)){
//            System.out.println("1判断为null");
//        }
//
//        if(CollectionUtils.isEmpty(list)){
//            System.out.println("2判断为空");
//        }
//        int j = 0;
//        for (int i = 2; i > -3; i--) {
//           try{
//               System.out.println("输出循环" + j);
//               int c = 10 / i;
//           }catch(Exception e){
//               System.out.println(e.getMessage());
//               continue;
//           }
//            System.out.println("循环后处理 j");
//            j++;
//
//        }
//        double a = 100000000000.22;
//        double b = 22658.23;
//        double add = LppsUtils.add(a, b);
//        System.out.println(new BigDecimal(add).setScale(2,BigDecimal.ROUND_HALF_UP).toPlainString());
//        System.out.println(add);
//        System.out.println(new BigDecimal(add).setScale(2,BigDecimal.ROUND_HALF_UP));
//        System.out.println(new BigDecimal(add).setScale(2,BigDecimal.ROUND_HALF_UP).toString());
//        System.out.println(LppsUtils.getPlatSeq());
        String name = "苏红";
        name = "*" + name.charAt(name.length() - 1);
        System.out.println(name);


    }
}
