package com.example.api;

import org.apache.dubbo.common.utils.ToStringUtils;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

/**
 * @author qihuai.wyq
 * @date 2026/04/03
 */
public class HelloRequest implements Serializable {
	List<Byte> list;
	Map<String, Byte> map;
	String msg;

	public HelloRequest(List<Byte> list, Map<String, Byte> map, String msg) {
		this.list = list;
		this.map = map;
		this.msg = msg;
	}

	public List<Byte> getList() {
		return list;
	}

	public void setList(List<Byte> list) {
		this.list = list;
	}

	public Map<String, Byte> getMap() {
		return map;
	}

	public void setMap(Map<String, Byte> map) {
		this.map = map;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	@Override
	public String toString() {
		return "HelloRequest{" +
				"list=" + ToStringUtils.toString(list) +
				", map=" + ToStringUtils.toString(map) +
				", msg='" + ToStringUtils.toString(msg) + '\'' +
				'}';
	}

	public static HelloRequestBuilder builder() {
		return new HelloRequestBuilder();
	}

	public static class HelloRequestBuilder {
		private String msg;
		private Map<String, Byte> map;
		private List<Byte> list;

		public HelloRequestBuilder msg(String msg) {
			this.msg = msg;
			return this;
		}

		public HelloRequestBuilder mapPut(String msg, Byte b) {
			if (this.map == null) {
				this.map = new HashMap<>();
			}

			this.map.put(msg, b);
			return this;
		}

		public HelloRequestBuilder listAdd(Byte b) {
			if (this.list == null) {
				this.list = new ArrayList<>();
			}

			this.list.add(b);
			return this;
		}

		public HelloRequest build() {
			return new HelloRequest(this.list, this.map, this.msg);
		}
	}
}
