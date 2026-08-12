package com.clothing.store.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("Second")
@Primary
public class Second implements TestQualifier{
    @Override
    public void show() {
        System.out.println("second class ");
    }
}
