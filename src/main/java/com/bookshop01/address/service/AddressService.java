package com.bookshop01.address.service;

import java.util.List;
import java.util.Map;

import com.bookshop01.address.vo.AddressVO;

public interface AddressService {

	public List<AddressVO> getAddressByMemberId(String member_id) throws Exception;
	public void addAddress(AddressVO addressVO) throws Exception;
	public int modAddress(AddressVO addressVO) throws Exception;
}
