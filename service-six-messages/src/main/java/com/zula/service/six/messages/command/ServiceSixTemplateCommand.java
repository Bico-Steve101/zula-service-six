package com.zula.service.six.messages.command;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.zula.queue.core.ZulaCommand;
import com.zula.queue.core.ZulaPublish;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// This imports and annotations are needed, this model creates the queues.
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ZulaCommand
@ZulaPublish(service = "service-six")
@JsonIgnoreProperties(ignoreUnknown = true)
public class ServiceSixTemplateCommand {
    private String sampleField;
    private String exampleValue;
    private String createdAt;

    @Override
    public String toString() {
        return String.format("ServiceSixTemplateCommand[%s | %s | %s]", sampleField, exampleValue, createdAt);
    }
}
