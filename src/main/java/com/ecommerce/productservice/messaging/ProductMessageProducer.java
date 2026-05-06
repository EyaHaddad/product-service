package com.ecommerce.productservice.messaging;

import com.ecommerce.productservice.model.Product;
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.springframework.boot.json.JsonParseException;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.exc.JsonNodeException;

@Component
public class ProductMessageProducer {

    private final JmsTemplate jmsTemplate;
    private final ObjectMapper objectMapper;

    public ProductMessageProducer(JmsTemplate jmsTemplate, ObjectMapper objectMapper) {
        this.jmsTemplate = jmsTemplate;
        this.objectMapper = objectMapper;
    }

    /**
     * Send product information to the "product-queue"
     */
    public void sendProductMessage(Product product) {
        try {
            String productJson = objectMapper.writeValueAsString(product);
            jmsTemplate.convertAndSend("product-queue", productJson);
            System.out.println("📤 Message sent to product-queue: " + productJson);
        } catch (JsonNodeException e) {
            System.err.println("❌ Error serializing product: " + e.getMessage());
        }
    }
}