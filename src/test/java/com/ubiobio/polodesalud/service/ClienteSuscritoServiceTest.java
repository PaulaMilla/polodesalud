package com.ubiobio.polodesalud.service;

import com.ubiobio.polodesalud.model.ClienteSuscrito;
import com.ubiobio.polodesalud.model.ClienteSuscritoDTO;
import com.ubiobio.polodesalud.repository.ClienteSuscritoRepository;
import com.ubiobio.polodesalud.service.ClienteSuscritoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ClienteSuscritoServiceTest {

    @Mock
    private ClienteSuscritoRepository clienteSuscritoRepository;

    @InjectMocks
    private ClienteSuscritoService clienteSuscritoService;




}
