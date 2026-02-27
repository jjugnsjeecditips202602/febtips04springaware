package io.github.futokiyo.febtips04springaware.service;

import io.github.futokiyo.febtips04springaware.sample.PrototypeSampleForRequestScopeInjection;
import io.github.futokiyo.febtips04springaware.sample.RqstSampleForDynamicLookup;
import io.github.futokiyo.febtips04springaware.sample.RqstSampleForInjection;
import io.github.futokiyo.febtips04springaware.sample.Sample;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;


public class DiAwareService implements ApplicationContextAware  {

    private static Logger logger = LoggerFactory.getLogger(DiAwareService.class);

    private ApplicationContext ctx;
    
    private RqstSampleForInjection rqstSampleForInjection;

    
    private RqstSampleForDynamicLookup rqstSampleForDynamicLookupByInjection;

    
    private PrototypeSampleForRequestScopeInjection prototypeSampleForRequestScopeInjection;


    public DiAwareService(RqstSampleForInjection rqstSampleForInjection,
                       RqstSampleForDynamicLookup rqstSampleForDynamicLookup,
                       PrototypeSampleForRequestScopeInjection prototypeSampleForRequestScopeInjection){
        this.rqstSampleForInjection = rqstSampleForInjection;
    	this.rqstSampleForDynamicLookupByInjection = rqstSampleForDynamicLookup;
    	this.prototypeSampleForRequestScopeInjection = prototypeSampleForRequestScopeInjection;

    }


    public String getRqst() {
        RqstSampleForDynamicLookup rqstSampleForDynamicLookup = this.ctx.getBean(RqstSampleForDynamicLookup.class);
        StringBuilder returningSb = new StringBuilder("<html><body>");
        returningSb.append("<p>RequestScope Object (ctx.getBean(RqstSampleForDynamicLookup.class)) rqstSampleForDynamicLookup.idUuid:")
                .append(rqstSampleForDynamicLookup.getIdentificationUuid())
                .append("</p><br />");

        if(rqstSampleForDynamicLookup==this.rqstSampleForDynamicLookupByInjection
                && rqstSampleForDynamicLookup.getIdentificationUuid().equals(this.rqstSampleForDynamicLookupByInjection.getIdentificationUuid())
                && rqstSampleForDynamicLookup.getWeight().equals(this.rqstSampleForDynamicLookupByInjection.getWeight())){
            returningSb.append("<p>rqstSampleForDynamicLookup equals rqstSampleForDynamicLookupByInjection</p>");
        }

        returningSb.append("<br />")
                .append(String.format( "<p>rqstSampleForInjection:idUuid:%1$s -> injectedPrototypeSampleForRequestScopeInjection:%2$s.</p><br />" , rqstSampleForInjection.getIdentificationUuid() , rqstSampleForInjection.getIdUuidOfPrototypeSampleForRequestScopeInjection() ))
                .append("<p>PrototypeSampleForRequestScopeInjection.idUuid:")
                .append(this.prototypeSampleForRequestScopeInjection.getIdentificationUuid())
                .append("</p><br />");

        returningSb.append("<p>rqstSampleForInjectionのクラスは" + rqstSampleForInjection.getClass() + "で、。rqstSampleForInjection.stringListは" + rqstSampleForInjection.stringList + "で、rqstSampleForInjection.getStringList()は" + rqstSampleForInjection.getStringList() +  "。 </p><br />");
        System.out.println("RqstSample proxy hashCode | " + rqstSampleForInjection.hashCode() + " getClass():" + rqstSampleForInjection.getClass().getCanonicalName() );
        returningSb.append("<p>rqstSampleForInjection.stringList = new ArrayList<>(); rqstSampleForInjection.stringList.add(\"aiueo\"); rqstSampleForInjection.stringList.add(\"kakikukeko\");を実行し</p> <br />");
        rqstSampleForInjection.stringList = new ArrayList<>();
        rqstSampleForInjection.stringList.add("aiueo");
        rqstSampleForInjection.stringList.add("kakikukeko");
        returningSb.append("<p>rqstSampleForInjection.getStringList().size()は" + rqstSampleForInjection.getStringList().size() + "になります。</p> <br />");

        returningSb.append("<p>rqstSampleForInjection.addString(\"iroha\"); rqstSampleForInjection.addString(\"nihoheto\");rqstSampleForInjection.addString(\"chirinuruwo\");を実行し</p> <br />");
        rqstSampleForInjection.addString("iroha");
        rqstSampleForInjection.addString("nihoheto");
        rqstSampleForInjection.addString("chirinuruwo");
        returningSb.append("<p>rqstSampleForInjection.stringList.size()は" + rqstSampleForInjection.stringList.size() + "になります。</p> <br />");

        returningSb.append(generateMemoryUsage())
                .append("<br />");
        returningSb.append("</body></html>");
        return returningSb.toString();
    }

    public String getPrttyp() {
        Sample sample = this.ctx.getBean(Sample.class);

        StringBuilder returningSb = new StringBuilder("<html><body>");
        returningSb.append("<p>Prototype Object (ctx.getBean(Sample.class)) sample.idUuid:")
                .append(sample.getIdentificationUuid())
                .append("</p><br />");

        returningSb.append("<p>sampleのクラスは" + sample.getClass() + "で、。sample.stringListは" + sample.stringList + "で、sample.getStringList()は" + sample.getStringList() +  "。 </p><br />");
        System.out.println("Sample proxy hashCode | " + sample.hashCode() + " getClass():" + sample.getClass().getCanonicalName() );
        returningSb.append("<p>sample.stringList = new ArrayList<>(); sample.stringList.add(\"sasisuseso\");sample.stringList.add(\"tachitsuteto\");を実行し</p> <br />");
        sample.stringList = new ArrayList<>();
        sample.stringList.add("sasisuseso");
        sample.stringList.add("tachitsuteto");
        returningSb.append("<p>sample.getStringList().size()は" + sample.getStringList().size() + "になります。</p> <br />");

        returningSb.append("<p>sample.addString(\"wakayotareso\"); sample.addString(\"tsunenaramu\");sample.addString(\"uwinookuyama\");を実行し</p> <br />");
        sample.addString("wakayotareso");
        sample.addString("tsunenaramu");
        sample.addString("uwinookuyama");
        returningSb.append("<p>sample.stringList.size()は" + sample.stringList.size() + "になります。</p> <br />");


        returningSb.append(generateMemoryUsage())
                .append("<br />");


        return returningSb.toString();
    }

    @Override
    public void setApplicationContext(ApplicationContext appContext) {
        this.ctx = appContext;
    }

    public ApplicationContext getApplicationContext() {
        return ctx;
    }

    public String generateMemoryUsage() {

        long total = Runtime.getRuntime().totalMemory();
        long free = Runtime.getRuntime().freeMemory();
        return "total:" + (total/(1024*1024)) + "MB, free:" + (free/(1024*1024)) + "MB, usage:" + ((total - free)/(1024*1024)) + "MB";
    }

}
