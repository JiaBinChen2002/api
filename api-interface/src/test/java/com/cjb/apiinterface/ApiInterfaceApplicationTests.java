package com.cjb.apiinterface;

import com.cjb.apiclientsdk.client.BinApiClient;
import com.cjb.apiclientsdk.model.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
class ApiInterfaceApplicationTests {

    @Resource
    private BinApiClient binApiClient;

    @Test
    void contextLoads() {
        String res = binApiClient.getNameByGet("cccc");

        String res2 = binApiClient.getNameByPost("chen");
        System.out.println(res2);

        User user = new User();
        user.setUserAccount("jia");
        String userNameByPost = binApiClient.getUserNameByPost(user);
    }
}
