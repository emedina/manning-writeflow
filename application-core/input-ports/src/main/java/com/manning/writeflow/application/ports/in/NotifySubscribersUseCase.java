package com.manning.writeflow.application.ports.in;

import com.emedina.architecturekernel.application.annotation.UseCase;
import com.emedina.architecturekernel.command.core.CommandHandler;
import com.manning.writeflow.application.command.NotifySubscribersCommand;
import com.manning.writeflow.shared.error.Error;

/**
 * Use case to notify the subscribers of an author that a new article has been published.
 *
 * @author Enrique Medina Montenegro
 * @see UseCase
 */
@UseCase
public interface NotifySubscribersUseCase extends CommandHandler<Error, NotifySubscribersCommand> {
}
