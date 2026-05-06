package com.adtec.starring_abf.busi.gpm.pub.outsvc.fsign.dto;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 系统名称: 金融交易云<br>
 * 模板名称: 流水号组件<br>
 * 类 名 称: FSignVerifSignVerifyResDTO<br>
 * 功能说明: FSignVerifSignVerifyResDTO<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn<br>
 * 开发时间: 2018年10月31日 下午2:56:50<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明<br>
 * ===================================================<br>
 * 2018-10-31 梁举仁 创建<br>
 */

public class FSignVerifSignVerifyResDTO {

	public static final String CUST_SIGN_TRAN_STAT = "S";
	private List<FSignVerifSignVerifyListResDTO> list;

	public FSignVerifSignVerifyResDTO() {

		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);

		CompSDO resBody = (CompSDO) res.getValue("VERIFSIGNVERIFY_RES");

		list = new ArrayList<FSignVerifSignVerifyListResDTO>();
		List<Object> tmpList = resBody.getItemList().get("LIST").get();
		for (int i = 0; i < tmpList.size(); i++) {
			CompSDO resDtl = (CompSDO) tmpList.get(i);
			FSignVerifSignVerifyListResDTO fsignVerifSignVerifyListResDTO = new FSignVerifSignVerifyListResDTO();
			fsignVerifSignVerifyListResDTO.setStat(CommUtil.trim((String) resDtl.getValue("STAT")));
			fsignVerifSignVerifyListResDTO.setOthCustNo(CommUtil.trim((String) resDtl.getValue("OTH_CUST_NO")));
			fsignVerifSignVerifyListResDTO.setAcct(CommUtil.trim((String) resDtl.getValue("ACCT")));

			List<Object> tmpDynList = resDtl.getItemList().get("LIMIT_LIST").get();
			for (int j = 0; j < tmpDynList.size(); j++) {
				CompSDO resDynDtl = (CompSDO) tmpDynList.get(j);
				FSignVerifSignVerifyLimitListResDTO fsignVerifSignVerifyDynListResDTO = new FSignVerifSignVerifyLimitListResDTO();
				fsignVerifSignVerifyDynListResDTO.setChnlNo(CommUtil.trim((String) resDynDtl.getValue("CHNL_NO")));
				fsignVerifSignVerifyDynListResDTO.setLimFlg(CommUtil.trim((String) resDynDtl.getValue("LIM_FLG")));
				fsignVerifSignVerifyDynListResDTO.setLimNum((long) resDynDtl.getValue("LIM_NUM"));
				fsignVerifSignVerifyDynListResDTO.setLimAmt((double) resDynDtl.getValue("LIM_AMT"));
				fsignVerifSignVerifyListResDTO.getLimitList().add(fsignVerifSignVerifyDynListResDTO);
			}
			list.add(fsignVerifSignVerifyListResDTO);

		}

	}

	/**
	 * @return list
	 */
	public List<FSignVerifSignVerifyListResDTO> getList() {
		return list;
	}

	/**
	 * @param list
	 *            要设置的 list
	 */
	public void setList(List<FSignVerifSignVerifyListResDTO> list) {
		this.list = list;
	}

	/*
	 * （非 Javadoc）
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "FSignVerifSignVerifyResDTO [list=" + list + "]";
	}

}
