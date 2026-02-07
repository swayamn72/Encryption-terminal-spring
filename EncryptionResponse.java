package com.example.demo.model;

public class EncryptionResponse{
    private string originalText;
    private string transformedText;
    private string operation;


    // contsructor
    public EncryptionResponse(string originalText, string transformedText, string operation) {
        this.originalText = originalText;
        this.transformedText = transformedText;
        this.operation = operation;
    }

    // getter
    public string getOriginalText() {
        return originalText;
    }
    public string getTransformedText() {
        return transformedText;
    }
    public string getOperation() {
        return operation;
    }

}