import com.adtec.starring.log.BaseLog;


import java.io.*;

public class Test1 {


    public static void main(String[] args) {
        String fileName = "C:\\Users\\lichao2243\\Desktop\\测试导出\\导入数据.txt";
        String fileName1 = "C:\\Users\\lichao2243\\Desktop\\测试导出\\商户配置生成.sql";
        String SPLIT_MARK = "\\|";
        String fileEncoding = "UTF-8";
        BufferedReader br = null;
        FileInputStream fin = null;
        BufferedWriter bw = null;
        FileOutputStream fos = null;
        long entrNo = 2403070008L;
        //系统参数
        long busiPara1 = 1010000000008L;
        long busiPara2 = 2010000000008L;
        long busiPara3 = 3010000000008L;
        long busiPara4 = 4010000000008L;

        System.out.println(entrNo);
        //机构号 | 商户号 | 商户名称 | 商户简称 | 商户联系电话 | 商户所属省市 | 商户号 | 清算方式 | 商户对公户账户 | 商户对公户账户名称
        //  0 | 1       |   2   |   3   |       4|          5|          6 |     7     |   8         |    9

        try {
            fin = new FileInputStream(fileName);
            fos = new FileOutputStream(fileName1);
            br = new BufferedReader(new InputStreamReader(fin, fileEncoding));
            bw = new BufferedWriter(new OutputStreamWriter(fos, fileEncoding));
            String line = null;

            while ((line = br.readLine()) != null) {

                if (line.trim().length() == 0) {
                    continue;
                }
                entrNo++;
                busiPara1++;
                busiPara2++;
                busiPara3++;
                busiPara4++;
                String[] col = line.split(SPLIT_MARK, -1);
                String brchId = col[0];
                String busiNo = col[1];
                String busiName = col[2];
                String phoneNo = col[4];
                String city = "";
                if (col[5].contains("省")) {
                    String[] split = col[5].split("省");
                    city = split[0] + "省-" + split[1];
                } else {
                    city = "-" + city;
                }
                // 第一位代表是否是T1清算    第二位代表是否支持拆分支付
                String clrFlg = col[7].equals("T1") ? "Y|N" : "N|N";
                String acct = col[8];
                String acctName = col[9];
                String sql = "";


//                System.out.println("============ 商户    " + busiNo  + "   " + busiName  + "开始导入" );
                sql = "-- 商户：" + busiNo + "-" + busiName + "开始";
                bw.write(sql + "\r\n");
                sql = "-- 新增商户";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_ENTR (ENTR_NO,OPEN_STAT,ENTR_NAME,ENTR_NATURE,ENTR_CERT_TP,ENTR_CERT_NO,LEGA_NAME,LEGA_CERT_TP,LEGA_CERT_NO,ENTR_ADDR,ENTR_TEL_NO,EMAIL,CTCT_PER_NAME,CTCT_PHONE_NO,SND_TRAN_DATE,SND_TRAN_CMPLE_TIME,REG_BRCH,REG_TLR_NO,MOD_DATE,MOD_TIME,MOD_BRCH,MOD_TLR_NO,URL,LAST_UPT_TIME,COMN_DESC,CRTR,CRT_TIME,UPTR,UPT_TIME,BELONG_LEGA_NO,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + entrNo + "','Y','" + busiName + "','1','C001','123456789','" + busiName + "校园缴费','P000','123456789123','" + city + "','" + phoneNo + "','123123','联系人','12312323','','','','','','','',NULL,'/smartweb/userfiles/images/prod/field/%E5%A4%B4%E5%83%8F.jpg',NULL,'" + busiName + "','1','2024-03-07 11:49:41','1','2024-05-17 16:52:17',NULL,'10','','" + clrFlg + "','');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_BUSI (BUSI_NO,ENTR_NO,BUSI_NAME,SALE_PROD_CODE,SALE_PROD_TP,BUSI_TMPL,OPEN_STAT,BUSI_DESC,OPEN_GRP_CHNL_NO,CLR_TP,SIGN_PAT,CHK_PAT,FEE_TP,BUSI_TP,RELAT_SYS,CLR_DATE,BRCH_TP,CRTR,BG_IMG,UPT_TIME,LAST_UPT_TIME,CRT_TIME,MOD_STAT,UPTR,BRCH_ID,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','" + entrNo + "','" + busiName + "','010008',NULL,NULL,'N','" + busiName + "',NULL,'00','01','01','00','01','OFFLINE',NULL,'1','1','/smartweb/userfiles/images/prod/field/%E5%A4%B4%E5%83%8F.jpg','2024-03-07 11:53:44',NULL,'2024-03-07 11:53:44',NULL,'1','1','','','','');";
                bw.write(sql + "\r\n");
//                System.out.println("-- 新增商户");
//                System.out.println("INSERT INTO T_PIP_ENTR (ENTR_NO,OPEN_STAT,ENTR_NAME,ENTR_NATURE,ENTR_CERT_TP,ENTR_CERT_NO,LEGA_NAME,LEGA_CERT_TP,LEGA_CERT_NO,ENTR_ADDR,ENTR_TEL_NO,EMAIL,CTCT_PER_NAME,CTCT_PHONE_NO,SND_TRAN_DATE,SND_TRAN_CMPLE_TIME,REG_BRCH,REG_TLR_NO,MOD_DATE,MOD_TIME,MOD_BRCH,MOD_TLR_NO,URL,LAST_UPT_TIME,COMN_DESC,CRTR,CRT_TIME,UPTR,UPT_TIME,BELONG_LEGA_NO,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + entrNo + "','Y','" + busiName + "','1','C001','123456789','" + busiName + "校园缴费','P000','123456789123','" + city + "','" + phoneNo + "','123123','联系人','12312323','','','','','','','',NULL,'/smartweb/userfiles/images/prod/field/%E5%A4%B4%E5%83%8F.jpg',NULL,'" + busiName + "','1','2024-03-07 11:49:41','1','2024-05-17 16:52:17',NULL,'10','','" + clrFlg + "','');");
//                System.out.println("INSERT INTO T_PIP_BUSI (BUSI_NO,ENTR_NO,BUSI_NAME,SALE_PROD_CODE,SALE_PROD_TP,BUSI_TMPL,OPEN_STAT,BUSI_DESC,OPEN_GRP_CHNL_NO,CLR_TP,SIGN_PAT,CHK_PAT,FEE_TP,BUSI_TP,RELAT_SYS,CLR_DATE,BRCH_TP,CRTR,BG_IMG,UPT_TIME,LAST_UPT_TIME,CRT_TIME,MOD_STAT,UPTR,BRCH_ID,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','" + entrNo + "','" + busiName + "','010008',NULL,NULL,'N','" + busiName + "',NULL,'00','01','01','00','01','OFFLINE',NULL,'1','1','/smartweb/userfiles/images/prod/field/%E5%A4%B4%E5%83%8F.jpg','2024-03-07 11:53:44',NULL,'2024-03-07 11:53:44',NULL,'1','1','','','','');");

                sql = "-- 配置业务参数";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_BUSI_PARA (BUSI_NO,BUSI_NAME,KEY_TP,KEY_NO,KEY_NAME,KV,LAST_UPT_TIME,MOD_STAT,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','" + busiName + "','','SumCode','记账摘要码','MB8078',NULL,NULL,'','','','');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_BUSI_PARA (BUSI_NO,BUSI_NAME,KEY_TP,KEY_NO,KEY_NAME,KV,LAST_UPT_TIME,MOD_STAT,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','" + busiName + "','','PayType','缴费业务支持缴费类型','01|02|03|04|06',NULL,NULL,'','','','');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_BUSI_PARA (BUSI_NO,BUSI_NAME,KEY_TP,KEY_NO,KEY_NAME,KV,LAST_UPT_TIME,MOD_STAT,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','" + busiName + "','','BusiKdNo','核心业务产品参数','0063',NULL,NULL,'','','','');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_BUSI_PARA (BUSI_NO,BUSI_NAME,KEY_TP,KEY_NO,KEY_NAME,KV,LAST_UPT_TIME,MOD_STAT,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','" + busiName + "','','SumDesc','记账摘要描述','教育缴费',NULL,NULL,'','','','');";
                bw.write(sql + "\r\n");
//               System.out.println("-- 配置业务参数");
//                System.out.println("INSERT INTO T_PIP_BUSI_PARA (BUSI_NO,BUSI_NAME,KEY_TP,KEY_NO,KEY_NAME,KV,LAST_UPT_TIME,MOD_STAT,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','" + busiName + "','','SumCode','记账摘要码','MB8039',NULL,NULL,'','','','');");
//                System.out.println("INSERT INTO T_PIP_BUSI_PARA (BUSI_NO,BUSI_NAME,KEY_TP,KEY_NO,KEY_NAME,KV,LAST_UPT_TIME,MOD_STAT,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','" + busiName + "','','PayType','缴费业务支持缴费类型','01|02|03|04|06',NULL,NULL,'','','','');");
//                System.out.println("INSERT INTO T_PIP_BUSI_PARA (BUSI_NO,BUSI_NAME,KEY_TP,KEY_NO,KEY_NAME,KV,LAST_UPT_TIME,MOD_STAT,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','" + busiName + "','','BusiKdNo','核心业务产品参数','0063',NULL,NULL,'','','','');");
//                System.out.println("INSERT INTO T_PIP_BUSI_PARA (BUSI_NO,BUSI_NAME,KEY_TP,KEY_NO,KEY_NAME,KV,LAST_UPT_TIME,MOD_STAT,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','" + busiName + "','','SumDesc','记账摘要描述','生活缴费',NULL,NULL,'','','','');");
                sql = "-- 业务机构开通";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_BUSI_BRCH_OPEN (BUSI_NO,BRCH,FLG,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','','Y','','','','');";
                bw.write(sql + "\r\n");
//                System.out.println("-- 业务机构开通");
//                System.out.println("INSERT INTO T_PIP_BUSI_BRCH_OPEN (BUSI_NO,BRCH,FLG,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','','Y','','','','');");

                sql = "-- 新增业务渠道开通";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_BUSI_CHNL_OPEN (BUSI_NO,CHNL_NO,FLG,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','030','Y',NULL,NULL,NULL,NULL);";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_BUSI_CHNL_OPEN (BUSI_NO,CHNL_NO,FLG,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','057','Y',NULL,NULL,NULL,NULL);";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_BUSI_CHNL_OPEN (BUSI_NO,CHNL_NO,FLG,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','160','Y',NULL,NULL,NULL,NULL);";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_BUSI_CHNL_OPEN (BUSI_NO,CHNL_NO,FLG,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','125','Y',NULL,NULL,NULL,NULL);";
                bw.write(sql + "\r\n");
//                System.out.println("-- 新增业务渠道开通");
//                System.out.println("INSERT INTO T_PIP_BUSI_CHNL_OPEN (BUSI_NO,CHNL_NO,FLG,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','030','Y',NULL,NULL,NULL,NULL);");
//                System.out.println("INSERT INTO T_PIP_BUSI_CHNL_OPEN (BUSI_NO,CHNL_NO,FLG,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','057','Y',NULL,NULL,NULL,NULL);");
//                System.out.println("INSERT INTO T_PIP_BUSI_CHNL_OPEN (BUSI_NO,CHNL_NO,FLG,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','160','Y',NULL,NULL,NULL,NULL);");
//                System.out.println("INSERT INTO T_PIP_BUSI_CHNL_OPEN (BUSI_NO,CHNL_NO,FLG,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','125','Y',NULL,NULL,NULL,NULL);");


                sql = "-- 新增非联网规则关系数据";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_RULE_RELAT (BUSI_NO,SVC_CODE,SCENE_NO,RULE_TP,RULE_ID,LAST_UPT_TIME,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','0','0','101','" + busiPara1 + "',NULL,'','','','');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_RULE_RELAT (BUSI_NO,SVC_CODE,SCENE_NO,RULE_TP,RULE_ID,LAST_UPT_TIME,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','0','0','201','" + busiPara2 + "',NULL,'','','','');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_RULE_RELAT (BUSI_NO,SVC_CODE,SCENE_NO,RULE_TP,RULE_ID,LAST_UPT_TIME,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','0','0','301','" + busiPara3 + "',NULL,'','','','');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_RULE_RELAT (BUSI_NO,SVC_CODE,SCENE_NO,RULE_TP,RULE_ID,LAST_UPT_TIME,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','0','0','401','" + busiPara4 + "',NULL,'','','','');";
                bw.write(sql + "\r\n");
//                System.out.println("-- 新增非联网规则关系数据");
//                System.out.println("INSERT INTO T_PIP_RULE_RELAT (BUSI_NO,SVC_CODE,SCENE_NO,RULE_TP,RULE_ID,LAST_UPT_TIME,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','0','0','101','" + busiPara1 + "',NULL,'','','','');");
//                System.out.println("INSERT INTO T_PIP_RULE_RELAT (BUSI_NO,SVC_CODE,SCENE_NO,RULE_TP,RULE_ID,LAST_UPT_TIME,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','0','0','201','" + busiPara2 + "',NULL,'','','','');");
//                System.out.println("INSERT INTO T_PIP_RULE_RELAT (BUSI_NO,SVC_CODE,SCENE_NO,RULE_TP,RULE_ID,LAST_UPT_TIME,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','0','0','301','" + busiPara3 + "',NULL,'','','','');");
//                System.out.println("INSERT INTO T_PIP_RULE_RELAT (BUSI_NO,SVC_CODE,SCENE_NO,RULE_TP,RULE_ID,LAST_UPT_TIME,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','0','0','401','" + busiPara4 + "',NULL,'','','','');");
                sql = "-- 新增商户清算账号";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_CLR_MERT_ACCT (RULE_ID,MERT_NO,MERT_NAME,UP_MERT_NO,INTRM_ACCT_FLG,INTRM_ACCT,INTRM_ACCT_NAME,ENTR_ACCT,ENTR_ACCT_NAME,ENTR_ACCT_BANK,ENTR_ACCT_BANK_NAME,ENTR_ACCT_BANK_FLG,SUM_CODE,SUM_DESC,POSTING_SUM_CODE,POSTING_SUM_DESC,FEE_TF_OUT_ACCT,FEE_TF_OUT_ACCT_NAME,FEE_TF_IN_ACCT,FEE_TF_IN_ACCT_NAME,FEE_SUM_CODE,FEE_SUM_DESC,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiPara2 + "','0','','','Y','600001012240100150069','生活缴费待划转款项','" + acct + "','" + acctName + "','" + brchId + "','','00','','','','','','','','','','','','','','');";
                bw.write(sql + "\r\n");
//                System.out.println("-- 新增商户清算账号");
//                System.out.println("INSERT INTO T_PIP_CLR_MERT_ACCT (RULE_ID,MERT_NO,MERT_NAME,UP_MERT_NO,INTRM_ACCT_FLG,INTRM_ACCT,INTRM_ACCT_NAME,ENTR_ACCT,ENTR_ACCT_NAME,ENTR_ACCT_BANK,ENTR_ACCT_BANK_NAME,ENTR_ACCT_BANK_FLG,SUM_CODE,SUM_DESC,POSTING_SUM_CODE,POSTING_SUM_DESC,FEE_TF_OUT_ACCT,FEE_TF_OUT_ACCT_NAME,FEE_TF_IN_ACCT,FEE_TF_IN_ACCT_NAME,FEE_SUM_CODE,FEE_SUM_DESC,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiPara2 + "','0','','','Y','600001012240100150069','生活缴费待划转款项','" + acct + "','" + acctName + "','" + brchId + "','','00','','','','','','','','','','','','','','');");
//
                sql = "-- 新增商户清算规则";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_CLR_MERT_RULE (RULE_ID,RULE_NAME,CLR_METH,CLR_DIM_TP,BAT_PROC_FLG,CLR_SND_GRP_FLG,CLR_CYC_TP,CLR_CYC,STR_TIME,END_TIME,BEAN,AUTO_CLR_CHNL_NO,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiPara2 + "','" + busiName + "业务本金清算规则','00','','','00000000000000000000','',0,'','','','','','','','');";
                bw.write(sql + "\r\n");
//                System.out.println("-- 新增商户清算规则");
//                System.out.println("INSERT INTO T_PIP_CLR_MERT_RULE (RULE_ID,RULE_NAME,CLR_METH,CLR_DIM_TP,BAT_PROC_FLG,CLR_SND_GRP_FLG,CLR_CYC_TP,CLR_CYC,STR_TIME,END_TIME,BEAN,AUTO_CLR_CHNL_NO,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiPara2 + "','" + busiName + "业务本金清算规则','00','','','00000000000000000000','',0,'','','','','','','','');");
//
                sql = "-- 对账规则";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_PIP_CHK_RULE (RULE_ID,RULE_NAME,CHK_TP,CHK_SND_GRP_FLG,CHK_CYC_TP,CHK_CYC,STR_TIME,END_TIME,CHK_RSLT_PUSH_FLG,CHK_RSLT_FILE_NAME,CHK_FILE_DOWNLOAD_FLG,OTH_CHK_FILE_NAME,CHK_SWITCH_FLG,ERR_SWITCH_FLG,BEAN,UP_RULE_ID,CHK_NO,CHK_RULE_ID,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiPara1 + "','" + busiName + "业务对账规则','1','11000000000000000000','T',1,'000000','235959','1','','','','0','0','ChkBeanComn','','" + busiNo + "-" + busiPara1 + "','1010000000000','','','','');";
                bw.write(sql + "\r\n");
//                System.out.println("-- 对账规则");
//                System.out.println("INSERT INTO T_PIP_CHK_RULE (RULE_ID,RULE_NAME,CHK_TP,CHK_SND_GRP_FLG,CHK_CYC_TP,CHK_CYC,STR_TIME,END_TIME,CHK_RSLT_PUSH_FLG,CHK_RSLT_FILE_NAME,CHK_FILE_DOWNLOAD_FLG,OTH_CHK_FILE_NAME,CHK_SWITCH_FLG,ERR_SWITCH_FLG,BEAN,UP_RULE_ID,CHK_NO,CHK_RULE_ID,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiPara1 + "','" + busiName + "业务对账规则','1','11000000000000000000','T',1,'000000','235959','1','','','','0','0','ChkBeanComn','','" + busiNo + "-" + busiPara1 + "','1010000000000','','','','');");
//
                sql = "-- 新增清算规则";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_CLR_RUL (BUSI_NO,BUSI_NAME,CHK_TP,CLR_TP,RFND_TP,NOTE_TP,ENTR_ACCT,ENTR_ACCT_NAME,INTRM_ACCT,INTRM_ACCT_NAME,TEMP_ACCT,TEMP_ACCT_NAME,BRCH,TLR_NO,DAY_NOTE_TP,REG_TIME,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','" + busiName + "','2','0','2','2','" + acct + "','" + acctName + "','600001012240100150069','生活缴费待划转款项',NULL,NULL,'600001','admin','2','20230923170251',NULL,NULL,NULL,NULL);";
                bw.write(sql + "\r\n");
//                System.out.println("-- 新增清算规则");
//                System.out.println("INSERT INTO T_MLPP_CLR_RUL (BUSI_NO,BUSI_NAME,CHK_TP,CLR_TP,RFND_TP,NOTE_TP,ENTR_ACCT,ENTR_ACCT_NAME,INTRM_ACCT,INTRM_ACCT_NAME,TEMP_ACCT,TEMP_ACCT_NAME,BRCH,TLR_NO,DAY_NOTE_TP,REG_TIME,SHORT_RMRK,MID_RMRK,LONG_RMRK,DAC) VALUES ('" + busiNo + "','" + busiName + "','1','0','2','1','" + acct + "','" + acctName + "','600001012240100150069','生活缴费待划转款项',NULL,NULL,'600001','admin','2','20230923170251',NULL,NULL,NULL,NULL);");
//
                sql = "-- 商户模板配置";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',1,'SUB_SER','序号','1',NULL,NULL,NULL,'Y','Y');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',2,'NAME','姓名','张三',NULL,NULL,NULL,'Y','Y');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',3,'PHONE_NO','手机号码','15906227740',NULL,NULL,NULL,'Y','Y');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',4,'TOT_AMT','缴费金额','17.38',NULL,NULL,NULL,'Y','Y');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',5,'ADDR','地址','河北省廊坊市xxxx',NULL,NULL,NULL,'N','N');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',6,'CERT_NO','证件号码','4102198907124430',NULL,NULL,NULL,'Y','Y');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',7,'STU_ID','学号','1002',NULL,NULL,NULL,'Y','Y');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',8,'STU_CLASS','班级','1',NULL,NULL,NULL,'Y','Y');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',9,'COLLEGE','学院','经济学院',NULL,NULL,NULL,'N','N');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',10,'SCHOOL','学校','河北xxx大学',NULL,NULL,NULL,'N','N');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',11,'MAJOR','专业','数学',NULL,NULL,NULL,'N','N');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',12,'GRADE','年级','大一',NULL,NULL,NULL,'N','N');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',13,'ENROLL_YEAR','入学年度','河北xxx大学',NULL,NULL,NULL,'N','N');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',14,'CAR_NO','车牌号','河北省廊坊市xxxx',NULL,NULL,NULL,'N','N');";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',15,'DCT_AMT','优惠金额',NULL,NULL,NULL,NULL,'Y','Y');";
                bw.write(sql + "\r\n");


//                System.out.println("-- 商户模板配置");
//                System.out.println("INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',1,'SUB_SER','序号','1',NULL,NULL,NULL,'Y','Y');");
//                System.out.println("INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',2,'NAME','姓名','张三',NULL,NULL,NULL,'Y','Y');");
//                System.out.println("INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',3,'PHONE_NO','手机号码','15906227740',NULL,NULL,NULL,'Y','Y');");
//                System.out.println("INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',4,'TOT_AMT','缴费金额','17.38',NULL,NULL,NULL,'Y','Y');");
//                System.out.println("INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',5,'ADDR','地址','河北省廊坊市xxxx',NULL,NULL,NULL,'N','N');");
//                System.out.println("INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',6,'CERT_NO','证件号码','4102198907124430',NULL,NULL,NULL,'Y','Y');");
//                System.out.println("INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',7,'STU_ID','学号','1002',NULL,NULL,NULL,'Y','Y');");
//                System.out.println("INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',8,'STU_CLASS','班级','1',NULL,NULL,NULL,'Y','Y');");
//                System.out.println("INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',9,'COLLEGE','学院','经济学院',NULL,NULL,NULL,'N','N');");
//                System.out.println("INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',10,'SCHOOL','学校','河北xxx大学',NULL,NULL,NULL,'N','N');");
//                System.out.println("INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',11,'MAJOR','专业','数学',NULL,NULL,NULL,'N','N');");
//                System.out.println("INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',12,'GRADE','年级','大一',NULL,NULL,NULL,'N','N');");
//                System.out.println("INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',13,'ENROLL_YEAR','入学年度','河北xxx大学',NULL,NULL,NULL,'N','N');");
//                System.out.println("INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',14,'CAR_NO','车牌号','河北省廊坊市xxxx',NULL,NULL,NULL,'N','N');");
//                System.out.println("INSERT INTO T_MLPP_OFFLINE_TMPL_DTL (BUSI_NO,BUSI_NAME,SER,KEY_NO,KEY_DESC,DEFA_VAL,SHORT_RMRK,MID_RMRK,LONG_RMRK,EXCEL_STAT,QUERY_STAT) VALUES ('" + busiNo + "','" + busiName + "',15,'DCT_AMT','优惠金额',NULL,NULL,NULL,NULL,'Y','Y');");
//
//
                sql = "-- 新增pdf模板与业务映射";
                bw.write(sql + "\r\n");
                sql = "INSERT INTO T_MLPP_OFFLINE_BUSI_TMPL (BUSI_NO,BUSI_NAME,BUSI_TP,TMPL_ID,TMPL_DESC,STAT,RMRK) VALUES ('" + busiNo + "','" + busiName + "',NULL,'schoolTemplate.pdf',NULL,NULL,NULL);";
                bw.write(sql + "\r\n");
//                System.out.println("-- 新增pdf模板与业务映射");
//                System.out.println("INSERT INTO T_MLPP_OFFLINE_BUSI_TMPL (BUSI_NO,BUSI_NAME,BUSI_TP,TMPL_ID,TMPL_DESC,STAT,RMRK) VALUES ('" + busiNo + "','" + busiName + "',NULL,'schoolTemplate.pdf',NULL,NULL,NULL);");
//
                sql = "-- 商户：" + busiNo + "-" + busiName + "结束";
                bw.write(sql + "\r\n");
//                System.out.println("商户    "  +  busiNo  + "     "  + busiName);


            }


        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());

        } finally {
            try {
                if (bw != null) {
                    bw.close();
                }
            } catch (Exception e) {
            }
            try {
                if (fos != null) {
                    fos.close();
                }
            } catch (Exception e) {
            }
            try {
                if (br != null) {
                    br.close();
                }
            } catch (Exception e) {
            }
            try {
                if (fin != null) {
                    fin.close();
                }
            } catch (Exception e) {
            }

        }
    }
}
