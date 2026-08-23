package com.example.hw02.config;

import java.util.List;

import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class ChunkingConfiguration {

    @Bean("refundProcedureTextSplitter")
    public TextSplitter refundProcedureTextSplitter() {
        return TokenTextSplitter.builder()
                .withChunkSize(600)
                .withMinChunkSizeChars(350)
                .withMinChunkLengthToEmbed(20)
                .withMaxNumChunks(100)
                .withKeepSeparator(true)
                .withPunctuationMarks(List.of('\n'))
                .build();
    }

    @Bean("loyaltyPolicyTextSplitter")
    public TextSplitter loyaltyPolicyTextSplitter() {
        return new MarkdownHeaderTextSplitter();
    }
}