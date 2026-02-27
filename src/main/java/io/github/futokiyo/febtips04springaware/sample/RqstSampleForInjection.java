package io.github.futokiyo.febtips04springaware.sample;

import io.github.futokiyo.febtips04springaware.aop.Logging;
import io.github.futokiyo.febtips04springaware.utils.WeightUtils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


public class RqstSampleForInjection {
    private static Logger logger = LoggerFactory.getLogger(RqstSampleForInjection.class);

    private final String identificationUuid;
    private final String weight;
    public List<String> stringList = null;


    private PrototypeSampleForRequestScopeInjection prototypeSampleForRequestScopeInjection;

    public RqstSampleForInjection(PrototypeSampleForRequestScopeInjection prototypeSampleForRequestScopeInjection){
        this.prototypeSampleForRequestScopeInjection = prototypeSampleForRequestScopeInjection;
        this.identificationUuid = UUID.randomUUID().toString();
        this.weight = WeightUtils.generateWeight(100);
        this.stringList = new ArrayList<>();
        //logger.info("called RqstSampleForInjection constructor idUuid:{}", this.identificationUuid);
        System.out.println("RqstSample original hashCode | this: " + this.hashCode() + ", stringList: " + this.stringList + " in constructor@" + this.getClass().getCanonicalName());
    }

    @Logging
    public String getIdentificationUuid(){
        return this.identificationUuid;
    }

    @Logging
    public String getWeight(){
        return this.weight;
    }

    @Logging
    public String getIdUuidOfPrototypeSampleForRequestScopeInjection(){
        return this.prototypeSampleForRequestScopeInjection.getIdentificationUuid();
    }

    public RqstSampleForInjection getMe(){
        return this;
    }

    public List<String> getStringList(){
        return this.stringList;
    }

    public void addString(String text){
        this.stringList.add(text);
    }
}
