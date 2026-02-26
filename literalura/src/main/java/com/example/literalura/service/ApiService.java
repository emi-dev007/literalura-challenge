package com.example.literalura.service;

import com.example.literalura.dto.ResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ApiService {
    @Autowired
    private RestTemplate restTemplate;
    private final String URL_BASE = "https://gutendex.com/books/";

    public ResponseDTO buscarLibrosPorTitulo(String titulo){
        String url = URL_BASE + "?search=" + titulo;
        return restTemplate.getForObject(url, ResponseDTO.class);
    }
}
