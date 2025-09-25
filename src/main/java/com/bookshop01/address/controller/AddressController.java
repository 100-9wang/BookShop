package com.bookshop01.address.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.bookshop01.address.vo.AddressVO;

public interface AddressController {
	public ModelAndView addAddress(AddressVO addressVO, HttpServletRequest request, HttpServletResponse response) throws Exception;	
	public ModelAndView modAddress(@ModelAttribute("address") AddressVO addressVO,
			HttpServletRequest request, HttpServletResponse response) throws Exception;
	public ModelAndView getAddressList(@RequestParam("member_id") String member_id, HttpServletRequest request) throws Exception;
	
}
