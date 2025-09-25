package com.bookshop01.address.dao;

import java.util.List;
import java.util.Map;

import org.springframework.dao.DataAccessException;
import org.springframework.web.bind.annotation.RequestParam;

import com.bookshop01.address.vo.AddressVO;

public interface AddressDAO {
	public List<AddressVO> selectAddressByMemberId(String member_id) throws DataAccessException;
	public void insertNewAddress(AddressVO addressVO) throws DataAccessException;
	public int updateAddress(AddressVO addressVO) throws DataAccessException;
}
