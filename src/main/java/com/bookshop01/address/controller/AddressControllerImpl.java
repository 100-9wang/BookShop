package com.bookshop01.address.controller;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.bookshop01.address.service.AddressService;
import com.bookshop01.address.vo.AddressVO;
import com.bookshop01.common.base.BaseController;
import com.bookshop01.member.vo.MemberVO;

@Controller("addressController")
@RequestMapping(value="/address")
public class AddressControllerImpl extends BaseController implements AddressController {

	@Autowired
	private AddressService addressService;
	
	@Autowired
	private AddressVO addressVO;
	
	
	@Override
	@RequestMapping(value = "/addressList.do", method = RequestMethod.GET)
	public ModelAndView getAddressList(@RequestParam("member_id") String member_id, HttpServletRequest request) throws Exception {
	    List<AddressVO> addressList = addressService.getAddressByMemberId(member_id);
	    HttpSession session = request.getSession();
	    session.setAttribute("addressList", addressList);
	    ModelAndView mav = new ModelAndView("redirect:/mypage/myAddresses.do");
	    return mav;
	}
	
	@Override
	@RequestMapping(value="/addAddress.do", method = RequestMethod.POST)
	public ModelAndView addAddress(AddressVO addressVO, HttpServletRequest request, HttpServletResponse response) throws Exception {
		HttpSession session = request.getSession();
		String member_id = (String) session.getAttribute("member_id");
		addressVO.setMember_id(member_id);
		addressService.addAddress(addressVO);
	    ModelAndView mav = new ModelAndView("redirect:/main/main.do");
	    return mav;
	}
	
	@Override
	@RequestMapping(value = "/modAddress.do", method = RequestMethod.GET)
	public ModelAndView modAddress(@ModelAttribute("address") AddressVO addressVO,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		HttpSession session = request.getSession();
		String member_id = (String) session.getAttribute("member_id");
        addressVO.setMember_id(member_id);
        addressService.modAddress(addressVO);	    
	    ModelAndView mav = new ModelAndView("redirect:/mypage/myAddresses.do");
	    mav.addObject("address", addressVO);
	    return mav;
	}
}
