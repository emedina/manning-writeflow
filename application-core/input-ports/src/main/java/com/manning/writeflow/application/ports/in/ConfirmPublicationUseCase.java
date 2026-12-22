package com.manning.writeflow.application.ports.in;

import com.emedina.architecturekernel.application.annotation.UseCase;
import com.emedina.architecturekernel.command.core.CommandHandler;
import com.manning.writeflow.application.command.ConfirmPublicationCommand;
import com.manning.writeflow.shared.error.Error;

/**
 * Performs the confirmPublication use case.
 *
 * @author Enrique Medina Montenegro (emedina)
 */
@UseCase
public interface ConfirmPublicationUseCase extends CommandHandler<Error, ConfirmPublicationCommand> {

}
