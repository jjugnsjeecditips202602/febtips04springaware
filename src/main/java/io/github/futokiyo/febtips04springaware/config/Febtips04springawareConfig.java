package io.github.futokiyo.febtips04springaware.config;

import io.github.futokiyo.febtips04springaware.aop.interceptor.LoggingInterceptor;
import io.github.futokiyo.febtips04springaware.sample.PrototypeSampleForRequestScopeInjection;
import io.github.futokiyo.febtips04springaware.sample.PrototypeSampleForSingletonInjection;
import io.github.futokiyo.febtips04springaware.sample.RqstSampleForDynamicLookup;
import io.github.futokiyo.febtips04springaware.sample.RqstSampleForInjection;
import io.github.futokiyo.febtips04springaware.sample.Sample;
import io.github.futokiyo.febtips04springaware.service.DiAwareService;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Scope;
import org.springframework.web.context.annotation.RequestScope;

@Configuration
public class Febtips04springawareConfig {

    @Bean
    public LoggingInterceptor loggingInterceptor(){
        return new LoggingInterceptor();
    }

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    @DependsOn("loggingInterceptor")
    public PrototypeSampleForRequestScopeInjection prototypeSampleForRequestScopeInjection(){
        return new PrototypeSampleForRequestScopeInjection();
    }

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    @DependsOn("loggingInterceptor")
    public PrototypeSampleForSingletonInjection prototypeSampleForSingletonInjection(){
        return new PrototypeSampleForSingletonInjection();
    }

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    @DependsOn("loggingInterceptor")
    public Sample sample(){
        return new Sample();
    }

    @Bean
    @RequestScope
    @DependsOn("loggingInterceptor")
    public RqstSampleForDynamicLookup rqstSampleForDynamicLookup(){
        return new RqstSampleForDynamicLookup();
    }

    @Bean
    @RequestScope
    @DependsOn({"loggingInterceptor", "prototypeSampleForRequestScopeInjection" })
    public RqstSampleForInjection rqstSampleForInjection(PrototypeSampleForRequestScopeInjection prototypeSampleForRequestScopeInjection){
        return new RqstSampleForInjection(prototypeSampleForRequestScopeInjection);
    }
	
    @Bean
    @RequestScope
    @DependsOn({"rqstSampleForInjection","rqstSampleForDynamicLookup", "prototypeSampleForRequestScopeInjection" })
    public DiAwareService diAwareService(RqstSampleForInjection rqstSampleForInjection,
                                   RqstSampleForDynamicLookup rqstSampleForDynamicLookup,
                                   PrototypeSampleForRequestScopeInjection prototypeSampleForRequestScopeInjection){
        return new DiAwareService(rqstSampleForInjection, rqstSampleForDynamicLookup, prototypeSampleForRequestScopeInjection);
    }
}
