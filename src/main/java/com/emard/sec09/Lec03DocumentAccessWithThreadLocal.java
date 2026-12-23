package com.emard.sec09;

import com.emard.sec09.controller.DocumentController;
import com.emard.sec09.security.threadlocal.AuthenticationService;
import com.emard.sec09.security.threadlocal.SecurityContextHolder;
import com.emard.util.CommonUtils;

import java.time.Duration;

public class Lec03DocumentAccessWithThreadLocal {
    public static final DocumentController documentController = new DocumentController(SecurityContextHolder::getContext);

    void main(){
        //documentAccessWorkflow(1, "password");
        Thread.ofVirtual().name("admin").start(()->documentAccessWorkflow(1, "password"));
        Thread.ofVirtual().name("editor").start(()->documentAccessWorkflow(2, "password"));

        CommonUtils.sleep(Duration.ofSeconds(1));
    }
    public static void documentAccessWorkflow(Integer userId, String password) {
        AuthenticationService.loginAndExecute(userId, password, ()->{
            documentController.read();
            documentController.edit();
            documentController.delete();

        });
    }
}
