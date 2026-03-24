package br.com.code.group.client;

import br.com.code.group.dto.MembroCreateRequestDTO;
import br.com.code.group.dto.MembroResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class MembroClient {
    @Autowired
    private RestTemplate restTemplate;

//    @Value("${external.api.membros.url}")
//    private String membrosUrl;

    public MembroResponseDTO create(MembroCreateRequestDTO request) {
        // Voltar aqui e adicionar a chamada para API Externa ...
//        return restTemplate.postForObject(
//                membrosUrl,
//                request,
//                MembroResponseDTO.class
//        );
        MembroResponseDTO response = new MembroResponseDTO();
        response.setId(1L);
        response.setNome(request.getNome());
        response.setAtribuicao(request.getAtribuicao());
        return response;
    }
}
