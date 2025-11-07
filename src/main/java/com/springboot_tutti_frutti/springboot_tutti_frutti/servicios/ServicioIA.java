package com.springboot_tutti_frutti.springboot_tutti_frutti.servicios;

public abstract class ServicioIA {
    protected String APIKEY;
    protected String APIURL;

    public ServicioIA(String apikey, String apiurl) {
        super();
        APIKEY = apikey;
        APIURL = apiurl;
    }

    public abstract String realizarConsulta(String prompt);
}
