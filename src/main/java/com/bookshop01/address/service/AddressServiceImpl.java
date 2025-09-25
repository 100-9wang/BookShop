package com.bookshop01.address.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bookshop01.address.dao.AddressDAO;
import com.bookshop01.address.vo.AddressVO;

@Service("addressService")
@Transactional(propagation=Propagation.REQUIRED)
public class AddressServiceImpl implements AddressService {

	@Autowired
	private AddressDAO addressDAO;
	
	
	@Override
	public List<AddressVO> getAddressByMemberId(String member_id) throws Exception {
	    List<AddressVO> addressList = addressDAO.selectAddressByMemberId(member_id);
	    return addressList;
	}
	
	@Override
	public void addAddress(AddressVO addressVO) throws Exception{
		addressDAO.insertNewAddress(addressVO);
	}
	
	@Override
	@Transactional
	public int modAddress(AddressVO addressVO) throws Exception {
		return addressDAO.updateAddress(addressVO);		 
	}
}
