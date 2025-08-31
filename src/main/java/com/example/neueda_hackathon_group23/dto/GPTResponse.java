package com.example.neueda_hackathon_group23.dto;
import com.example.neueda_hackathon_group23.dto.Message;

import java.util.List;

public class GPTResponse {
    private List<Choice> choices;

    public GPTResponse() {}
    public List<Choice> getChoices() { return choices; }
    public void setChoices(List<Choice> choices) { this.choices = choices; }
}

