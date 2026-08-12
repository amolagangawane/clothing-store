package com.clothing.store.service;

import org.springframework.stereotype.Service;

@Service("First")
public class First implements TestQualifier{
    @Override
    public void show() {
        System.out.println("first class ");
    }
}
