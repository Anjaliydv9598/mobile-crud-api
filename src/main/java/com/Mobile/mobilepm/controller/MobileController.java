package com.Mobile.mobilepm.controller;

import com.Mobile.mobilepm.entity.MobileE;
import com.Mobile.mobilepm.service.MobileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MobileController {
   @Autowired
    MobileService mobileService;

   @PostMapping("/api/mobile")
    public MobileE saveMobile(@RequestBody MobileE mobile){
       return mobileService.saveMobile(mobile);
   }
}
