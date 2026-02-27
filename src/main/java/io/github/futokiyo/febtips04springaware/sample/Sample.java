package io.github.futokiyo.febtips04springaware.sample;

import io.github.futokiyo.febtips04springaware.utils.WeightUtils;
import io.github.futokiyo.febtips04springaware.aop.Logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


public class Sample  {

    private static Logger logger = LoggerFactory.getLogger(Sample.class);

    private final String identificationUuid;
    private final String weight;
    public List<String> stringList = null;

    public Sample(){
        this.identificationUuid = UUID.randomUUID().toString();
        this.weight = WeightUtils.generateWeight(100);
        this.stringList = new ArrayList<>();
        System.out.println("Sample original hashCode | this: " + this.hashCode() + ", stringList: " + this.stringList + " in constructor@" + this.getClass().getCanonicalName());
    }

    @Logging
    public String getIdentificationUuid(){
        return this.identificationUuid;
    }

    @Logging
    public String getWeight(){
        return this.weight;
    }

    public Sample getMe(){
        return this;
    }

    public List<String> getStringList(){
        return this.stringList;
    }

    public void addString(String text){
        this.stringList.add(text);
    }
}
