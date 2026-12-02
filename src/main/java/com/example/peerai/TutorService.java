package com.example.peerai;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.fileEditor.FileEditorManager;
import com.intellij.openapi.project.Project;


public class TutorService {

    private final AiClient aiClient = new AiClient();

    public String answer(String question, String code) throws JsonProcessingException {

        if (question.isBlank())
        {
            return "Please enter question";
        }

        try {
            return aiClient.buildRequestBody(question, code);
        } catch (JsonProcessingException e) {
            return "Could not process request";
        }


    }


}
