package com.inspirecamp7.myspringboot4lab.runner;

import com.inspirecamp7.myspringboot4lab.config.MyEnvironment;
import com.inspirecamp7.myspringboot4lab.properties.MyPropProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MyPropRunner implements ApplicationRunner {

    @Value("${myprop.username}")
    String myPropName;

    @Value("${myprop.port}")
    int myPropPort;

    @Autowired
    MyPropProperties properties;

    @Autowired
    MyEnvironment environment;

    Logger logger = LoggerFactory.getLogger(MyPropRunner.class);

    @Override
    public void run(ApplicationArguments args) throws Exception {
        logger.debug("현재 MODE {}" , environment);
        logger.debug("환경변수 myprop.username : {}" , myPropName);
        logger.debug("환경변수 myprop.port : {}" , myPropPort);

        logger.info("로거 MyPropProperties getUserName : {}" , properties.getUsername());
        logger.info("로거 MyPropProperties getPort : {}" , properties.getPort());

    }
}
