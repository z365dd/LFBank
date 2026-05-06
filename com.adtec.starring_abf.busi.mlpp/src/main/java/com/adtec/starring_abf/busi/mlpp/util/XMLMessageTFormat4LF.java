/*
 *    Copyright (c) 2013 ADTEC
 *    All rights reserved
 *
 *    本程序为自由软件；您可依据自由软件基金会所发表的GNU通用公共授权条款规定，就本程序再为发布与／或修改；无论您依据的是本授权的第二版或（您自行选择的）任一日后发行的版本。
 *    本程序是基于使用目的而加以发布，然而不负任何担保责任；亦无对适售性或特定目的适用性所为的默示性担保。详情请参照GNU通用公共授权。
 */

package com.adtec.starring_abf.busi.mlpp.util;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.Namespace;
import org.jdom2.input.SAXBuilder;
import org.jdom2.output.XMLOutputter;

import com.adtec.starring.buffer.IBuffer;
import com.adtec.starring.buffer.support.ReadonlyByteBuffer;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.EPOper;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.exception.SysErr;
import com.adtec.starring.expr.Expr;
import com.adtec.starring.format.IBufferFormat;
import com.adtec.starring.format.IFormat;
import com.adtec.starring.format.support.AbstractBufferFormat;
import com.adtec.starring.format.support.FormatParam;
import com.adtec.starring.global.SysDef;
import com.adtec.starring.log.FmtLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.respool.ResPool;
import com.adtec.starring.respool.SystemParameter;
import com.adtec.starring.struct.dataelem.DataElemItem;
import com.adtec.starring.struct.dataelem.DataElement;
import com.adtec.starring.struct.dta.DTA;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.format.Format;
import com.adtec.starring.struct.format.FormatItem;
import com.adtec.starring.struct.service.Service;
import com.adtec.starring.util.StringTool;

public class XMLMessageTFormat4LF extends AbstractBufferFormat {
	public static final String NAMEATTRIBUTE = "name";// name属性
	public static final String VALUEATTRIBUTE = "value";// value属性
	public static final String ARRAYXMLNODE = "array";// array数组标签
	public static final String LENGTHATTRIBUTE = "length";// 数据字典数组值个数
	public static final String DATADICTXMLNODE = "field";
	public static final String DATAOBJECTXMLNODE = "object";
	public static final String NULLDATA = "";// 空值

	public static final String E_FMT_PARSE_ITEM_NULL = "20000000";

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.IFormat#IOFParseFmt(byte[], int, int)
	 */
	@Override
	public int IOFParseFmt(byte[] buffer, int offset, int length, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub
		return IOFParseFmt(buffer, offset, length, null, formatParam);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.IFormat#IOFParseFmt(byte[], int, int,
	 * com.adtec.starring.log.FmtLog)
	 */
	@Override
	public int IOFParseFmt(byte[] buffer, int offset, int length, FmtLog logger, FormatParam formatParam)
			throws BaseException {
		Format format = formatParam.getFormat();
		String epId = formatParam.getEpId();
		int groupId = formatParam.getGroupId();
		// TODO Auto-generated method stub
		if (!StringTool.isNullOrEmpty(format.getParseExpr())) {
			// 数据填装到系统元素
			if (offset != 0) {
				// 拷贝数据到临时缓冲
				byte[] temp = new byte[length];
				System.arraycopy(buffer, offset, temp, 0, length);
				buffer = temp;
			}

			EPOper.put(epId, SysDef.GDTA_FORMAT + groupId + SysDef.ITEMDATA + "[0]", buffer);
			EPOper.put(epId, SysDef.GDTA_FORMAT + groupId + SysDef.ITEMDTA_LENGTH + "[0]", buffer.length);

			// 执行解析前表达式
			byte[] temp = parseBeforeDispose(format.getParseExpr(), formatParam);

			return IOFParseFmt(new ByteArrayInputStream(temp, 0, temp.length), logger, formatParam);
		} else {
			return IOFParseFmt(new ByteArrayInputStream(buffer, offset, length), logger, formatParam);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.IFormat#IOFParseFmt(java.io.InputStream)
	 */
	@Override
	public int IOFParseFmt(InputStream input, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub
		return IOFParseFmt(input, null, formatParam);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.IFormat#IOFParseFmt(java.io.InputStream,
	 * com.adtec.starring.log.FmtLog)
	 */
	@Override
	public int IOFParseFmt(InputStream input, FmtLog logger, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub
		// added by cuizhw at 2017/5/3 将inBuffer放于DtaInfo中供客户化调用
		DtaInfo dtaInfo = DtaInfo.getInstance();
		Object inBufferBak = (Object) dtaInfo.getInStreamBuffer();
		dtaInfo.setInStreamBuffer(input);
		boolean isLog = false;
		Format format = formatParam.getFormat();
		String epId = formatParam.getEpId();
		int groupId = formatParam.getGroupId();
		if (logger == null) {
			formatParam.setLogger(new FmtLog(FmtLog.PARSE,
					(String) EPOper.get(epId, SysDef.GDTA_FORMAT + "0" + SysDef.SVCNAME + "[0]"), format.getFmtName()));
			isLog = true;
		} else {
			formatParam.setLogger(logger);
		}
		String nameSpace, nameSpaceNS = null;
		if (DtaInfo.getInstance().getDtaType() == SystemParameter.DATAMAP_ALA) {
			nameSpace = ResPool.configMap.get("nameSpace");
			nameSpaceNS = ResPool.configMap.get("nameSpaceNS");
		} else {
			DTA dta = (DTA) PoolOperate.getResData(PoolOperate.DTA, dtaInfo.getDtaName());
			nameSpace = dta.getDtaParm().getNameSpace();
			nameSpaceNS = dta.getDtaParm().getNameSpaceNS();
			if (!StringTool.isNullOrEmpty(dtaInfo.getSvcName())) {
				Service service = (Service) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.SERVICE,
						dtaInfo.getSvcName());
				if (service.isWsdl()) {
					nameSpace = service.getNameSpace();
					nameSpaceNS = service.getNameSpaceNS();
				}
			}
		}
		formatParam.setNameSpace(nameSpace);
		formatParam.setNameSpaceNS(nameSpaceNS);
		// 检查是否有设置编码集
		String encoding = format.getEncoding();
		if (StringTool.isNullOrEmpty(encoding)) {
			throw new BaseException(SysErr.E_WRONGCONFIG, formatParam.getFormatName(), "encoding",
					format.getEncoding());
		}

		try {
			SAXBuilder build = new SAXBuilder();

			InputStreamReader isr = new InputStreamReader(input, encoding);
			Document doc = build.build(isr);

			// 获取根目录
			Element root = doc.getRootElement();
			// 解析XML报文
			parseElement(root, null, encoding, formatParam);
			// 执行平台元素映射
			fmtToPlat(epId, groupId, format);
		} catch (BaseException e) {
			throw e;
		} catch (Throwable e) {
			throw new BaseException(SysErr.E_FMT_PARSEFAILED, e, format.getFmtName());
		} finally {
			// 记录报文解析日志
			if (isLog) {
				formatParam.getLogger().writeFmtLog();
			}
			dtaInfo.setInStreamBuffer(inBufferBak);
		}

		return 0;
	}

	/**
	 * XML 报文解析，有子格式嵌套时递归调用此函数
	 * 
	 * @param node     结构根节点
	 * @param parent   上层指定数据存储结构
	 * @param encoding 上层指定编码集
	 * @param logger   日志对象
	 * @throws BaseException 解析过程中抛出系统异常
	 */
	protected void parseElement(Element node, FieldSDO parent, String encoding, FormatParam formatParam) {
		Format format = formatParam.getFormat();
		String epId = formatParam.getEpId();
		int groupId = formatParam.getGroupId();
		// 搜索报文格式对应数据元素定义
		DataElement dataElem = (DataElement) PoolOperate.getResData(PoolOperate.DATAELEM, format.getElemName());

		// 构建本格式数据结构根节点
		CompSDO rootSdo = null;
		if (parent != null) {
			// 将当前结构的compSDO追加到上层节点的值列表末尾
			rootSdo = new CompSDO(format.getElemName());
			parent.get().add(rootSdo);
		} else {
			rootSdo = EPOper.getCompSDO(epId, format.getElemName(), groupId);
		}

		// 遍历格式项定义
		for (FormatItem item : format.getItemList()) {
			if (item.isItemIgnr()) {
				// 跳过忽略格式项
				continue;
			}

			try {
				if (item.getItemType() == SystemParameter.FORMAT_ITEMTYPE_ITEM) {
					IBuffer buffer = this.parseSimpleItem(item, dataElem, node, encoding, rootSdo, formatParam);
					// 不允许为空判断
					if (buffer == null && !item.isNotNull()) {
						throw new BaseException(SysErr.E_FMT_MARK_NOTFIND, getElemName(item));
					}

					// 检查是否需要进行子格式处理(关联子格式配置)
					if (buffer != null && (!StringTool.isNullOrEmpty(item.getSubName())
							|| !StringTool.isNullOrEmpty(item.getSubExpr()))) {
						int len = buffer.getLength();
						byte[] data = buffer.read(len);

						// 解析关联拓展子格式
						String subName = item.getSubName();
						if (StringTool.isNullOrEmpty(subName)) {
							DtaInfo dtaInfo = DtaInfo.getInstance();
							subName = subItemNameDispose(item.getSubExpr(), formatParam.getEpId(), dtaInfo.getIndex());

						}
						parseSubItem(subName, item, data, formatParam);
					}
				} else if (item.getItemType() == SystemParameter.FORMAT_ITEMTYPE_FMT) {
					// 子格式
					Format fmt = formatParam.getFormat();
					Format subFmt = (Format) PoolOperate.getResData(PoolOperate.FORMAT, item.getSubName());
					formatParam.setFormat(subFmt);
					formatParam.setFormatName(subFmt.getName());
					parseSubItem(item, dataElem, node, encoding, rootSdo, formatParam);
					formatParam.setFormat(fmt);
					formatParam.setFormatName(fmt.getName());
				} else if (item.getItemType() == SystemParameter.FORMAT_ITEMTYPE_EXPR) {
					// 函数
					Format fmt = formatParam.getFormat();
					Format subFmt = (Format) PoolOperate.getResData(PoolOperate.FORMAT,
							(String) Expr.calc(item.getSubExpr(), epId, groupId));
					formatParam.setFormat(subFmt);
					formatParam.setFormatName(subFmt.getName());
					parseSubItem(item, dataElem, node, encoding, rootSdo, formatParam);
					formatParam.setFormat(fmt);
					formatParam.setFormatName(fmt.getName());
				} else {
					throw new BaseException(SysErr.E_WRONGCONFIG, formatParam.getFormatName() + "." + item.getSubName(),
							"ItemType", item.getItemType());
				}
			} catch (BaseException e) {
				throw e;
			} catch (Throwable e) {
				throw new BaseException(SysErr.E_FMT_PARSEITEMFAILED, e,
						item.getElemName() + "/" + item.getSubNodeName());
			}
		}
	}

	/**
	 * 解析子格式，按照格式项定义解析子格式，支持循环解析
	 * 
	 * @param item         格式项定义
	 * @param dataElemItem 数据元素项定义
	 * @param node         XML 节点
	 * @param charset      编码集
	 * @param parent       上层数据结构
	 * @return 解析数据项信息描述
	 * @throws BaseException 解析过程中产生系统异常
	 */
	protected void parseSubItem(FormatItem item, DataElement dataElem, Element node, String encoding, CompSDO parent,
			FormatParam formatParam) {
		String epId = formatParam.getEpId();
		int groupId = formatParam.getGroupId();
		DataElemItem dataElemItem = null;
		// 决定子格式名，固定子格式名或表达式子格式名二选一
		String subFormatName = item.getSubName();
		if (StringTool.isNullOrEmpty(subFormatName)) {
			// 尝试执行子格式表达式解析获得子格式名
			subFormatName = subItemNameDispose(item.getSubExpr(), epId, groupId);
			if (item.getItemType() == SystemParameter.FORMAT_ITEMTYPE_EXPR) {
				dataElem = (DataElement) dataElem.objectClone();
				Format subFormat = (Format) PoolOperate.getResData(PoolOperate.FORMAT, subFormatName);
				String eleName = subFormat.getElemName();
				DataElement dataElement = (DataElement) PoolOperate.getResData(PoolOperate.DATAELEM, eleName);
				dataElemItem = new DataElemItem();
				dataElemItem.setItemDesc(dataElement.getElementDesc());
				dataElemItem.setItemType(SystemParameter.ELEM_ITEMTYPE_DATAELEM);
				dataElemItem.setTypeName(dataElement.getName());
				// 判断是否为数组
				dataElemItem.setArray(dataElem.getItemList().get(item.getSubNodeName()).isArray());
				dataElemItem.setNodeType(SystemParameter.ELEM_NODETYPE_NODE);// 数字
				dataElemItem.setSecurity(false);
				dataElemItem.setItemName(item.getSubNodeName());
				dataElem.getItemList().put(item.getSubNodeName(), dataElemItem);
			}
		}

		// 检测子格式定义
		if (StringTool.isNullOrEmpty(subFormatName)) {
			throw new BaseException(SysErr.E_WRONGCONFIG, formatParam.getFormatName(), "SubName", "null");
		}

		FieldSDO field = null;
		String subNodeName;
		// subname是子报文 表达式报文时 不能确定子报文 所以判断子报文为不为空 SubNodeName是数据对象的属性名
		if (!StringTool.isNullOrEmpty(item.getSubName())) {
			// 取得子格式在本格式中存放元素定义
			dataElemItem = dataElem.getItemList().get(item.getSubNodeName());

			if (null == dataElemItem) {
				throw new BaseException(E_FMT_PARSE_ITEM_NULL,
						item.getElemName() + "/" + item.getSubName() + "/" + item.getSubNodeName());
			}

			if (dataElemItem.getItemType() != SystemParameter.ELEM_ITEMTYPE_DATAELEM
					&& dataElemItem.getItemType() != SystemParameter.ELEM_ITEMTYPE_ABSTRACT) {
				throw new BaseException(SysErr.E_WRONGCONFIG, formatParam.getFormatName() + "." + item.getSubName(),
						"SubNodeName", item.getSubNodeName());
			}
			Format fmt = (Format) PoolOperate.getResData(PoolOperate.FORMAT, item.getSubName());
			DataElement dataElement = (DataElement) PoolOperate.getResData(PoolOperate.DATAELEM, fmt.getElemName());
			subNodeName = dataElement.getXmlNodeName();
			// ??是否需要判断子格式元素名关联的资源和子格式数据元素资源一致
		} else {
			// 不映射的子格式
			Format subFormat = (Format) PoolOperate.getResData(PoolOperate.FORMAT, subFormatName);
			// 搜索报文格式对应数据元素定义
			DataElement subRootElem = (DataElement) PoolOperate.getResData(PoolOperate.DATAELEM,
					subFormat.getElemName());
			subNodeName = subRootElem.getXmlNodeName();
		}
		formatParam.setPareFormatItem(item);
		IFormat subFormat = formatParam.getFormatRegister().getFormat(formatParam);
		if (!(subFormat instanceof XMLMessageTFormat4LF)) {
			throw new BaseException(SysErr.E_FMT_UNSUPPORTFMT, subFormat.getClass().getName(),
					"XMLMessageTFormatSpclSimple");
		}

		if (null != dataElemItem) {
			// 构建子格式在上层格式中存放的数据单元
			field = new FieldSDO(dataElemItem);
			field.setElementName(dataElemItem.getItemName());
			field.setArray(dataElemItem.isArray());
		} else {

		}
		List<Element> subNodeList = null;
		if (item.getItemType() == SystemParameter.FORMAT_ITEMTYPE_EXPR) {
			// 判断子格式是否定制标签
			if (StringTool.isNullOrEmpty(item.getTagName())) {
				subNodeList = getChildrenElement(node, subNodeName, dataElemItem, formatParam.getNameSpace(),
						formatParam.getNameSpaceNS());
			} else {
				subNodeList = getChildrenElement(node, item.getTagName(), dataElemItem, formatParam.getNameSpace(),
						formatParam.getNameSpaceNS());
			}
		} else {
			// 判断子格式是否定制标签
			if (StringTool.isNullOrEmpty(item.getTagName())) {
				subNodeList = getChildrenElement(node, item.getSubNodeName(), dataElemItem, formatParam.getNameSpace(),
						formatParam.getNameSpaceNS());
			} else {
				subNodeList = getChildrenElement(node, item.getTagName(), dataElemItem, formatParam.getNameSpace(),
						formatParam.getNameSpaceNS());
			}
		}
		Iterator subNodeIterator = subNodeList.iterator();
		int subIndex = 0;// 子格式记录坐标
		while (subNodeIterator.hasNext()) {
			Element subNode = (Element) subNodeIterator.next();
			// 记录子格式解析日志
			formatParam.getLogger().inSub(subFormatName, subIndex);

			((XMLMessageTFormat4LF) subFormat).parseElement(subNode, field, encoding, formatParam);
			formatParam.getLogger().outSub();
			// 累加子格式坐标
			subIndex++;
		}
		// 不允许为空值判断
		if (subIndex == 0 && !item.isNotNull()) {
			throw new BaseException(SysErr.E_FMT_MARK_NOTFIND, getElemName(item));
		}

		if (null != field) {
			// 判断是否需要将存储单元存入上层节点
			if (!field.get().isEmpty()) {
				parent.set(field.getElementName(), field);
			}
		}
	}

	/**
	 * 获取多个子格式，该类型报文子格式数组重复结构即可
	 * 
	 * @param element     节点
	 * @param elemName    节点名称
	 * @param nameSpace   名字空间
	 * @param nameSpaceNS 名字前缀
	 * @return 子节点列表
	 */
	private List<Element> getChildrenElement(Element element, String elemName, DataElemItem dataElemItem,
			String nameSpace, String nameSpaceNS) {
		List<Element> subNodeList = new ArrayList<Element>();// 返回的list

		if (dataElemItem.isArray()) {
			// 数组，得到当前节点下所有array节点，然后根据name属性得到当前数据对象对应的报文数据
			List<Element> arrayList = element.getChildren(ARRAYXMLNODE);// 得到当前节点下的所有array节点
			if (arrayList.size() <= 0) {
				arrayList = element.getChildren(ARRAYXMLNODE, Namespace.getNamespace(nameSpace));
			}
			if (arrayList.size() <= 0) {
				arrayList = element.getChildren(ARRAYXMLNODE, Namespace.getNamespace(nameSpaceNS, nameSpace));
			}
			for (Element sub : arrayList) {
				String eleName = sub.getAttributeValue(NAMEATTRIBUTE);
				if (eleName.equals(elemName)) {
					subNodeList = sub.getChildren();
				}
			}
		} else {
			// 非数组，获取当前节点下所有子节点，然后根据name属性得到当前数据对象的报文数据
			List<Element> childsList = element.getChildren();// 获得当前节点下所有字节的
			for (Element sub : childsList) {
				String eleName = sub.getAttributeValue(NAMEATTRIBUTE);
				if (eleName.equals(elemName)) {
					subNodeList.add(sub);
				}
			}
		}
		return subNodeList;
	}

	/**
	 * 获取单个子节点
	 * 
	 * @param element     节点
	 * @param elemName    节点名称
	 * @param nameSpace   名字空间
	 * @param nameSpaceNS 名字前缀
	 * @return 子节点
	 */
	private Element getChildElement(Element element, String elemName) {
		Element subNode = null;
		List<Element> subList = element.getChildren();
		for (Element sub : subList) {
			String eleName = sub.getAttributeValue(NAMEATTRIBUTE);
			if (eleName.equals(elemName)) {
				subNode = sub;
				break;
			}
		}
		return subNode;
	}

	/**
	 * 从指定格式项中选取节点名
	 * 
	 * @param item 格式项配置信息
	 * @return 节点名
	 */
	protected String getElemName(FormatItem item) {
		if (StringTool.isNullOrEmpty(item.getSubNodeName())) {
			return item.getElemName();
		} else {
			return item.getSubNodeName();
		}
	}

	/**
	 * 解析简单格式项
	 * 
	 * @param item     格式项定义
	 * @param dataElem 数据元素定义
	 * @param node     XML 节点
	 * @param encoding 编码集
	 * @param parent   上层结构，必须填写
	 * @throws IOException
	 */
	protected IBuffer parseSimpleItem(FormatItem item, DataElement dataElem, Element node, String encoding,
			CompSDO parent, FormatParam formatParam) throws IOException {
		String epId = formatParam.getEpId();
		int groupId = formatParam.getGroupId();
		// 寻找当前格式项对应的数据元素项
		DataElemItem dataElemItem = dataElem.getItemList().get(item.getElemName());
		// 如果没有找到对应的数据元素项定义，视为定义错误
		if (dataElemItem == null) {
			throw new BaseException(SysErr.E_WRONGCONFIG, formatParam.getFormatName() + "." + item.getSubName(),
					"DataElemItem", item.getElemName());
		}

		// 当前项为常量
		if (!StringTool.isNullOrEmpty(item.getConstData())) {
			// 常量处理表达式
			Expr.calc(item.getConstData(), epId, groupId);
			return null;
		}
		String nameSpace = formatParam.getNameSpace();
		String nameSpaceNS = formatParam.getNameSpaceNS();
		String data = null;
		if (SystemParameter.ELEM_NODETYPE_ATT == dataElemItem.getNodeType()) {
			// 属性
			if (!StringTool.isNullOrEmpty(item.getTagName())) {
				data = node.getAttributeValue(item.getTagName());
			} else {
				data = node.getAttributeValue(item.getElemName());// 得到属性的值
			}
		} else if (SystemParameter.ELEM_NODETYPE_NODE == dataElemItem.getNodeType()) {
			// 节点
			if (!dataElemItem.isArray()) {// 非数组
				// 判断是否定制标签
				Element itemNode = null;
				if (StringTool.isNullOrEmpty(item.getTagName())) {
					itemNode = getChildElement(node, item.getElemName());
				} else {
					itemNode = getChildElement(node, item.getTagName());
				}

				if (null != itemNode)
					data = itemNode.getAttributeValue(VALUEATTRIBUTE);// 得到value属性的值
			} else {// 数组
				// 判断是否定制标签
				List<Element> itemNodeList = null;
				if (StringTool.isNullOrEmpty(item.getTagName())) {
					itemNodeList = getChildrenElement(node, item.getElemName(), dataElemItem, nameSpace, nameSpaceNS);
				} else {
					itemNodeList = getChildrenElement(node, item.getTagName(), dataElemItem, nameSpace, nameSpaceNS);
				}
				IBuffer buffer = null;
				for (Element element : itemNodeList) {
					if (null != element) {
						data = element.getAttributeValue(VALUEATTRIBUTE);
						buffer = parseOperItem(data, item, dataElem, node, encoding, parent, formatParam);
					}
				}
				return buffer;
			}
		}
		return parseOperItem(data, item, dataElem, node, encoding, parent, formatParam);
	}

	private IBuffer parseOperItem(String data, FormatItem item, DataElement dataElem, Element node, String encoding,
			CompSDO parent, FormatParam formatParam) {
		byte[] byteData = null;
		String epId = formatParam.getEpId();
		int groupId = formatParam.getGroupId();
		IBuffer buffer = null;

		// 寻找当前格式项对应的数据元素项
		DataElemItem dataElemItem = dataElem.getItemList().get(item.getElemName());

		// 将格式项解码后数据填入数据池
		if (null != data) {
			byteData = data.getBytes();
			EPOper.put(epId, SysDef.GDTA_FORMAT + groupId + SysDef.ITEMDATA + "[0]", byteData);
			EPOper.put(epId, SysDef.GDTA_FORMAT + groupId + SysDef.ITEMDTA_LENGTH + "[0]", byteData.length);
		}

		FieldSDO field = null;
		// 执行解析格式项表达式
		if (!StringTool.isNullOrEmpty(item.getItemParseExpr())) {
			// 定义解析处理表达式，由解析处理表达式存入解析的 FieldSDO
			buffer = parseItemDispose(item.getItemParseExpr(), formatParam);

			if (parent.getItemList().containsKey(item.getElemName()))
				field = parent.getItemList().get(item.getElemName());
			else {
				field = new FieldSDO(dataElemItem);
				parent.set(item.getElemName(), field);
			}
			deserialize(field, item, encoding, data);
		} else {
			// 从原始报文中或表达式处理中成功取得待转换字节数据，使用反序列化组件转换得到SDO
			if (parent.getItemList().containsKey(item.getElemName())) {
				// 取出已存在FieldSDO，将本次解析值追加到数组末尾
				field = parent.getItemList().get(item.getElemName());
				// 蒋岭确认需求：允许格式项重复定义，如果重复则后解析数据覆盖前值，检查元素定义中数组特性
			} else {
				// 构建数据存储到指定SDO中
				field = new FieldSDO(dataElemItem);
				parent.set(item.getElemName(), field);
			}

			if (null != byteData) {
				// 按数据池使用规则，空对象则值列表长度为0
				deserialize(field, item, encoding, data);
				buffer = new ReadonlyByteBuffer(byteData);
			}
		}

		if (null == byteData) {
			formatParam.getLogger().itemFmtLog(field.getElementName(), item.getItemDesc(), field.size(),
					field.getDataElemItem().getDataDict().getDataType(), null, 0, data,
					field.getDataElemItem().getDataDict());
		} else {
			formatParam.getLogger().itemFmtLog(field.getElementName(), item.getItemDesc(), field.size() - 1,
					field.getDataElemItem().getDataDict().getDataType(), field.get().get(field.size() - 1),
					byteData.length, data, field.getDataElemItem().getDataDict());
		}
		return buffer;
	}

	/**
	 * 按照数据字典，将序列化字节流转换为平台封装数据节点
	 * 
	 * @param sdo      已构造的存储单元
	 * @param item     格式项定义
	 * @param encoding 外层解析指定编码集
	 * @param value    数据值
	 */
	protected void deserialize(FieldSDO sdo, FormatItem item, String encoding, String strValue) {
		try {
			Object value = null;
			switch (sdo.getDataElemItem().getDataDict().getDataType()) {
			case SystemParameter.STRING:
				value = strValue;
				break;
			case SystemParameter.SHORT:
				value = Short.valueOf(strValue);
				break;
			case SystemParameter.INT:
				value = Integer.valueOf(strValue);
				break;
			case SystemParameter.LONG:
				if (null == strValue || "".equals(strValue)) {
					value = Long.valueOf("0");
				} else {
					value = Long.valueOf(strValue);
				}
				break;
			case SystemParameter.FLOAT:
				if (null == strValue || "".equals(strValue)) {
					value = Float.valueOf("0");
				} else {
					value = Float.valueOf(strValue);
				}
				break;
			case SystemParameter.DOUBLE:
				if (null == strValue || "".equals(strValue)) {
					value = Double.valueOf("0");
				} else {
					value = Double.valueOf(strValue);
				}

				break;
			case SystemParameter.BINARY:
				value = strValue.getBytes(encoding);
				break;
			case SystemParameter.BOOLEAN:
				value = Boolean.parseBoolean(strValue);
				break;
			default:
			}

			sdo.set(value);
		} catch (BaseException e) {
			throw e;
		} catch (Throwable e) {
			throw new BaseException(SysErr.E_FMT_PARSE_ITEM_VALUE, e, item.getElemName(), strValue);
		}
	}

	/**
	 * 组织数据对象报文(报文最小单位)
	 * 
	 * @param field     数据元素(叶子节点)
	 * @param idx       本次处理数据下标
	 * @param item      格式项定义
	 * @param outBuffer 输出缓冲
	 * @param charset   编码集
	 * @throws BaseException 组包过程中产生系统异常
	 */
	protected String serialize(FieldSDO sdo, int idx, FormatItem item, String encoding) {
		String value = "";
		DataElemItem elemItem = sdo.getDataElemItem();

		// 检查是否为数组标记正确与否
		if (!elemItem.isArray()) {
			if (idx != 0) {
				throw new BaseException(SysErr.E_WRONGINDEX,
						"FieldSDO[" + elemItem.getItemName() + "].Index[" + idx + "]", "" + idx);
			}
		} else {
			if (idx >= sdo.get().size()) {
				throw new BaseException(SysErr.E_WRONGINDEX,
						"FieldSDO[" + elemItem.getItemName() + "].Index[" + idx + "]", "" + idx);
			}
		}
		Object data = sdo.get(idx);

		try {
			int dec = sdo.getDataElemItem().getDataDict().getDataDec();

			switch (elemItem.getDataDict().getDataType()) {
			case SystemParameter.STRING:
				value = (String) data;
				break;
			case SystemParameter.SHORT:
				value = data.toString();
				break;
			case SystemParameter.INT:
				value = data.toString();
				break;
			case SystemParameter.LONG:
				value = data.toString();
				break;
			case SystemParameter.FLOAT:
				// value = data.toString();
				// 修改float模式
				value = new DecimalFormat(String.format("#.%1$0" + dec + "d", 0)).format((Float) data);
				value = String.valueOf(new BigDecimal(value));
				break;
			case SystemParameter.DOUBLE:
				// int dec = sdo.getDataElemItem().getDataDict().getDataDec();
				value = new DecimalFormat(String.format("#.%1$0" + dec + "d", 0)).format((Double) data);
				value = String.valueOf(new BigDecimal(value));
				break;
			case SystemParameter.BINARY:
				value = new String((byte[]) data, encoding);
				break;
			case SystemParameter.DBOOLEAN:
				value = data.toString();
				break;
			default:
			}
		} catch (BaseException e) {
			throw e;
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			throw new BaseException(SysErr.E_FMT_BUILD_ITEM_VALUE, e, item.getElemName());
		} catch (Throwable e) {
			throw new BaseException(SysErr.E_FMT_BUILD_ITEM_VALUE, e, item.getElemName());
		}
		return value;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.IFormat#IOFBuildFmt()
	 */
	@Override
	public byte[] IOFBuildFmt(FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub
		return IOFBuildFmt(null, formatParam);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.IFormat#IOFBuildFmt(com.adtec.starring.log.
	 * FmtLog)
	 */
	@Override
	public byte[] IOFBuildFmt(FmtLog logger, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub
		byte[] buffer = null;
		boolean isLog = false;
		Format format = formatParam.getFormat();
		String epId = formatParam.getEpId();
		int groupId = formatParam.getGroupId();
		if (logger == null) {
			formatParam.setLogger(new FmtLog(FmtLog.BUILD,
					(String) EPOper.get(epId, SysDef.GDTA_FORMAT + "0" + SysDef.SVCNAME + "[0]"), format.getFmtName()));
			isLog = true;
		} else {
			formatParam.setLogger(logger);
		}

		// 检查是否有设置编码集
		String encoding = format.getEncoding();
		if (StringTool.isNullOrEmpty(encoding)) {
			throw new BaseException(SysErr.E_WRONGCONFIG, formatParam.getFormatName(), "encoding",
					format.getEncoding());
		}

		try {
			// 执行平台元素映射
			platToFmt(epId, groupId, format);

			org.jdom2.output.Format ft = org.jdom2.output.Format.getPrettyFormat();
			// 设置 xml文件的缩进为 4个空格
			ft.setIndent("\t");
			// added by cuizhw at 2015/05/08 增加简单模式与标准模式的判断 begin
			if (format.getXmlType() == SystemParameter.SIMPLE) {
				ft.setExpandEmptyElements(false);
			} else {
				ft.setExpandEmptyElements(true);
			}
			ft.setLineSeparator("");
			XMLOutputter out = new XMLOutputter(ft.setEncoding(encoding));

			// 搜索报文格式对应数据元素定义
			DataElement rootElem = (DataElement) PoolOperate.getResData(PoolOperate.DATAELEM, format.getElemName());
			String nameSpace, nameSpaceNS = null;
			if (DtaInfo.getInstance().getDtaType() == SystemParameter.DATAMAP_ALA) {
				nameSpace = ResPool.configMap.get("nameSpace");
				nameSpaceNS = ResPool.configMap.get("nameSpaceNS");
			} else {
				DtaInfo dtaInfo = DtaInfo.getInstance();
				DTA dta = (DTA) PoolOperate.getResData(PoolOperate.DTA, dtaInfo.getDtaName());
				nameSpace = dta.getDtaParm().getNameSpace();
				nameSpaceNS = dta.getDtaParm().getNameSpaceNS();
				if (!StringTool.isNullOrEmpty(dtaInfo.getSvcName())) {
					Service service = (Service) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.SERVICE,
							dtaInfo.getSvcName());
					if (service.isWsdl()) {
						nameSpace = service.getNameSpace();
						nameSpaceNS = service.getNameSpaceNS();
					}
				}
			}
			// 若名字空间不存在，则前缀也设为null
			if (StringTool.isNullOrEmpty(nameSpace)) {
				nameSpaceNS = null;
			}

			// 检查数据结构存储单元是否为空
			CompSDO rootSdo = EPOper.getCompSDO(epId, format.getElemName(), groupId);
			// 创建XML
			formatParam.setNameSpace(nameSpace);
			formatParam.setNameSpaceNS(nameSpaceNS);
			Element rootNode = new Element(rootSdo.getDataElement().getXmlNodeName(), nameSpaceNS, nameSpace);
			buildElement(rootNode, rootSdo, encoding, formatParam);

			Document xmlDoc = new Document(rootNode);
			buffer = out.outputString(xmlDoc).getBytes(encoding);
			// 将原始报文组织结果放入数据池
			EPOper.put(epId, SysDef.GDTA_FORMAT + groupId + SysDef.ITEMDATA + "[0]", buffer);
			EPOper.put(epId, SysDef.GDTA_FORMAT + groupId + SysDef.ITEMDTA_LENGTH + "[0]", buffer.length);

			// 组包后表达式处理
			byte[] tempBuf = buildAfterDispose(format.getBuildExpr(), formatParam);
			if (null != tempBuf) {
				buffer = tempBuf;
			}
			// added by cuizhw at 2015/05/13 增加BaseException判断
		} catch (BaseException e) {
			throw e;
		} catch (Throwable e) {
			throw new BaseException(SysErr.E_FMT_BUILDFAILED, e, format.getFmtName());
		} finally {
			// 记录报文解析日志
			if (isLog) {
				formatParam.getLogger().writeFmtLog();
			}
		}
		return buffer;
	}

	/**
	 * 单层XML数据结构构造入口，如果有子格式将构建新的组件实例并递归调用会本函数
	 * 
	 * @param node     XML根节点，
	 * @param parent   数据结构根
	 * @param encoding 上层调用传递的编码集信息
	 * @param logger   日志对象
	 * @throws BaseException 组包过程中产生系统异常
	 */
	protected void buildElement(Element node, CompSDO parent, String encoding, FormatParam formatParam) {
		Format format = formatParam.getFormat();
		// 搜索报文格式对应数据元素定义
		DataElement dataElem = (DataElement) PoolOperate.getResData(PoolOperate.DATAELEM, format.getElemName());

		// 遍历格式项定义
		for (FormatItem item : format.getItemList()) {
			if (item.isItemIgnr() || !StringTool.isNullOrEmpty(item.getConstData())) {
				// 跳过忽略格式项 和常量
				continue;
			}
			try {
				if (item.getItemType() == SystemParameter.FORMAT_ITEMTYPE_ITEM) {
					DataElemItem dataElemItem = dataElem.getItemList().get(item.getElemName());
					// 检查是否需要进行子格式处理(关联子格式配置)
					if (!item.isItemIgnr() && (!StringTool.isNullOrEmpty(item.getSubName())
							|| !StringTool.isNullOrEmpty(item.getSubExpr()))) {
						// modify by cuizhw at 2017/9/4 修改关联子格式生成方法
						String subName = item.getSubName();
						DtaInfo dtaInfo = DtaInfo.getInstance();
						if (StringTool.isNullOrEmpty(subName)) {
							subName = subItemNameDispose(item.getSubExpr(), formatParam.getEpId(), dtaInfo.getIndex());
						}
						byte[] bytes = buildSubItem(subName, item, formatParam);
						FieldSDO field = parent.get(item.getElemName());
						field.set(bytes, dtaInfo.getIndex());
					}

					buildSimpleItem(item, dataElemItem, node, encoding, parent, formatParam);
				} else if (item.getItemType() == SystemParameter.FORMAT_ITEMTYPE_FMT) {
					// 子格式项
					buildSubItem(item, node, encoding, parent, formatParam);
				} else if (item.getItemType() == SystemParameter.FORMAT_ITEMTYPE_EXPR) {
					// 函数
					Format subFormat = (Format) PoolOperate.getResData(PoolOperate.FORMAT,
							(String) Expr.calc(item.getSubExpr(), formatParam.getEpId(), formatParam.getGroupId()));
					;
					Format fmt = formatParam.getFormat();
					formatParam.setFormat(subFormat);
					DataElement dataElement = (DataElement) PoolOperate.getResData(PoolOperate.DATAELEM,
							subFormat.getElemName());
					item = (FormatItem) item.objectClone();
					item.setSubName(subFormat.getName());
					item.setSubNodeName(dataElement.getXmlNodeName());
					buildSubItem(item, node, encoding, parent, formatParam);
					formatParam.setFormat(fmt);
				} else {
					// 无法使用表达式类型，因没有标签名
					throw new BaseException(SysErr.E_WRONGCONFIG, formatParam.getFormatName() + "." + item.getSubName(),
							"ItemType", item.getItemType());
				}
				// added by cuizhw at 增加BaseException判断
			} catch (BaseException e) {
				throw e;
			} catch (Throwable e) {
				throw new BaseException(SysErr.E_FMT_BUILDITEMFAILED, e,
						item.getElemName() + "/" + item.getSubNodeName());
			}
		}
	}

	/**
	 * 组织简单报文项，将组织内容累加到XML中
	 * 
	 * @param item     格式项定义
	 * @param node     XML 节点
	 * @param encoding 编码集
	 * @param parent   数据对象父节点
	 */
	protected void buildSimpleItem(FormatItem item, DataElemItem dataElemItem, Element node, String encoding,
			CompSDO parent, FormatParam formatParam) {
		FieldSDO field = parent.getItemList().get(item.getElemName());
		String data = null;

		String epId = formatParam.getEpId();
		int groupId = formatParam.getGroupId();

		// 一般项
		if (field != null && null != field.get(0)) {
			if (!field.isArray()) {// is not array
				data = serialize(field, 0, item, encoding);

				// 将原始打包内容放入数据池
				byte[] tempData;
				try {
					tempData = data.getBytes(encoding);
					EPOper.put(epId, SysDef.GDTA_FORMAT + groupId + SysDef.ITEMDATA + "[0]", tempData);
					EPOper.put(epId, SysDef.GDTA_FORMAT + groupId + SysDef.ITEMDTA_LENGTH + "[0]", tempData.length);
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					throw new BaseException(SysErr.E_FMT_BUILD_ITEM_VALUE, e, item.getElemName());
				}
				if (item.isBuildNullTag() || !StringTool.isNullOrEmpty(data)
						|| dataElemItem.getNodeType() == SystemParameter.ELEM_NODETYPE_ATT) {
					buildSimpleItemSubArray(data, item, formatParam, field, dataElemItem, node, encoding, 0, parent);
				}
			} else {// is array
				int index = 0;
				// 数据字典为数组时，在for循环外组array标签
				Element subNode = null;
				if (StringTool.isNullOrEmpty(formatParam.getNameSpaceNS())) {
					subNode = new Element(ARRAYXMLNODE, formatParam.getNameSpace());
				} else {
					subNode = new Element(ARRAYXMLNODE);
				}

				for (Object obj : field.get()) {
					if (obj != null) {
						data = serialize(field, index, item, encoding);

						// 将原始打包内容放入数据池
						byte[] tempData;
						try {
							tempData = data.getBytes(encoding);
							EPOper.put(epId, SysDef.GDTA_FORMAT + groupId + SysDef.ITEMDATA + "[0]", tempData);
							EPOper.put(epId, SysDef.GDTA_FORMAT + groupId + SysDef.ITEMDTA_LENGTH + "[0]",
									tempData.length);
						} catch (UnsupportedEncodingException e) {
							throw new BaseException(SysErr.E_FMT_BUILD_ITEM_VALUE, e, item.getElemName());
						}
						if (!StringTool.isNullOrEmpty(data)) {// 数组是否组空标签应该判断array层，所以这层不用判断是否组空标签
							buildSimpleItemSubArray(data, item, formatParam, field, dataElemItem, subNode, encoding,
									index, parent);
						}
					}
					index++;
				}
				// 为subNode给属性,为数组时，name值在array节点上
				subNode.setAttribute(LENGTHATTRIBUTE, String.valueOf(index));
				if (StringTool.isNullOrEmpty(item.getTagName())) {
					subNode.setAttribute(NAMEATTRIBUTE, item.getElemName());
				} else {
					subNode.setAttribute(NAMEATTRIBUTE, item.getTagName());
				}
				if (item.isBuildNullTag() || subNode.getChildren().size() > 0) {
					node.addContent(subNode);
				}
			}
		} else {// field == null || field.get(0) == null
			if (item.isBuildNullTag() || (!item.isBuildNullTag() && !StringTool.isNullOrEmpty(data))) {
				if (dataElemItem.isArray()) {// 为数组，组空标签到array层
					Element subNode = null;
					if (StringTool.isNullOrEmpty(formatParam.getNameSpaceNS())) {
						subNode = new Element(ARRAYXMLNODE, formatParam.getNameSpace());
					} else {
						subNode = new Element(ARRAYXMLNODE);
					}
					subNode.setAttribute(LENGTHATTRIBUTE, String.valueOf("0"));
					if (StringTool.isNullOrEmpty(item.getTagName())) {
						subNode.setAttribute(NAMEATTRIBUTE, item.getElemName());
					} else {
						subNode.setAttribute(NAMEATTRIBUTE, item.getTagName());
					}
					node.addContent(subNode);
				} else {
					buildSimpleItemSubArray(data, item, formatParam, field, dataElemItem, node, encoding, 0, parent);
				}
			}
		}
	}

	private void buildSimpleItemSubArray(String data, FormatItem item, FormatParam formatParam, FieldSDO field,
			DataElemItem dataElemItem, Element node, String encoding, int index, CompSDO parent) {
		if (!StringTool.isNullOrEmpty(item.getItemBuildExpr())) {
			// 执行组织格式项表达式, 组织值由表达式返回结果决定
			data = buildItemDispose(item.getItemBuildExpr(), formatParam);
		}
		if (StringTool.isNullOrEmpty(data)) {
			data = "";// 如果属性值为null，使用setAttribute方法会报错，为data赋值为空字符串
		}
		if (SystemParameter.ELEM_NODETYPE_ATT == dataElemItem.getNodeType()) {
			// 属性
			if (StringTool.isNullOrEmpty(item.getTagName())) {
				node.setAttribute(item.getElemName(), data);
			} else {
				node.setAttribute(item.getTagName(), data);
			}
		} else if (SystemParameter.ELEM_NODETYPE_NODE == dataElemItem.getNodeType()) {
			Element subNode = null;
			if (StringTool.isNullOrEmpty(formatParam.getNameSpaceNS())) {
				subNode = new Element(DATADICTXMLNODE, formatParam.getNameSpace());
			} else {
				subNode = new Element(DATADICTXMLNODE);
			}
			if (dataElemItem.isArray()) {
				// 数据字典为数组时，name属性不给值
				subNode.setAttribute(NAMEATTRIBUTE, NULLDATA);
			} else {
				if (StringTool.isNullOrEmpty(item.getTagName())) {
					subNode.setAttribute(NAMEATTRIBUTE, item.getElemName());
				} else {
					subNode.setAttribute(NAMEATTRIBUTE, item.getTagName());
				}
			}
			// modify by cuizhw at 2017/08/04 增加cdata处理
			// if(item.isCdataFlag()){
			// subNode.addContent(new CDATA(data));
			// }else{
			// 数据字典为节点的值直接作为node的value属性值，所以不考虑cdata
			subNode.setAttribute(VALUEATTRIBUTE, data);
			// subNode.setText(data);
			// }
			node.addContent(subNode);

		}
		// added by cuizhw at 2015/05/03 增加值判断是否为空
		if (null != field && null == data) {
			formatParam.getLogger().itemFmtLog(item.getElemName(), item.getItemDesc(), 0,
					field.getDataElemItem().getDataDict().getDataType(), null, 0, data,
					field.getDataElemItem().getDataDict());
		} else if (null != field && null != data) {
			formatParam.getLogger().itemFmtLog(item.getElemName(), item.getItemDesc(), index,
					field.getDataElemItem().getDataDict().getDataType(), field.get(index), data.length(), data,
					field.getDataElemItem().getDataDict());
		}
	}

	protected Element buildNullLabel(FieldSDO field, String elemLabel, FormatParam formatParam, FormatItem item) {
		Element subNode = null;
		if (field.isArray()) {// 数组组空到array层
			if (StringTool.isNullOrEmpty(formatParam.getNameSpaceNS())) {
				subNode = new Element(ARRAYXMLNODE, formatParam.getNameSpace());
			} else {
				subNode = new Element(ARRAYXMLNODE);
			}
			subNode.setAttribute(LENGTHATTRIBUTE, "0");
			if (StringTool.isNullOrEmpty(item.getTagName())) {// 判断是否使用TagName
				subNode.setAttribute(NAMEATTRIBUTE, item.getSubNodeName());
			} else {
				subNode.setAttribute(NAMEATTRIBUTE, item.getTagName());
			}
		} else {
			if (StringTool.isNullOrEmpty(formatParam.getNameSpaceNS())) {
				subNode = new Element(elemLabel, formatParam.getNameSpace());
			} else {
				subNode = new Element(elemLabel);
			}
			if (StringTool.isNullOrEmpty(item.getTagName())) {// 判断是否使用TagName
				subNode.setAttribute(NAMEATTRIBUTE, item.getSubNodeName());
			} else {
				subNode.setAttribute(NAMEATTRIBUTE, item.getTagName());
			}
		}
		return subNode;
	}

	/**
	 * 执行子格式项组包过程
	 * 
	 * @param item     格式项定义
	 * @param node     XML 节点
	 * @param encoding 编码集
	 * @param parent   父级数据对象
	 * @throws BaseException 组包过程中产生系统异常
	 */
	protected void buildSubItem(FormatItem item, Element node, String encoding, CompSDO parent,
			FormatParam formatParam) {
		// 决定子格式名，固定子格式名或表达式子格式名二选一
		String subFormatName = item.getSubName();
		String epId = formatParam.getEpId();
		int groupId = formatParam.getGroupId();
		if (StringTool.isNullOrEmpty(subFormatName)) {
			// 尝试执行子格式表达式获得子格式名
			subFormatName = subItemNameDispose(item.getSubExpr(), epId, groupId);
		}
		// 检测子格式定义
		if (StringTool.isNullOrEmpty(subFormatName)) {
			throw new BaseException(SysErr.E_WRONGCONFIG, formatParam.getFormatName(), "SubName", "null");
		}
		formatParam.setPareFormatItem(item);
		IFormat subFormat = formatParam.getFormatRegister().getFormat(formatParam);

		FieldSDO field = null;
		ArrayList<CompSDO> subCompSDOArray = null;
		String subNodeName;
		if (!StringTool.isNullOrEmpty(item.getSubNodeName())) {
			field = parent.get(item.getSubNodeName());
			Format fmt = (Format) PoolOperate.getResData(PoolOperate.FORMAT, item.getSubName());
			DataElement dataElement = (DataElement) PoolOperate.getResData(PoolOperate.DATAELEM, fmt.getElemName());
			subNodeName = dataElement.getXmlNodeName();
			// ??是否需要判断子格式元素名关联的资源和子格式数据元素资源一致
		} else {
			// 不映射的子格式
			Format subFormatS = (Format) PoolOperate.getResData(PoolOperate.FORMAT, subFormatName);
			// 不映射的子格式
			subCompSDOArray = EPOper.getCompArray(epId, subFormatS.getElemName());
			// 搜索报文格式对应数据元素定义
			DataElement subRootElem = (DataElement) PoolOperate.getResData(PoolOperate.DATAELEM,
					subFormatS.getElemName());
			subNodeName = subRootElem.getXmlNodeName();
		}

		// 执行子格式记录数表达式取得定义记录数
		int subIndex = 0;// 子格式记录坐标
		int expectSize = -1;// 子格式预期记录数
		if (!StringTool.isNullOrEmpty(item.getRecNum())) {
			// 定义了记录数绑定元素名，尝试从上层结构中取出该元素的值
			FieldSDO rowNumField = parent.getItemList().get(item.getRecNum());
			if (rowNumField == null || rowNumField.isArray()
					|| rowNumField.getDataElemItem().getItemType() != SystemParameter.ELEM_ITEMTYPE_DATADICT
					|| (rowNumField.getDataElemItem().getDataDict().getDataType() != SystemParameter.SHORT
							&& rowNumField.getDataElemItem().getDataDict().getDataType() != SystemParameter.INT)) {
				// 定义的记录数元素不存在或是数组类型或是非数据字典元素或数据类型不是(short|int)，判定为定义错误
				throw new BaseException(SysErr.E_WRONGCONFIG, formatParam.getFormatName() + "." + item.getSubName(),
						"RecNum", item.getRecNum());
			}
			if (rowNumField.get().isEmpty()) {
				// 定义了记录数元素但在实际的数据对象中没有值，判定为定义错误
				throw new BaseException(SysErr.E_WRONGCONFIG, formatParam.getFormatName() + "." + item.getSubName(),
						"RecNum", item.getRecNum());
			}
			if (rowNumField.getDataElemItem().getDataDict().getDataType() == SystemParameter.SHORT) {
				expectSize = (int) ((Short) rowNumField.get().get(0));
			} else {
				expectSize = (int) ((Integer) rowNumField.get().get(0));
			}
			if (expectSize < 0) {
				// 定义了记录数，但值非法，判定为定义异常
				throw new BaseException(SysErr.E_WRONGCONFIG, formatParam.getFormatName() + "." + item.getSubName(),
						"RecNum", expectSize);
			}
		} else {
			if (null != subCompSDOArray) {
				expectSize = subCompSDOArray.size();
			} else {
				// 没有记录数信息，按实际存储数据条数处理
				if (field != null && field.get() != null) {
					expectSize = field.get().size();
				}
			}
		}
		// 数据对象标签
		if (null != subCompSDOArray) {// 函数报文
			// 不映射的子格式
			if (expectSize > subCompSDOArray.size()) {
				// 要求长度又大于实际数据长度，属于配置错误
				throw new BaseException(SysErr.E_WRONGCONFIG, formatParam.getFormatName() + "." + item.getSubName(),
						"RecNum", expectSize);
			}
			int num = 0;// 计数
			// 数据对象为数组创建array节点
			Element arrayNode = null;
			if (field != null && field.isArray()) {
				if (StringTool.isNullOrEmpty(formatParam.getNameSpaceNS())) {
					arrayNode = new Element(ARRAYXMLNODE, formatParam.getNameSpace());
				} else {
					arrayNode = new Element(ARRAYXMLNODE);
				}
			}
			for (; subIndex < expectSize; subIndex++) {
				// 打印子格式项日志
				formatParam.getLogger().inSub(subFormatName, subIndex);

				Element subNode = null;
				if (field != null && field.isArray()) {// 数组name属性组空字符串
					if (StringTool.isNullOrEmpty(formatParam.getNameSpaceNS())) {
						subNode = new Element(DATAOBJECTXMLNODE, formatParam.getNameSpace());
					} else {
						subNode = new Element(DATAOBJECTXMLNODE);
					}
					subNode.setAttribute(NAMEATTRIBUTE, NULLDATA);
				} else {
					if (StringTool.isNullOrEmpty(formatParam.getNameSpaceNS())) {
						subNode = new Element(DATAOBJECTXMLNODE, formatParam.getNameSpace());
					} else {
						subNode = new Element(DATAOBJECTXMLNODE);
					}
					// 非数组正常组name属性值
					if (StringTool.isNullOrEmpty(item.getTagName())) {// 判断是否使用tagName
						subNode.setAttribute(NAMEATTRIBUTE, item.getSubNodeName());
					} else {
						subNode.setAttribute(NAMEATTRIBUTE, item.getTagName());
					}
				}
				((XMLMessageTFormat4LF) subFormat).buildElement(subNode, subCompSDOArray.get(subIndex), encoding,
						formatParam);
				// subNode节点本身具有一个name属性，因此!subNode.getAttributes().isEmpty()不能判断是否有数据字典
				if (field != null && field.isArray()) {// 数组组到array节点下
					// 数组无数据字典值时只组到array节点
					if ((subNode.getAttributes().size() - 1 > 0) || !subNode.getChildren().isEmpty()) {
						num++;
						if (arrayNode != null) {
							arrayNode.addContent(subNode);
						}
					}
				} else {
					if (item.isBuildNullTag() || (subNode.getAttributes().size() - 1 > 0)
							|| !subNode.getChildren().isEmpty()) {
						node.addContent(subNode);
					}
				}
				formatParam.getLogger().outSub();
			}
			if (field != null && field.isArray()) {
				// 为array节点添加属性
				if(arrayNode !=null ) {
					arrayNode.setAttribute(LENGTHATTRIBUTE, String.valueOf(num));
					if (StringTool.isNullOrEmpty(item.getTagName())) {// 判断是否使用tagName
						arrayNode.setAttribute(NAMEATTRIBUTE, item.getSubNodeName());
					} else {
						arrayNode.setAttribute(NAMEATTRIBUTE, item.getTagName());
					}
				}
				// 判断是否组空标签
				// 属性在数据对象标签节点上，因此array节点用属性无法判断
				if (item.isBuildNullTag() || !arrayNode.getChildren().isEmpty()) {
					node.addContent(arrayNode);
				}
			}
		} else {
			// 检查预期记录数合法性
			if (field != null && !field.isArray() && expectSize > 1) {
				// 数据元素为非数组，而要求长度又大于1，属于配置错误
				throw new BaseException(SysErr.E_WRONGCONFIG, formatParam.getFormatName() + "." + item.getSubName(),
						"RecNum", expectSize);
			} else if (field != null && field.isArray() && expectSize > field.size()) {
				// 数据元素为非数组，而要求长度又大于实际数据长度，属于配置错误
				throw new BaseException(SysErr.E_WRONGCONFIG, formatParam.getFormatName() + "." + item.getSubName(),
						"RecNum", expectSize);
			}
			if (expectSize == 0) {
				// 打印子格式项日志
				formatParam.getLogger().inSub(subFormatName, subIndex);

				Element subNode = buildNullLabel(field, DATAOBJECTXMLNODE, formatParam, item);

				if ((!item.isNotNull()) && ((field == null) || (field.get().size() == 0)))
					throw new BaseException(SysErr.E_FMT_ITEM_NOTFIND, new Object[] { item.getSubNodeName() });
				if ((field == null) || (field.get().size() == 0) || field.get().get(subIndex) == null) {
					// modify by wangchen at 2018/08/17 增加空值是否组空标签判断
					if (item.isBuildNullTag()) {
						node.addContent(subNode);
					}
				}

				formatParam.getLogger().outSub();
			} else {
				int num = 0;// 计数
				// 数据对象为数组创建array节点
				Element arrayNode = null;
				if (field != null && field.isArray()) {
					if (StringTool.isNullOrEmpty(formatParam.getNameSpaceNS())) {
						arrayNode = new Element(ARRAYXMLNODE, formatParam.getNameSpace());
					} else {
						arrayNode = new Element(ARRAYXMLNODE);
					}
				}
				for (; subIndex < expectSize; subIndex++) {
					// 打印子格式项日志
					formatParam.getLogger().inSub(subFormatName, subIndex);
					Element subNode = null;
					if (field != null && field.isArray()) {// 数组name属性组空字符串
						if (StringTool.isNullOrEmpty(formatParam.getNameSpaceNS())) {
							subNode = new Element(DATAOBJECTXMLNODE, formatParam.getNameSpace());
						} else {
							subNode = new Element(DATAOBJECTXMLNODE);
						}
						if (subNode != null) {
							subNode.setAttribute(NAMEATTRIBUTE, NULLDATA);
						}
					} else {
						if (StringTool.isNullOrEmpty(formatParam.getNameSpaceNS())) {
							subNode = new Element(DATAOBJECTXMLNODE, formatParam.getNameSpace());
						} else {
							subNode = new Element(DATAOBJECTXMLNODE);
						}
						// 非数组正常组name属性值
						if (StringTool.isNullOrEmpty(item.getTagName())) {// 判断是否使用tagName
							if (subNode != null) {
								subNode.setAttribute(NAMEATTRIBUTE, item.getSubNodeName());
							}
						} else {
							if (subNode != null) {
								subNode.setAttribute(NAMEATTRIBUTE, item.getTagName());
							}
						}
					}
					Format fmt = formatParam.getFormat();
					Format subFmt = (Format) PoolOperate.getResData(PoolOperate.FORMAT, item.getSubName());
					formatParam.setFormat(subFmt);
					formatParam.setFormatName(subFmt.getName());
					// modify by cuizhw at 2017/12/27 修改记录值为空抛出异常的条件
					if ((!item.isNotNull()) && ((field == null) || (field.get().size() == 0)))
						throw new BaseException(SysErr.E_FMT_ITEM_NOTFIND, new Object[] { item.getSubNodeName() });

					// if ((field == null) || (field.get().size() == 0) ||
					// field.get().get(subIndex) == null) {
					// //modify by wangchen at 2018/08/17 增加空值是否组空标签判断
					// if (item.isBuildNullTag() && !field.isArray()) {
					// node.addContent(subNode);
					// }
					// subIndex++;
					// continue;
					// }
					((XMLMessageTFormat4LF) subFormat).buildElement(subNode, (CompSDO) field.get().get(subIndex),
							encoding, formatParam);
					formatParam.setFormat(fmt);
					formatParam.setFormatName(fmt.getName());
					// subNode节点本身具有一个name属性，因此!subNode.getAttributes().isEmpty()不能判断是否有数据字典
					if (field != null && field.isArray()) {// 数组组到array节点下
						// 数组无数据对象值时只组到array节点
						if ((subNode.getAttributes().size() - 1 > 0) || !subNode.getChildren().isEmpty()) {
							num++;
							if (arrayNode != null) {
								arrayNode.addContent(subNode);
							}
						}
					} else {
						if (item.isBuildNullTag() || (subNode.getAttributes().size() - 1 > 0)
								|| !subNode.getChildren().isEmpty()) {
							node.addContent(subNode);
						}
					}
					formatParam.getLogger().outSub();
				}
				if (field != null && field.isArray()) {
					// 为array节点添加属性
					arrayNode.setAttribute(LENGTHATTRIBUTE, String.valueOf(num));
					if (StringTool.isNullOrEmpty(item.getTagName())) {// 判断是否使用tagName
						arrayNode.setAttribute(NAMEATTRIBUTE, item.getSubNodeName());
					} else {
						arrayNode.setAttribute(NAMEATTRIBUTE, item.getTagName());
					}
					// 判断是否组空标签 //用属性无法判断
					if (item.isBuildNullTag() || !arrayNode.getChildren().isEmpty()) {
						node.addContent(arrayNode);
					}
				}

			}
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.IFormat#checkFormat(com.adtec.starring.struct.
	 * dta.DTA, com.adtec.starring.struct.format.Format)
	 */
	public boolean checkFormat(FormatParam formatParam) {
		// TODO Auto-generated method stub
		if (formatParam.getFormat().getFmtType() != SystemParameter.FORMAT_FMTTYPE_XML) {
			return false;
		}
		return true;
	}

	/**
	 * 解析前表达式处理函数
	 * 
	 * @param expr 表达式
	 * @return 表达式处理结果，如果非空则使用此字节缓冲进行后续解析处理，空<code>null</code>表示没有有效的表达式处理
	 * @throws BaseException 表达式处理过程中产生系统异常
	 */
	protected byte[] parseBeforeDispose(String expr, FormatParam formatParam) throws BaseException {
		byte[] buffer = null;
		String epId = formatParam.getEpId();
		int groupId = formatParam.getGroupId();
		try {
			if (!StringTool.isNullOrEmpty(expr)) {
				Expr.calc(expr, epId, groupId);

				byte[] bytes = (byte[]) EPOper.get(epId, SysDef.GDTA_FORMAT + groupId + SysDef.ITEMDATA);
				if (null != bytes) {
					buffer = bytes;
				} else {
					throw new Exception("解析处理表达式执行后，__GDTA_FORMAT.__ITEMDATA为空");
				}
			}
		} catch (BaseException e) {
			throw e;
		} catch (Throwable e) {
			throw new BaseException(SysErr.E_FMT_PARSE_BEFORE_ERR, e, expr);
		}

		return buffer;
	}

	/**
	 * 执行报文组织后处理表达式
	 * 
	 * @param expr 表达式
	 * @return 表达式处理后缓冲
	 * @throws BaseException 表达式处理过程中产生系统异常
	 */
	private byte[] buildAfterDispose(String expr, FormatParam formatParam) throws BaseException {
		byte[] buffer = null;
		String epId = formatParam.getEpId();
		int groupId = formatParam.getGroupId();
		try {
			if (!StringTool.isNullOrEmpty(expr)) {
				Expr.calc(expr, epId, groupId);

				byte[] bytes = (byte[]) EPOper.get(epId, SysDef.GDTA_FORMAT + groupId + SysDef.ITEMDATA);
				if (null != bytes) {
					buffer = bytes;
				} else {
					throw new Exception("组织处理表达式执行后，__GDTA_FORMAT.__ITEMDATA为空");
				}
			}
		} catch (BaseException e) {
			throw e;
		} catch (Throwable e) {
			throw new BaseException(SysErr.E_FMT_PARSE_BEFORE_ERR, e, expr);
		}

		return buffer;
	}

	/**
	 * 执行格式项解析处理表达式，允许表达式执行修改待解析格式项数据
	 * 
	 * @param expr 处理表达式
	 * @return 格式项表达式执行处理后的__GDTA_FORMAT.__ITEMDATA
	 */
	private IBuffer parseItemDispose(String expr, FormatParam formatParam) {
		String epId = formatParam.getEpId();
		int groupId = formatParam.getGroupId();
		IBuffer buffer = null;
		try {
			byte[] bytes = (byte[]) Expr.calc(expr, epId, groupId);

			/*
			 * byte[] bytes = (byte[]) EPOper.get(epId, SysDef.GDTA_FORMAT + groupId +
			 * SysDef.ITEMDATA);
			 */

			if (null != bytes) {
				buffer = new ReadonlyByteBuffer(bytes);
			}
		} catch (BaseException e) {
			throw e;
		} catch (Throwable e) {
			throw new BaseException(SysErr.E_FMT_PARSE_BEFORE_ERR, e, expr);
		}

		return buffer;
	}

	/**
	 * 执行格式项组织后处理表达式
	 * 
	 * @param expr 表达式
	 * @return 表达式处理结果缓冲,如果没有有效的表达式则返回空<code>null</code>
	 * @throws BaseException 组包过程中产生系统异常
	 */
	private String buildItemDispose(String expr, FormatParam formatParam) {
		String epId = formatParam.getEpId();
		int groupId = formatParam.getGroupId();
		String value = null;
		value = (String) Expr.calc(expr, epId, groupId);
		return value;

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.support.AbstractBufferFormat#beforeParse(com.
	 * adtec.starring.buffer.IBuffer)
	 */
	@Override
	protected boolean beforeParse(IBuffer inBuffer, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub
		return false;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.support.AbstractBufferFormat#afterParse(com.
	 * adtec.starring.buffer.IBuffer, com.adtec.starring.datapool.CompSDO)
	 */
	@Override
	protected void afterParse(IBuffer inBuffer, CompSDO root, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.support.AbstractBufferFormat#beforeParseItem(
	 * com.adtec.starring.buffer.IBuffer)
	 */
	@Override
	protected ItemInfo beforeParseItem(IBuffer inBuffer, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub
		return null;
	}

	public int IOFParseFmt(IBuffer inBuffer, String encoding, FieldSDO parent, FmtLog logger, FormatParam param)
			throws BaseException {
		byte[] bb = inBuffer.getAllData();
		// parent.set(bb);

		Format format = param.getFormat();
		String sdoName = format.getElemName();
		int num = IOFParseFmt(bb, 0, bb.length, logger, param);
		CompSDO compSDO = EPOper.getCompSDO(param.getEpId(), sdoName);
		parent.set(compSDO);
		return num;

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.adtec.starring.format.support.AbstractBufferFormat#afterParseItem(com
	 * .adtec.starring.buffer.IBuffer)
	 */
	@Override
	protected boolean afterParseItem(IBuffer inBuffer, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub
		return false;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.adtec.starring.format.support.AbstractBufferFormat#beforeParseSubFmt(
	 * com.adtec.starring.struct.format.FormatItem,
	 * com.adtec.starring.format.IBufferFormat,
	 * com.adtec.starring.struct.dataelem.DataElemItem,
	 * com.adtec.starring.buffer.IBuffer, int)
	 */
	@Override
	protected IBuffer beforeParseSubFmt(FormatItem item, IBufferFormat subFormat, DataElemItem elemItem,
			IBuffer inBuffer, int expectSize) throws BaseException {
		// TODO Auto-generated method stub
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.support.AbstractBufferFormat#afterParseSubFmt(
	 * com.adtec.starring.struct.format.FormatItem,
	 * com.adtec.starring.struct.dataelem.DataElemItem,
	 * com.adtec.starring.buffer.IBuffer)
	 */
	@Override
	protected void afterParseSubFmt(FormatItem item, DataElemItem elemItem, IBuffer inBuffer) throws BaseException {
		// TODO Auto-generated method stub

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.adtec.starring.format.support.AbstractBufferFormat#beforeParseSubItem
	 * (com.adtec.starring.struct.format.FormatItem,
	 * com.adtec.starring.format.IBufferFormat,
	 * com.adtec.starring.struct.dataelem.DataElemItem,
	 * com.adtec.starring.buffer.IBuffer)
	 */
	@Override
	protected SubInfo beforeParseSubItem(FormatItem item, IBufferFormat subFormat, DataElemItem elemItem,
			IBuffer inBuffer, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.adtec.starring.format.support.AbstractBufferFormat#afterParseSubItem(
	 * com.adtec.starring.struct.format.FormatItem,
	 * com.adtec.starring.format.IBufferFormat,
	 * com.adtec.starring.struct.dataelem.DataElemItem,
	 * com.adtec.starring.buffer.IBuffer)
	 */
	@Override
	protected boolean afterParseSubItem(FormatItem item, IBufferFormat subFormat, DataElemItem elemItem,
			IBuffer inBuffer, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub
		return false;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.support.AbstractBufferFormat#unpack(com.adtec.
	 * starring.struct.format.FormatItem, com.adtec.starring.buffer.IBuffer)
	 */
	@Override
	protected IBuffer unpack(FormatItem item, IBuffer inBuffer, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.adtec.starring.format.support.AbstractBufferFormat#decoding(com.adtec
	 * .starring.struct.format.FormatItem, com.adtec.starring.buffer.IBuffer)
	 */
	@Override
	protected IBuffer decoding(FormatItem item, IBuffer inBuffer) throws BaseException {
		// TODO Auto-generated method stub
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.support.AbstractBufferFormat#beforeBuild(com.
	 * adtec.starring.datapool.CompSDO, com.adtec.starring.buffer.IBuffer)
	 */
	@Override
	protected void beforeBuild(CompSDO root, IBuffer outBuffer, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.support.AbstractBufferFormat#afterBuild(com.
	 * adtec.starring.datapool.CompSDO, com.adtec.starring.buffer.IBuffer)
	 */
	@Override
	protected IBuffer afterBuild(CompSDO root, IBuffer outBuffer, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.support.AbstractBufferFormat#beforeBuildItem(
	 * com.adtec.starring.datapool.CompSDO)
	 */
	@Override
	protected ItemInfo beforeBuildItem(CompSDO root, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.adtec.starring.format.support.AbstractBufferFormat#afterBuildItem(com
	 * .adtec.starring.datapool.CompSDO,
	 * com.adtec.starring.format.support.AbstractBufferFormat.ItemInfo)
	 */
	@Override
	protected boolean afterBuildItem(CompSDO root, ItemInfo info, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub
		return false;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.adtec.starring.format.support.AbstractBufferFormat#beforeBuildSubFmt(
	 * com.adtec.starring.struct.format.FormatItem,
	 * com.adtec.starring.format.IBufferFormat,
	 * com.adtec.starring.datapool.FieldSDO, com.adtec.starring.buffer.IBuffer)
	 */
	@Override
	protected boolean beforeBuildSubFmt(FormatItem item, IBufferFormat subFormat, FieldSDO field, IBuffer outBuffer)
			throws BaseException {
		// TODO Auto-generated method stub
		return false;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.support.AbstractBufferFormat#afterBuildSubFmt(
	 * com.adtec.starring.struct.format.FormatItem,
	 * com.adtec.starring.datapool.FieldSDO, com.adtec.starring.buffer.IBuffer)
	 */
	@Override
	protected void afterBuildSubFmt(FormatItem item, FieldSDO field, IBuffer outBuffer) throws BaseException {
		// TODO Auto-generated method stub

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.support.AbstractBufferFormat#buildSubItem(com.
	 * adtec.starring.struct.format.FormatItem,
	 * com.adtec.starring.format.IBufferFormat,
	 * com.adtec.starring.struct.dataelem.DataElemItem,
	 * com.adtec.starring.datapool.CompSDO, boolean,
	 * com.adtec.starring.buffer.IBuffer, java.lang.String)
	 */
	@Override
	protected void buildSubItem(FormatItem item, IBufferFormat subFormat, DataElemItem elemItem, CompSDO sdo,
			boolean isLast, IBuffer outBuffer, String encoding, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.adtec.starring.format.support.AbstractBufferFormat#encoding(com.adtec
	 * .starring.struct.format.FormatItem, com.adtec.starring.buffer.IBuffer)
	 */
	@Override
	protected IBuffer encoding(FormatItem item, IBuffer outBuffer, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.adtec.starring.format.support.AbstractBufferFormat#pack(com.adtec.
	 * starring.struct.format.FormatItem, com.adtec.starring.buffer.IBuffer)
	 */
	@Override
	protected IBuffer pack(FormatItem item, IBuffer outBuffer, FormatParam formatParam) throws BaseException {
		// TODO Auto-generated method stub
		return null;
	}
}
