package com.bookshop01.address.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.bookshop01.address.vo.AddressVO;

@Repository("addressDAO")
public class AddressDAOImpl implements AddressDAO {

	@Autowired
	private SqlSession sqlSession;
	
    @Override
    public List<AddressVO> selectAddressByMemberId(String member_id) {
    	List<AddressVO> addressList = sqlSession.selectList("mapper.address.selectAddressByMemberId", member_id);
        return addressList;     		
    }
	
	@Override
	public void insertNewAddress(AddressVO addressVO) throws DataAccessException {
		sqlSession.insert("mapper.address.insertNewAddress", addressVO);
	}
	
	@Override
	public int updateAddress(AddressVO addressVO) throws DataAccessException {
		return sqlSession.update("mapper.address.updateAddressByAddressId", addressVO);
	}
}
