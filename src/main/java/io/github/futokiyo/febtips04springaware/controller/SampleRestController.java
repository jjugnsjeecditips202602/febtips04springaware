package io.github.futokiyo.febtips04springaware.controller;



import io.github.futokiyo.febtips04springaware.service.DiAwareService;
import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.http.MediaType;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/rest4springaware")
public class SampleRestController {

    private DiAwareService diAwareService;


    @Autowired
    public SampleRestController(DiAwareService diAwareService){
        this.diAwareService = diAwareService;
    }

    @GetMapping(value = "/rqst", produces = MediaType.TEXT_HTML_VALUE)
    public String displayRqst() {
        return this.diAwareService.getRqst();
    }

    @GetMapping( value = "/prttyp", produces = MediaType.TEXT_HTML_VALUE)
    public String displayPrttyp() {
        return this.diAwareService.getPrttyp();
    }

}
