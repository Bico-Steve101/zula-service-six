package com.zula.service.six.messages.publisher.command;

import com.zula.service.six.messages.command.ServiceSixTemplateCommand;
import com.zula.queue.core.CommandPublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Example publisher to mirror the admin-side publishing pattern.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ServiceSixTemplatePublisher {

    private final CommandPublisher commandPublisher;

    public void publish(ServiceSixTemplateCommand command) {
        log.info("Publishing template command for service-six with sampleField={}", command.getSampleField());
        commandPublisher.sendCommand(command);
    }
}
