package com.example.CircularDependency.simple;

public class B {

    private A a;

   public B(){
        this.a=new A();
    }
    
}
