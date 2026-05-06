import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class test {
    public static void main(String[] args) {

        //解析账单明细
//        String bill = "eyJsaXN0IjpbeyJvd2VfbW9udGgiOiIyMDI55bm06auY5Lit6YOo56ys5LiA5a2m5pyf5pS26LS5IiwicHJval9uYW1lIjoi5a2m6LS5Iiwic3ViX3NlciI6MTAsInBheV9iaWxsX3NlciI6MSwiYnVzaV9ubyI6IjQ3MjI0MDU1MzExMTkwMyIsInRvdF9hbXQiOjUwNy41NSwiZGN0X2FtdCI6MTA3LjB9LHsib3dlX21vbnRoIjoiMjAyOeW5tOmrmOS4remDqOesrOS4gOWtpuacn+aUtui0uSIsInByb2pfbmFtZSI6IuS9j+Wuv+i0uSIsInN1Yl9zZXIiOjEwLCJwYXlfYmlsbF9zZXIiOjIsImJ1c2lfbm8iOiI0NzIyNDA1NTMxMTE5MDMiLCJ0b3RfYW10Ijo1MDcuNTUsImRjdF9hbXQiOjEwNy4wfSx7Im93ZV9tb250aCI6IjIwMjnlubTpq5jkuK3pg6jnrKzkuIDlrabmnJ/mlLbotLkiLCJwcm9qX25hbWUiOiLppJDotLkiLCJzdWJfc2VyIjoxMCwicGF5X2JpbGxfc2VyIjozLCJidXNpX25vIjoiNDcyMjQwNTUzMTExOTAzIiwidG90X2FtdCI6NTA3LjU1LCJkY3RfYW10IjoxMDcuMH1dLCJwYXlfYmlsbF9ubyI6ImJpbGwyMDI0MDgwMTAxMTcxMTM1MjMwMDAwMzU3ODE4Iiwib3dlX21vbnRoIjoiMjAyOeW5tOmrmOS4remDqOesrOS4gOWtpuacn+aUtui0uSIsInByb2pfdHAiOiIwMCIsInN0dV9jbGFzcyI6IuS6jOW5tOe6p++8iOS4gOePre+8iSIsInNlcGFfZmxnIjoiTiIsIm5hbWUiOiLojIM4IiwicmVjX251bSI6Mywic3R1X2lkIjoiNDEwMjE5ODkwNzEyNDQ0MCJ9";
//        byte[] decode = Base64.getDecoder().decode(LppsUtils.gzipUncompress(bill));
//        String data = new String(decode, "UTF-8");
//        JSONObject jsonObject = JSON.parseObject(data);
//        System.out.println(jsonObject);
//        String nowTime = CommUtil.getCurTime();
//        System.out.println(nowTime);
//        if(nowTime.compareTo("190000")>=0){
//            System.out.println("行行行");
//        }

//        double money = 0.00;
//        if(LppsUtils.compareZeroAmt(money) > 0){
//            System.out.println("可以登记");
//        }
//        String nowTime = DateTool.getNowDateByFmt("yyyyMMddHHmmss");
//        System.out.println(
//                nowTime
//        );
//        System.out.println(LppsUtils.getNextDate(nowTime, "yyyyMMddHHmmss", Calendar.MINUTE, 5));
//        if("20240822162413".compareTo(LppsUtils.getNextDate(nowTime, "yyyyMMddHHmmss", Calendar.MINUTE, 5)) > 0){
//            System.out.println("butaixing");
//        }
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet();
        Row row = sheet.createRow(0);
        Cell cell = row.createCell(0);
        cell.setCellValue("手机号");
        cell = row.createCell(1);
        cell.setCellValue("内容");
        cell = row.createCell(2);
        cell.setCellValue("定时时间");

        for (int i = 1; i < 3; i++) {
            row = sheet.createRow(i);
            cell = row.createCell(0);
            cell.setCellValue("151xxxxx");
            cell = row.createCell(1);
            cell.setCellValue("【廊坊银行】尊敬的家长您好：($学校名称，姓名:$学生姓名）本期需缴纳费用（$缴费金额）元，请登陆廊银小惠微信小程序或廊坊银行手机银行进行缴费，如有问题请您致电：$咨询电话。");

        }

        String fileName = "admin_文件名称.xls";
        String path = "C:\\Users\\lichao2243\\Desktop" + File.separator + fileName;
        try (FileOutputStream outputStream = new FileOutputStream(path)) {
            workbook.write(outputStream);
        } catch (IOException e1) {
            System.out.println("导出文件失败");
        } finally {
            try {
                workbook.close();
            } catch (IOException e) {
                System.out.println("关闭失败");
            }
        }
    }
}
