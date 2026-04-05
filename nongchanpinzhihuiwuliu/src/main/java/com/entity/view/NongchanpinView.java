package com.entity.view;

import org.apache.tools.ant.util.DateUtils;
import com.annotation.ColumnInfo;
import com.entity.NongchanpinEntity;
import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
import java.util.Date;
import com.utils.DateUtil;

/**
* 农产品
* 后端返回视图实体辅助类
* （通常后端关联的表或者自定义的字段需要返回使用）
*/
@TableName("nongchanpin")
public class NongchanpinView extends NongchanpinEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	//当前表
	/**
	* 农产品类型的值
	*/
	@ColumnInfo(comment="农产品类型的字典表值",type="varchar(200)")
	private String nongchanpinValue;
	/**
	* 是否上架的值
	*/
	@ColumnInfo(comment="是否上架的字典表值",type="varchar(200)")
	private String shangxiaValue;




	public NongchanpinView() {

	}

	public NongchanpinView(NongchanpinEntity nongchanpinEntity) {
		try {
			BeanUtils.copyProperties(this, nongchanpinEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}



	//当前表的
	/**
	* 获取： 农产品类型的值
	*/
	public String getNongchanpinValue() {
		return nongchanpinValue;
	}
	/**
	* 设置： 农产品类型的值
	*/
	public void setNongchanpinValue(String nongchanpinValue) {
		this.nongchanpinValue = nongchanpinValue;
	}
	//当前表的
	/**
	* 获取： 是否上架的值
	*/
	public String getShangxiaValue() {
		return shangxiaValue;
	}
	/**
	* 设置： 是否上架的值
	*/
	public void setShangxiaValue(String shangxiaValue) {
		this.shangxiaValue = shangxiaValue;
	}




	@Override
	public String toString() {
		return "NongchanpinView{" +
			", nongchanpinValue=" + nongchanpinValue +
			", shangxiaValue=" + shangxiaValue +
			"} " + super.toString();
	}
}
