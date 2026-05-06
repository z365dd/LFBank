package com.adtec.starring_abf.busi.gpm.pub.outsvc.tfmng.service;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : FileService_1_00_001<br>
 * 功能说明: 文件操作类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: wenchm@adtec.com.cn <br>
 * 开发时间:  2017年7月5日 上午9:42:04<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 
 */

import java.io.File;
import java.util.List;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.tfmng.dto.FileDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.tfmng.entity.FileDO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiTechDO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;

public class FileService {

	// 单例模式
	private static FileService inst = null;

	// 构造方法访问权限为protected，允许从这个类继承
	protected FileService() {
	}

	public static synchronized FileService getInstance() {
		if (inst == null) {
			inst = new FileService();
		}
		return inst;
	}

	/**
	 * 创建默认的目录及文件名
	 * 
	 * @return file
	 */
	public File getFile() {
		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "创建文件开始");

		String FILE_PATH = CommUtil.getFserverSndFilePath();// 发送文件存放根目录

		// 取通用缴费模型公共域
		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");
		String nodeName = PubUtil.getNodeNo();// 节点号 从公函中取
		String platDate = (String) gpmPub.getValue("PLAT_DATE");// 平台日期 从公函中取
		String seq = (String) gpmPub.getValue("PLAT_SEQ");// 平台流水号 从公函中取
		String fileName = platDate + seq + nodeName + ".txt";// 文件名称
																// platDate+seq+nodeName

		FILE_PATH = FILE_PATH + DateTool.getNowDate()+File.separator;
		File fos = null;
		try {
			File path = new File(FILE_PATH);
			if (!path.exists()) {
				path.mkdirs();
			}
			fos = new File(FILE_PATH + fileName);
			if (!fos.exists()) {
				fos.createNewFile();
			}
		} catch (Exception e) {
			TrcLog.error(logFile, "创建文件失败");
			throw PubUtil.getBaseException("80001061");
		}

		TrcLog.info(logFile, "创建文件结束");

		return fos;
	}

	/**
	 * 创建目录及文件名
	 * 
	 * @param catalog
	 *            目录
	 * @param fileName
	 *            文件名
	 * @return file
	 */
	public File getFile(String catalog, String fileName) {
		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "创建文件开始");

		if (StringTool.isNullOrEmpty(fileName)) {
			TrcLog.error(logFile, "创建文件的文件名为空");
			throw PubUtil.getBaseException("80001034", "创建文件的文件名为空");
		}

		String FILE_PATH = CommUtil.getFserverSndFilePath() + catalog;// 发送文件存放根目录

		File fos = null;
		try {
			File path = new File(FILE_PATH);
			if (!path.exists()) {
				path.mkdirs();
			}
			fos = new File(FILE_PATH + fileName);
			if (!fos.exists()) {
				fos.createNewFile();
			}
		} catch (Exception e) {
			TrcLog.error(logFile, "创建文件失败");
			throw PubUtil.getBaseException("80001061");
		}

		TrcLog.info(logFile, "创建文件结束");

		return fos;
	}

	/**
	 * 文件格式转换
	 */
	public FileDTO fileConver(FileDTO fileDTO) {
		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "文件格式转换处理开始...");

		if (StringTool.isNullOrEmpty(fileDTO.getFileSetId())) {
			throw PubUtil.getBaseException("80004016");
		}
		
//		if ( fileDTO.getTotNum() == 0 ) {//文件笔数为0，不需要转换
//			return fileDTO;
////			throw PubUtil.getBaseException("80001037");
//		}

		// 调用文件格式转换服务
		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO bodySdoReq = ElemUtil.getRootSDO(inElemName);
		TrcLog.info(logFile, "交易名称[" + svcLogic.getName() + "]，输入数据对象[" + inElemName + "]");
		//获取文件格式输入对象
		CompSDO fileConvSynReqReq = (CompSDO) bodySdoReq.getValue("FSVRCONVSYNREQ_REQ");
		
		
		//文件集ID赋值
		fileConvSynReqReq.setValue("FILE_SET_ID", fileDTO.getFileSetId(), 0 );
		//文件明细总笔数赋值
		fileConvSynReqReq.setValue("TOT_NUM", fileDTO.getTotNum(), 0 );
		
		PubUtil.dtaCall("GPM_OUTPUT", "FileConvSynReq");
		//获取输出数据对象
		CompSDO bodySdo = ElemUtil.getRootSDO(svcLogic.getOutElemName());
        //获取文件格式转换输出对象
		CompSDO fileConvSynReqRes = (CompSDO) bodySdo.getValue("FSVRCONVSYNREQ_RES");
		
		FileDTO fileDao = new FileDTO();
		//文件集ID
		fileDao.setFileSetId(CommUtil.trim((String)fileConvSynReqRes.getValue("FILE_SET_ID")));
		//文件md5值
		fileDao.setFileMd5(CommUtil.trim((String)fileConvSynReqRes.getValue("MD5")));
		
		TrcLog.log(logFile, "文件格式转换结束");

		return fileDao;
	}
	
	/**
	 * 文件上传
	 * @List<FileDao_1_00_001>
	 */
	public String fileUpload(List<FileDTO> fileDaoList) {

		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "文件上传处理开始");

		if (fileDaoList == null || fileDaoList.size() == 0) {
			throw PubUtil.getBaseException("20000000", "上传文件为空"); // 20000000通用系统错误
		}

		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		TrcLog.info(logFile, "交易名称[" + svcLogic.getName() + "]，输入数据对象[" + inElemName + "]");
		
		CompSDO uploadReq = (CompSDO) req.getValue("TFMNGTRANUPLOAD_REQ");
		
		uploadReq.setValue("FILE_TRANS_TP", "01");//设置传输方式，默认-01 实时
		uploadReq.setValue("FILE_NUM", fileDaoList.size());//设置文件个数
		
		for (int i=0; i<fileDaoList.size(); i++) {
			FileDTO fileDo = fileDaoList.get(i);
			CompSDO fileList = new CompSDO("GPM_OUTPUT_TFMNGTRANUPLOAD_REQ_LIST");
			if ( String.valueOf(fileDo.getFileName().indexOf("/")) != null ) {
				fileDo.setFileName(fileDo.getFileName().substring(fileDo.getFileName().lastIndexOf("/")+1, fileDo.getFileName().length()));
			}
			fileList.setValue("FILE_NAME", fileDo.getFileName());
			TrcLog.info(logFile, "上传第[" + i  + "]文件：" + fileDo);
			uploadReq.setValue("LIST", fileList, i);
		}
		
		boolean bRet = PubUtil.dtaCall("GPM_OUTPUT", "TFmngTranUpload");
		if ( !bRet ) {
			TrcLog.error(logFile, "调用TFmngTranUpload服务失败");
			throw new BaseException("80001011","TFmngTranUpload");
		}
		
		
		CompSDO bodySdo = ElemUtil.getRootSDO(svcLogic.getOutElemName());
		CompSDO subRes = (CompSDO) bodySdo.getValue("TFMNGTRANUPLOAD_RES");
		
		String fileSetSeq = (String) subRes.getValue("FILE_SET_SEQ");

		TrcLog.info(logFile, "文件上传处理结束,返回的文件集id为:" + fileSetSeq);

		return fileSetSeq;
	}

	/**
	 * 文件下载
	 * @return 文件全路径
	 */
	public String fileDownload(String fileSetSeq) {
		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "文件下载处理开始["+fileSetSeq+"]...");

		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO bodySdoReq = ElemUtil.getRootSDO(inElemName);
		TrcLog.info(logFile, "交易名称[" + svcLogic.getName() + "]，输入数据对象[" + inElemName + "]");
		
		CompSDO downloadFileReq = (CompSDO) bodySdoReq.getValue("TFMNGTRANDOWNLOAD_REQ");
		
		downloadFileReq.setValue("FILE_SET_SEQ", fileSetSeq);
		downloadFileReq.setValue("FILE_TRANS_TP", "01");
		
		boolean retCode = PubUtil.dtaCall("GPM_OUTPUT", "TFmngTranDownload");
		if ( !retCode ) {
			TrcLog.error(logFile, "调用TFmngTranDownload服务失败");
			throw new BaseException("80001011","TFmngTranDownload");
		}
		
		String outElemName = svcLogic.getOutElemName();
		CompSDO bodySdoRes = ElemUtil.getRootSDO(outElemName);
		CompSDO	fsvrDowbLoadRes = (CompSDO)bodySdoRes.getValue("TFMNGTRANDOWNLOAD_RES");
		CompSDO fsvrDownloadResList = (CompSDO)fsvrDowbLoadRes.getValue("LIST");
		
		String srcFileName = (String) fsvrDownloadResList.getValue("SRC_FILE_NAME", 0);
		String srcPubFilePath = (String) fsvrDowbLoadRes.getValue("SRC_PUB_FILE_PATH");
		String recvFilePath = CommUtil.getFserverRcvFilePath();

		TrcLog.info(logFile, "文件下载处理结束["+recvFilePath + srcPubFilePath + srcFileName+"]...");
		
		return recvFilePath + srcPubFilePath + srcFileName;

		
	}


	/**
	 * 文件获取。说明：交易发起从服务器上获取一批文件并返回文件集ID
	 * 
	 * @param fileSvrNo  文件推送服务器标志
	 * @param fileDaoList  文件传输DTO对象列表
	 * @return String 文件集ID
	 */
	public String fileGet(String fileSvrNo,List<FileDTO> fileDaoList) {
		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "文件获取处理开始...");

		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC, dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO reqBody = ElemUtil.getRootSDO(inElemName);
		TrcLog.info(logFile, "交易名称[" + svcLogic.getName() + "]，输入数据对象[" + inElemName + "]");

		CompSDO fsvrReq = (CompSDO) reqBody.getValue("TFMNGTRANGET_REQ");

		fsvrReq.setValue("FILE_TRANS_TP", "01");// 文件传输方式
		fsvrReq.setValue("DIM_FLG", "000001");  // 维度标志：5位维度标识符（0否 1是），前5位值从报文头中获取，第6位根据下面报文体DEF_VAL字段中获取
		fsvrReq.setValue("DEF_VAL", fileSvrNo); // 自定义维度：文件服务器标识号
		fsvrReq.setValue("FILE_NUM", fileDaoList.size());// 文件数量
		// 设置文件列表
		for (int i = 0; i < fileDaoList.size(); i++) {
			FileDTO dto = fileDaoList.get(i);
			CompSDO fileCompSDO = new CompSDO("GPM_OUTPUT_TFMNGTRANGET_REQ_LIST");
			fileCompSDO.setValue("FILE_NAME", dto.getFileName());
			// 不需要送子目录名，送了反而有问题
			TrcLog.info(logFile, "获取第[" + i + "]文件：" + dto.toString());
			fsvrReq.setValue("LIST", fileCompSDO, i);
		}

		// 调用推送文件服务
		boolean bRet = PubUtil.dtaCall("GPM_OUTPUT", "TFmngTranGet");
		if ( !bRet ) {
			TrcLog.error(logFile, "调用TFmngTranGet服务失败");
			throw new BaseException("80001011","TFmngTranGet");
		}
		
		CompSDO resBody = ElemUtil.getRootSDO(svcLogic.getOutElemName());
		CompSDO fsvrRes = (CompSDO) resBody.getValue("TFMNGTRANGET_RES");

		String fileSetSeq = (String) fsvrRes.getValue("FILE_SET_SEQ");
		TrcLog.info(logFile, "文件获取处理结束,返回的文件集id为:" + fileSetSeq);

		return fileSetSeq;
	}
	/**
	 * 文件推送
	 * 
	 * @param fileSvrNo
	 *            文件推送服务器标志
	 */
	public void filePut(String fileSvrNo, String fileSetSeq) {
		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "文件推送处理开始...");
		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC, dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO reqBody = ElemUtil.getRootSDO(inElemName);
		TrcLog.info(logFile, "交易名称[" + svcLogic.getName() + "]，输入数据对象[" + inElemName + "]");

		CompSDO fsvrReq = (CompSDO) reqBody.getValue("TFMNGTRANGET_REQ");

		fsvrReq.setValue("FILE_TRANS_TP", "01");// 文件传输方式
		fsvrReq.setValue("DIM_FLG", "000001");  // 维度标志：5位维度标识符（0否 1是），前5位值从报文头中获取，第6位根据下面报文体DEF_VAL字段中获取
		fsvrReq.setValue("DEF_VAL", fileSvrNo); // 自定义维度：文件服务器标识号
		fsvrReq.setValue("FILE_SET_SEQ", fileSetSeq);// 文件数量

		// 调用推送文件服务
		boolean bRet = PubUtil.dtaCall("GPM_OUTPUT", "TFmngTranGet");
		if ( !bRet ) {
			TrcLog.error(logFile, "调用TFmngTranGet服务失败");
			throw new BaseException("80001011","TFmngTranGet");
		}

		TrcLog.info(logFile, "文件推送处理结束...");
	}

	/**
	 * 上传文件 至文件服务器(并进行文件格式转换)
	 * 
	 * @param List<FileDao_1_00_001>
	 */
	public String fileUploadAndPutConv(List<FileDTO> fileDaoList) {
		//上传
		String fileId = this.fileUpload(fileDaoList);
		
		//格式转换
		fileDaoList.get(0).setFileSetId(fileId);		
		FileDTO fileDTO = this.fileConver(fileDaoList.get(0));
		fileId = fileDTO.getFileSetId();//文件格式转换返回文件集ID

		//文件推送
		CompSDO gpmPub = ElemUtil.getRootSDO("GPM_PUB");
		String chnlNo = (String) gpmPub.getValue("CHNL_NO");
		String FileServ = ParaBusiTechDO.getFileServ(chnlNo);// 根据技术参数获取第三方文件服务器标志
		if (StringTool.isNullOrEmpty(FileServ)) {
			throw PubUtil.getBaseException("20000000", "文件服务器标志[" + FileServ + "]未知，文件推送失败失败。"); // 20000000通用系统错误
		}

		this.filePut(FileServ, fileId);

		return fileId;
	}
	
	/**
	 * 上传文件 至文件服务器
	 * 
	 * @param List<FileDao_1_00_001>
	 */
	public String fileUploadAndPutNoconv(List<FileDTO> fileDaoList) {
		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "文件上传并推送文件服务器处理开始...");

		CompSDO gpmPub = ElemUtil.getRootSDO("GPM_PUB");
		String chnlNo = (String) gpmPub.getValue("CHNL_NO");
		String fileSvrNo = ParaBusiTechDO.getFileServ(chnlNo);
		
		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC, dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO reqBody = ElemUtil.getRootSDO(inElemName);
		TrcLog.info(logFile, "交易名称[" + svcLogic.getName() + "]，输入数据对象[" + inElemName + "]");

		CompSDO fsvrReq = (CompSDO) reqBody.getValue("TFMNGTRANUPLOADANDPUT_REQ");

		fsvrReq.setValue("FILE_TRANS_TP", "01");// 文件传输方式
		if(!StringTool.isNullOrEmpty(fileSvrNo))
		{
			fsvrReq.setValue("DIM_FLG", "000001");  // 维度标志：5位维度标识符（0否 1是），前5位值从报文头中获取，第6位根据下面报文体DEF_VAL字段中获取
			fsvrReq.setValue("DEF_VAL", fileSvrNo); // 自定义维度：文件服务器标识号
		}
		else
		{
//			fsvrReq.setValue("DIM_FLG", "000001");  // 维度标志
			throw new BaseException("80001011","暂未确定传输维度！");
		}
		
		fsvrReq.setValue("FILE_NUM", fileDaoList.size());// 文件数量
		// 设置文件列表
		for (int i = 0; i < fileDaoList.size(); i++) {
			FileDTO dto = fileDaoList.get(i);
			CompSDO fileCompSDO = new CompSDO("GPM_OUTPUT_TFMNGTRANUPLOADANDPUT_REQ_LIST");
			fileCompSDO.setValue("FILE_NAME", dto.getFileName());
			// 不需要送子目录名，送了反而有问题
			TrcLog.info(logFile, "获取第[" + i + "]文件：" + dto.toString());
			fsvrReq.setValue("LIST", fileCompSDO, i);
		}

		// 调用推送文件服务
		boolean bRet = PubUtil.dtaCall("GPM_OUTPUT", "TFmngTranUploadAndPut");
		if ( !bRet ) {
			TrcLog.error(logFile, "调用TFmngTranUploadAndPut服务失败");
			throw new BaseException("80001011","TFmngTranUploadAndPut");
		}
		
		CompSDO resBody = ElemUtil.getRootSDO(svcLogic.getOutElemName());
		CompSDO fsvrRes = (CompSDO) resBody.getValue("TFMNGTRANUPLOADANDPUT_RES");

		String fileSetSeq = (String) fsvrRes.getValue("FILE_SET_SEQ");
		TrcLog.info(logFile, "文件获取处理结束,返回的文件集id为:" + fileSetSeq);

		FieldSDO fileFieldSDORes = fsvrRes.getItemList().get("LIST");
		if(fileFieldSDORes != null){
			List fileListRes  = fileFieldSDORes.get();
			for(int i = 0; i < fileListRes.size(); i++){

				CompSDO fileCompSDO = (CompSDO) fileListRes.get(i);
				fileDaoList.get(i).setRmtFilePath((String) fileCompSDO.getValue("FULL_FILE_PATH"));
			}
				
		}

		return fileSetSeq;
	}
	/**
	 * 获取文件至本地
	 * 
	 * @param fileSvrNo  文件推送服务器标志
	 * @param List<FileSvrDTO> 文件传输DTO对象
	 * @return String 文件集ID
	 * 
	 */
	public String getAndDownFile(String fileSvrNo,List<FileDTO> fileDaoList) {
		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "文件获取处理开始...");

		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC, dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO reqBody = ElemUtil.getRootSDO(inElemName);
		TrcLog.info(logFile, "交易名称[" + svcLogic.getName() + "]，输入数据对象[" + inElemName + "]");

		CompSDO fsvrReq = (CompSDO) reqBody.getValue("TFMNGTRANGETANDDOWNLOAD_REQ");

		fsvrReq.setValue("FILE_TRANS_TP", "01");// 文件传输方式
		fsvrReq.setValue("DIM_FLG", "000001");  // 维度标志：5位维度标识符（0否 1是），前5位值从报文头中获取，第6位根据下面报文体DEF_VAL字段中获取
		fsvrReq.setValue("DEF_VAL", fileSvrNo); // 自定义维度：文件服务器标识号
		fsvrReq.setValue("FILE_NUM", fileDaoList.size());// 文件数量
		// 设置文件列表
		for (int i = 0; i < fileDaoList.size(); i++) {
			FileDTO dto = fileDaoList.get(i);
			CompSDO fileCompSDO = new CompSDO("GPM_OUTPUT_TFMNGTRANGETANDDOWNLOAD_REQ_LIST");
			fileCompSDO.setValue("FILE_NAME", dto.getFileName());
			// 不需要送子目录名，送了反而有问题
			TrcLog.info(logFile, "获取第[" + i + "]文件：" + dto.toString());
			fsvrReq.setValue("LIST", fileCompSDO, i);
		}

		// 调用推送文件服务
		boolean bRet = PubUtil.dtaCall("GPM_OUTPUT", "TFmngTranGetAndDownload");
		if ( !bRet ) {
			TrcLog.error(logFile, "调用TFmngTranGetAndDownload服务失败");
			throw new BaseException("80001011","TFmngTranGetAndDownload");
		}
		
		CompSDO resBody = ElemUtil.getRootSDO(svcLogic.getOutElemName());
		CompSDO fsvrRes = (CompSDO) resBody.getValue("TFMNGTRANGETANDDOWNLOAD_RES");

		String fileSetSeq = (String) fsvrRes.getValue("FILE_SET_SEQ");
		TrcLog.info(logFile, "文件获取处理结束,返回的文件集id为:" + fileSetSeq);

		return fileSetSeq;
	}
	
	/**
	 * 文件格式转换
	 */
	public FileDO fileConverSyn(FileDO fileDo) {
		
		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "文件格式转换处理开始...");

		if (StringTool.isNullOrEmpty(fileDo.getFileSetSeq())) {
			throw PubUtil.getBaseException("80004016");
		}
		
//		if ( dao.getTotNum() == 0 ) {//文件笔数为0，不需要转换
//			return dao;
////			throw PubUtil.getBaseException("80001037");
//		}

		// 调用文件格式转换服务
		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO bodySdoReq = ElemUtil.getRootSDO(inElemName);
		TrcLog.info(logFile, "交易名称[" + svcLogic.getName() + "]，输入数据对象[" + inElemName + "]");
		//获取文件格式输入对象
		CompSDO fileConvSynReqReq = (CompSDO) bodySdoReq.getValue("FBATFILECHGSYNREQ_REQ");
		
		//自定义域赋值
		if ( fileDo.getDefVal().length() == 0 ) {
			fileConvSynReqReq.setValue("DEF_VAL", "0", 0 );
		} else {
			fileConvSynReqReq.setValue("DEF_VAL", fileDo.getDefVal(), 0 );
		}
//		//功能域赋值
//		if ( fileDo.getFunction().length() == 0 ) {
//			fileConvSynReqReq.setValue("BUSI_TP", "0", 0 );
//		} else {
//			fileConvSynReqReq.setValue("BUSI_TP", fileDo.getFunction(), 0 );
//		}
//		//文件md5标志赋值
//		if ( fileDo.getFlg().length() == 0 ) {
//			fileConvSynReqReq.setValue("FLG", "0", 0 );
//		} else {
//			fileConvSynReqReq.setValue("FLG", dao.getFlag(), 0 );
//			if ( "1".equals(dao.getFlag()) ) {
//				fileConvSynReqReq.setValue("FILE_MD5", dao.getFileMd5(), 0 );//文件md5值
//			}
//		}
		
		//文件集ID赋值
		fileConvSynReqReq.setValue("FILE_SET_SEQ", fileDo.getFileSetSeq(), 0 );
		//文件明细总笔数赋值
		fileConvSynReqReq.setValue("TOT_NUM", fileDo.getFileNum(), 0 );
		if ( fileDo.getChgNo().trim().length() > 0 ) 
			fileConvSynReqReq.setValue("CHG_NO", fileDo.getChgNo());
		
		PubUtil.dtaCall("GPM_OUTPUT", "FBatFileChgSynReq");
		//获取输出数据对象
		CompSDO bodySdo = ElemUtil.getRootSDO(svcLogic.getOutElemName());
        //获取文件格式转换输出对象
		CompSDO fileConvSynReqRes = (CompSDO) bodySdo.getValue("FBATFILECHGSYNREQ_RES");
		
		FileDO fileDao = new FileDO();
		//文件集ID
		fileDao.setFileSetSeq(CommUtil.trim((String)fileConvSynReqRes.getValue("FILE_SET_SEQ")));
		//		文件md5值
		//		fileDao.setFileMd5(CommUtil.trim((String)fileConvSynReqRes.getValue("FILE_MD5")));
				
		TrcLog.log(logFile, "文件格式转换结束");

		return fileDao;
	}
}
