package io.github.futokiyo.febtips04springaware.sample;

import io.github.futokiyo.febtips04springaware.aop.Logging;
import io.github.futokiyo.febtips04springaware.utils.WeightUtils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;


public class PrototypeSampleForRequestScopeInjection {
    private static Logger logger = LoggerFactory.getLogger(PrototypeSampleForRequestScopeInjection.class);

    private final String identificationUuid;
    private final String weight;

    public PrototypeSampleForRequestScopeInjection(){
        this.identificationUuid = UUID.randomUUID().toString();
        this.weight = WeightUtils.generateWeight(100);
        logger.info("called PrototypeSampleForRequestScopeInjection constructor idUuid:{}", this.identificationUuid);
    }

    @Logging
    public String getIdentificationUuid(){
        return this.identificationUuid;
    }

    @Logging
    public String getWeight(){
        return this.weight;
    }
}
