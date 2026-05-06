package com.adtec.starring_abf.busi.mlpp.pub.pay.dao;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BusiInfoDO;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class BusiInfoDao {
	public static final String DATA_ELEM = "BUSI_INFO";

	private static BusiInfoDao inst = null;

	public static synchronized BusiInfoDao getInstance() {

		if (inst == null) {
			inst = new BusiInfoDao();
		}
		return inst;
	}

	/**
	 * 根据商户类型、商户号查询所有商户信息
	 * 
	 * @param mertNo
	 * @param mertTp
	 * @param pagNo
	 * @param pageSize
	 * @return
	 */
	public List<BusiInfoDO> getBusiInfo(String mertNo, String mertTp, long pagNo, long pageSize) {
		List<BusiInfoDO> list = new ArrayList<BusiInfoDO>();

		String sql = "";
		long max = pagNo * pageSize;
		long min = max - pageSize;
		if (!StringTool.isNullOrEmpty(mertNo)) {
			sql = String.format(
					"SELECT A.ENTR_NO,A.ENTR_NAME AS MERT_NAME, A.SHORT_RMRK AS MERT_TP, A.ENTR_ADDR AS MERT_ADDR , A.ENTR_TEL_NO AS PHONE_NO, B.BUSI_NO,B.SIGN_PAT AS SIGN_FLG, C.RULE_TP,C.STR_TIME ,C.END_TIME "
							+ "FROM T_PIP_ENTR A LEFT JOIN T_PIP_BUSI B  ON A.ENTR_NO =B.ENTR_NO LEFT JOIN T_MLPP_TIME_CTRL C ON B.BUSI_NO=C.BUSI_NO "
							+ "WHERE A.SHORT_RMRK='%s' AND B.BUSI_NO ='%s'",
					mertTp, mertNo);
		} else {
			sql = String.format("SELECT E.* FROM (" + "SELECT D.*, ROWNUM FROM "
					+ "(SELECT A.ENTR_NO, A.ENTR_NAME AS MERT_NAME, A.SHORT_RMRK AS MERT_TP , A.ENTR_ADDR AS MERT_ADDR , A.ENTR_TEL_NO AS PHONE_NO, B.BUSI_NO,B.SIGN_PAT AS SIGN_FLG, C.RULE_TP,C.STR_TIME ,C.END_TIME "
					+ "FROM T_PIP_ENTR A LEFT JOIN T_PIP_BUSI B  ON A.ENTR_NO =B.ENTR_NO LEFT JOIN T_MLPP_TIME_CTRL C ON B.BUSI_NO=C.BUSI_NO "
					+ "WHERE A.SHORT_RMRK='%s' AND B.BUSI_NO IS NOT NULL ORDER BY BUSI_NO) D WHERE ROWNUM< %d ) E WHERE E.ROWNUM >%d",
					mertTp, max, min);
		}

		int rec = DBUtil.executeSelect(sql, DATA_ELEM);
		for (int i = 0; i < rec; i++) {
			list.add(new BusiInfoDO(i));
		}

		return list;
	}

	/**
	 * 获取符合条件商户总数
	 * 
	 * @param mertNo
	 * @param mertTp
	 * @return
	 */
	public long getTotBusiInfo(String mertNo, String mertTp) {

		String sql = "";

		if (!StringTool.isNullOrEmpty(mertNo)) {
			sql = String.format("SELECT COUNT(*)  AS TOT_NUM "
					+ "FROM T_PIP_ENTR A LEFT JOIN T_PIP_BUSI B  ON A.ENTR_NO =B.ENTR_NO LEFT JOIN T_MLPP_TIME_CTRL C ON B.BUSI_NO=C.BUSI_NO "
					+ "WHERE A.SHORT_RMRK='%s' AND B.BUSI_NO ='%s'", mertTp, mertNo);
		} else {
			sql = String.format("SELECT COUNT(*) AS TOT_NUM "
					+ "FROM T_PIP_ENTR A LEFT JOIN T_PIP_BUSI B  ON A.ENTR_NO =B.ENTR_NO LEFT JOIN T_MLPP_TIME_CTRL C ON B.BUSI_NO=C.BUSI_NO "
					+ "WHERE A.SHORT_RMRK='%s' AND B.BUSI_NO IS NOT NULL ", mertTp);
		}
		DBUtil.executeSelect(sql, DATA_ELEM);

		return ElemUtil.getLongElem(DATA_ELEM + "[0].TOT_NUM");
	}

}
