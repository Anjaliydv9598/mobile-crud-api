package com.Mobile.mobilepm.service;

import com.Mobile.mobilepm.entity.MobileE;
import com.Mobile.mobilepm.repository.MobileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MobileService {

    @Autowired
    MobileRepository mobileRepository;

    public MobileE saveMobile(MobileE mobile){
        return mobileRepository.save(mobile);
    }
}
