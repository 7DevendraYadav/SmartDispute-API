package com.cg.smartdispute.controller;


import com.cg.smartdispute.service.DisputeDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/")
@CrossOrigin("*")
public class BaseController {

  @Autowired
  DisputeDetailsService disputeDetailsService;
}
