package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Transport;

public interface TransportService 
{
    public String addTransport(Transport t);
    public String deleteTransport(int id);
}