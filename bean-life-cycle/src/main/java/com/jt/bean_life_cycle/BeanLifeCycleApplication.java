package com.jt.bean_life_cycle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BeanLifeCycleApplication {

	public static void main(String[] args) {
		System.out.println("main start");

		System.out.println("SpringContainer starts");
		Greet greet = SpringApplication.run(BeanLifeCycleApplication.class, args).getBean(Greet.class);
		System.out.println("SpringContainer fully prepared");

		greet.sayHello();
		System.out.println("main end");
	}

}

/*
 * Bean Life Cycle
 * ---------------
 * Bean Instantiation                    ]
 * Dependency Injection (@Autowired)     ]   At Container starting time
 * Bean Initialization (@PostConstruct)  ]
 * 
 * Bean Usage                            ]   After Container is fully prepared
 * 
 * Bean Destroy (@PreDestroy)            ]   After The Container stops
 */