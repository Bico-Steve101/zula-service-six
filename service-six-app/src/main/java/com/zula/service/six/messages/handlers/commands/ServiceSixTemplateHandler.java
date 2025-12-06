package com.zula.service.six.messages.handlers.commands;

import com.zula.service.six.messages.command.ServiceSixTemplateCommand;
import com.zula.queue.core.BaseCommandHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Template handler showing how to connect the generated command to your business logic.
 */
@Slf4j
@Component
public class ServiceSixTemplateHandler extends BaseCommandHandler<ServiceSixTemplateCommand> {

    @Override
    public void processMessage(ServiceSixTemplateCommand command) {
        log.info("Handling template command for service-six: {}", command);
        // TODO: add your domain logic here
    }
}
