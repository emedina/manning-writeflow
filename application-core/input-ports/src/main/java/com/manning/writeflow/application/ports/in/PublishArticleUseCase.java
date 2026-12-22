package com.manning.writeflow.application.ports.in;

import com.emedina.architecturekernel.application.annotation.UseCase;
import com.emedina.architecturekernel.command.core.CommandHandler;
import com.manning.writeflow.application.command.PublishArticleCommand;
import com.manning.writeflow.shared.error.Error;

/**
 * Use case to publish an existing draft article.
 *
 * @author Enrique Medina Montenegro
 * @see UseCase
 */
@UseCase
public interface PublishArticleUseCase extends CommandHandler<Error, PublishArticleCommand> {
}
