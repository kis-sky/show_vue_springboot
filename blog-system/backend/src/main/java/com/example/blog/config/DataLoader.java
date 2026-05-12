package com.example.blog.config;

import com.example.blog.entity.Blog;
import com.example.blog.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Component
public class DataLoader implements CommandLineRunner {

    private final BlogRepository blogRepository;

    @Autowired
    public DataLoader(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }

    @Override
    public void run(String... args) {
        if (blogRepository.count() == 0) {
            Blog[] blogs = {
                new Blog("2024年前端开发趋势分析", 
                    "随着Web技术的不断发展，2024年前端开发呈现出几个显著趋势。首先是AI辅助开发的普及，越来越多的开发者开始使用AI工具来提高效率。其次是WebAssembly的广泛应用，使得前端能够运行高性能的计算密集型任务。此外，React Server Components和Vue 3的Composition API继续主导框架生态。开发者需要不断学习新技术，保持竞争力。",
                    "张明", "前端技术"),
                new Blog("微服务架构设计最佳实践",
                    "微服务架构已成为现代应用开发的主流模式。在设计微服务时，需要关注几个关键方面：服务边界的划分、API网关的设计、服务间通信机制、数据一致性保障以及监控和日志系统。采用领域驱动设计(DDD)可以帮助更好地划分服务边界，而使用Docker和Kubernetes则能提供良好的部署和运维支持。",
                    "李华", "后端技术"),
                new Blog("人工智能在医疗领域的应用",
                    "人工智能正在深刻改变医疗行业。从疾病诊断到药物研发，AI技术发挥着越来越重要的作用。机器学习算法可以分析医学影像，辅助医生进行更准确的诊断；自然语言处理技术可以帮助处理大量的医疗文献和病历数据。未来，AI有望在个性化医疗和精准医学领域取得更大突破。",
                    "王芳", "人工智能"),
                new Blog("云原生技术入门指南",
                    "云原生技术是构建现代化应用的基石。本文介绍了云原生的核心概念，包括容器化、服务网格、持续集成/持续部署(CI/CD)等。通过实际案例演示了如何使用Docker和Kubernetes来部署和管理应用。同时探讨了云原生架构带来的优势和挑战，帮助读者快速上手云原生开发。",
                    "陈伟", "云计算"),
                new Blog("React 18新特性详解",
                    "React 18带来了许多令人兴奋的新特性，包括并发渲染、Suspense改进、新的Hooks等。本文深入分析了这些新特性的工作原理和使用场景。并发模式使得React能够中断渲染过程，优先处理更重要的更新，从而提升用户体验。同时介绍了Transitions API和useDeferredValue等新API的使用方法。",
                    "刘洋", "前端技术"),
                new Blog("大数据处理技术实战",
                    "大数据处理是现代企业面临的重要挑战。本文介绍了常用的大数据处理框架，包括Hadoop、Spark、Flink等。通过实际项目案例，展示了如何使用这些技术处理海量数据。同时讨论了数据存储、数据清洗、数据分析等关键环节，帮助读者掌握大数据处理的核心技能。",
                    "赵敏", "大数据"),
                new Blog("区块链技术的应用前景",
                    "区块链技术不仅仅是加密货币的基础，它还有广泛的应用前景。本文探讨了区块链在供应链管理、金融服务、数字身份认证等领域的应用。智能合约技术使得自动化执行成为可能，而去中心化特性则提供了更高的安全性和可信度。随着技术的成熟，区块链有望在更多领域发挥重要作用。",
                    "孙磊", "区块链"),
                new Blog("TypeScript高级特性详解",
                    "TypeScript已经成为前端开发的主流语言。本文深入介绍了TypeScript的高级特性，包括泛型、类型体操、装饰器、模块系统等。通过大量实例展示了如何利用这些特性编写更安全、更可维护的代码。同时探讨了类型推断机制和类型声明文件的使用方法。",
                    "周杰", "前端技术"),
                new Blog("深度学习入门教程",
                    "深度学习是机器学习的一个分支，近年来取得了巨大进展。本文从基础概念入手，介绍了神经网络的基本原理、常用的深度学习框架以及典型应用场景。通过实际案例演示了如何使用TensorFlow和PyTorch构建和训练深度学习模型。适合有一定编程基础的读者入门学习。",
                    "吴涛", "人工智能"),
                new Blog("RESTful API设计规范",
                    "设计良好的API是构建高质量Web服务的关键。本文介绍了RESTful API的设计原则和最佳实践，包括资源命名、HTTP方法使用、状态码选择、错误处理等。同时讨论了API版本控制、认证授权、文档编写等重要话题。通过实际例子展示了如何设计清晰、易用的API接口。",
                    "郑凯", "后端技术"),
                new Blog("CSS Grid布局完全指南",
                    "CSS Grid是一个强大的二维布局系统。本文全面介绍了Grid布局的各种特性，包括网格容器、网格项、轨道定义、对齐方式等。通过丰富的示例展示了如何使用Grid创建复杂的布局效果。同时对比了Flexbox和Grid的适用场景，帮助读者选择合适的布局方案。",
                    "黄丽", "前端技术"),
                new Blog("容器编排技术详解",
                    "容器编排是云原生架构的核心组成部分。本文深入介绍了Kubernetes的核心概念，包括Pod、Service、Deployment、Ingress等资源对象。通过实际操作演示了如何部署和管理容器化应用。同时讨论了Kubernetes的网络模型、存储方案和监控机制。",
                    "冯强", "云计算"),
                new Blog("自然语言处理实战",
                    "自然语言处理(NLP)是人工智能的重要领域。本文介绍了NLP的基本概念和常用技术，包括分词、词性标注、命名实体识别、情感分析等。通过实际项目案例展示了如何使用Python和相关库进行NLP开发。同时探讨了预训练模型如BERT的应用方法。",
                    "许敏", "人工智能"),
                new Blog("Git工作流最佳实践",
                    "良好的Git工作流是团队协作的基础。本文介绍了几种常见的Git工作流模式，包括Git Flow、GitHub Flow和Trunk Based Development。讨论了分支管理策略、代码审查流程、版本发布流程等重要话题。通过实际示例展示了如何在团队中实施有效的Git工作流。",
                    "杨波", "开发工具"),
                new Blog("Node.js性能优化技巧",
                    "Node.js以其高性能和异步特性著称，但在实际应用中仍需要进行性能优化。本文介绍了几种常见的性能优化方法，包括代码优化、缓存策略、集群模式、异步I/O优化等。通过实际案例展示了如何诊断和解决性能瓶颈问题。",
                    "何欣", "后端技术"),
                new Blog("机器学习模型部署实战",
                    "模型部署是机器学习项目的最后一公里。本文介绍了几种常见的模型部署方式，包括REST API服务、批处理、边缘计算等。讨论了模型序列化、服务框架选择、性能优化等关键问题。通过实际示例展示了如何使用FastAPI部署机器学习模型。",
                    "林涛", "人工智能"),
                new Blog("响应式设计最佳实践",
                    "响应式设计是现代Web开发的必备技能。本文介绍了响应式设计的核心概念和实现方法，包括流体布局、弹性图片、媒体查询等。通过实际案例展示了如何创建适配不同设备的响应式页面。同时讨论了移动端优先的设计策略和性能优化技巧。",
                    "谢芳", "前端技术"),
                new Blog("数据库优化策略",
                    "数据库性能是应用性能的关键因素。本文介绍了几种常见的数据库优化策略，包括索引优化、查询优化、分区策略、读写分离等。讨论了MySQL和PostgreSQL的优化技巧，通过实际案例展示了如何诊断和解决数据库性能问题。",
                    "韩鹏", "数据库"),
                new Blog("GraphQL入门教程",
                    "GraphQL是一种现代化的API查询语言。本文介绍了GraphQL的核心概念，包括类型系统、查询语法、变异操作等。通过实际示例展示了如何构建GraphQL服务和客户端应用。对比了REST和GraphQL的优缺点，帮助读者选择合适的API设计方案。",
                    "唐琳", "后端技术"),
                new Blog("DevOps实践指南",
                    "DevOps是一种强调开发和运维协作的文化和方法论。本文介绍了DevOps的核心原则和实践方法，包括持续集成、持续部署、基础设施即代码、监控和日志等。通过实际案例展示了如何在团队中实施DevOps流程，提高交付效率和质量。",
                    "朱伟", "DevOps")
            };

            for (Blog blog : blogs) {
                blog.setCreatedAt(LocalDateTime.now().minusDays((long) (Math.random() * 30)));
                blog.setViewCount((int) (Math.random() * 500));
            }

            blogRepository.saveAll(Arrays.asList(blogs));
        }
    }
}