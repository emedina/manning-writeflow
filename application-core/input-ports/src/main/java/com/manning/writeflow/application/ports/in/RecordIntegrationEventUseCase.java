package com.manning.writeflow.application.ports.in;

import com.emedina.architecturekernel.application.annotation.UseCase;
import com.emedina.architecturekernel.command.core.CommandHandler;
import com.manning.writeflow.application.command.RecordIntegrationEventCommand;
import com.manning.writeflow.shared.error.Error;

/**
 * Use case to record an integration event for an article that has been published.
 *
 * @author Enrique Medina Montenegro
 * @see UseCase
 */
@UseCase
public interface RecordIntegrationEventUseCase extends CommandHandler<Error, RecordIntegrationEventCommand> {
}
