package com.manning.writeflow.application.ports.in;

import com.emedina.architecturekernel.application.annotation.UseCase;
import com.emedina.architecturekernel.query.core.QueryHandler;
import com.manning.writeflow.application.query.GetArticleByIdQuery;
import com.manning.writeflow.shared.dto.ArticleDTO;
import com.manning.writeflow.shared.error.Error;

/**
 * Use case to retrieve an article by its identifier.
 *
 * @author Enrique Medina Montenegro
 * @see UseCase
 */
@UseCase
public interface GetArticleByIdUseCase extends QueryHandler<Error, ArticleDTO, GetArticleByIdQuery> {
}
