package com.example.it.controller;

import com.example.it.entity.JobPosition;
import com.example.it.repository.JobPositionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitController implements CommandLineRunner {

    @Autowired
    private JobPositionRepository jobPositionRepository;

    @Override
    public void run(String... args) throws Exception {
        // 检查数据库是否已有数据
        if (jobPositionRepository.count() > 0) {
            System.out.println("数据库已有数据，跳过初始化");
            return;
        }

        System.out.println("开始初始化测试数据...");

        // 初始化数据
        JobPosition job1 = new JobPosition();
        job1.setCompanyName("腾讯科技");
        job1.setPositionName("Java后端开发工程师");
        job1.setSalary("15k-25k");
        job1.setRequirements("1. 本科及以上学历，计算机相关专业\n2. 熟练掌握Java、Spring Boot、MyBatis等框架\n3. 熟悉MySQL、Redis等数据库\n4. 有良好的编码习惯和团队协作能力");
        jobPositionRepository.save(job1);

        JobPosition job2 = new JobPosition();
        job2.setCompanyName("阿里巴巴");
        job2.setPositionName("前端开发工程师");
        job2.setSalary("18k-30k");
        job2.setRequirements("1. 精通HTML5、CSS3、JavaScript\n2. 熟练使用Vue.js或React框架\n3. 了解前端工程化和性能优化\n4. 有移动端开发经验优先");
        jobPositionRepository.save(job2);

        JobPosition job3 = new JobPosition();
        job3.setCompanyName("字节跳动");
        job3.setPositionName("算法工程师");
        job3.setSalary("20k-35k");
        job3.setRequirements("1. 硕士及以上学历，计算机、数学等相关专业\n2. 扎实的算法和数据结构基础\n3. 熟悉机器学习、深度学习算法\n4. 有Python、C++编程经验");
        jobPositionRepository.save(job3);

        JobPosition job4 = new JobPosition();
        job4.setCompanyName("华为技术");
        job4.setPositionName("测试开发工程师");
        job4.setSalary("12k-20k");
        job4.setRequirements("1. 本科及以上学历\n2. 熟悉软件测试理论和方法\n3. 掌握自动化测试工具和框架\n4. 有编程能力，熟悉Java或Python");
        jobPositionRepository.save(job4);

        JobPosition job5 = new JobPosition();
        job5.setCompanyName("美团");
        job5.setPositionName("大数据开发工程师");
        job5.setSalary("16k-28k");
        job5.setRequirements("1. 熟悉Hadoop、Spark等大数据技术\n2. 掌握Java、Scala等编程语言\n3. 熟悉Hive、HBase、Kafka等组件\n4. 有数据仓库建设经验优先");
        jobPositionRepository.save(job5);

        JobPosition job6 = new JobPosition();
        job6.setCompanyName("百度");
        job6.setPositionName("运维开发工程师");
        job6.setSalary("14k-22k");
        job6.setRequirements("1. 熟悉Linux系统管理和Shell编程\n2. 掌握Docker、Kubernetes等容器技术\n3. 了解CI/CD流程和自动化运维\n4. 有Python或Go开发经验");
        jobPositionRepository.save(job6);

        JobPosition job7 = new JobPosition();
        job7.setCompanyName("京东");
        job7.setPositionName("Android开发工程师");
        job7.setSalary("13k-23k");
        job7.setRequirements("1. 精通Java/Kotlin语言\n2. 熟悉Android SDK和常用框架\n3. 有完整的App开发经验\n4. 了解性能优化和内存管理");
        jobPositionRepository.save(job7);

        JobPosition job8 = new JobPosition();
        job8.setCompanyName("网易");
        job8.setPositionName("游戏开发工程师");
        job8.setSalary("15k-26k");
        job8.setRequirements("1. 熟悉Unity3D或Unreal引擎\n2. 掌握C#或C++编程语言\n3. 有游戏开发项目经验\n4. 热爱游戏，有创新思维");
        jobPositionRepository.save(job8);

        JobPosition job9 = new JobPosition();
        job9.setCompanyName("小米科技");
        job9.setPositionName("产品经理");
        job9.setSalary("15k-25k");
        job9.setRequirements("1. 本科及以上学历\n2. 有互联网产品设计经验\n3. 熟悉产品需求分析和原型设计\n4. 良好的沟通能力和逻辑思维");
        jobPositionRepository.save(job9);

        JobPosition job10 = new JobPosition();
        job10.setCompanyName("滴滴出行");
        job10.setPositionName("数据分析师");
        job10.setSalary("12k-20k");
        job10.setRequirements("1. 熟练使用SQL进行数据查询和分析\n2. 掌握Python或R语言\n3. 熟悉数据可视化工具\n4. 有业务分析经验优先");
        jobPositionRepository.save(job10);

        System.out.println("测试数据初始化完成！共添加 " + jobPositionRepository.count() + " 条岗位记录");
    }
}