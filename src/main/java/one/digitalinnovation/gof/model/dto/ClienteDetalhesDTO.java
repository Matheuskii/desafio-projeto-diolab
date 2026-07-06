package one.digitalinnovation.gof.model.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;

@JsonDeserialize(builder = ClienteDetalhesDTO.Builder.class)
public class ClienteDetalhesDTO {
    private String nome;
    private String cep;

    private ClienteDetalhesDTO(Builder builder) {
        this.nome = builder.nome;
        this.cep = builder.cep;
    }

    public String getNome() { return nome; }
    public String getCep() { return cep; }

    @JsonPOJOBuilder(withPrefix = "com")
    public static class Builder {
        private String nome;
        private String cep;

        public Builder comNome(String nome) {
            this.nome = nome;
            return this;
        }

        public Builder comCep(String cep) {
            this.cep = cep;
            return this;
        }

        public ClienteDetalhesDTO build() {
            return new ClienteDetalhesDTO(this);
        }
    }
}