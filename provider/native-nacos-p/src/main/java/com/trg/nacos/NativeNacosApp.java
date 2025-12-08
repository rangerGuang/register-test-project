package com.trg.nacos;

import com.alibaba.nacos.api.NacosFactory;
import com.alibaba.nacos.api.exception.NacosException;
import com.alibaba.nacos.api.naming.NamingService;
import com.alibaba.nacos.api.naming.pojo.Instance;

/**
 * Hello world!
 *
 */
public class NativeNacosApp {

    public static void main(String[] args) throws NacosException {
        String path = "classpath:nacos-logback.xml";
        System.setProperty("nacos.logging.config", path);

        NamingService namingService = NacosFactory.createNamingService("26.26.26.1:8848");

        namingService.registerInstance("test-provider", "26.26.26.1", 8080);

        for (Instance instance : namingService.getAllInstances("test-provider")) {
            System.out.println("instance = " + instance);
        }

    }

}
