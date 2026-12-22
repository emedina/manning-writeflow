package com.manning.writeflow.application.ports.in;

import com.emedina.architecturekernel.application.annotation.UseCase;
import com.emedina.architecturekernel.command.core.CommandHandler;
import com.manning.writeflow.application.command.CreateArticleCommand;
import com.manning.writeflow.shared.error.Error;

/**
 * Use case to create a new draft article.
 *
 * @author Enrique Medina Montenegro
 * @see UseCase
 */
@UseCase
public interface CreateArticleUseCase extends CommandHandler<Error, CreateArticleCommand> {
}
