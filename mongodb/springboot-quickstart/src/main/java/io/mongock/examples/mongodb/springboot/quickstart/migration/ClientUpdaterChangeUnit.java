package io.mongock.examples.mongodb.springboot.quickstart.migration;

import io.mongock.api.annotations.BeforeExecution;
import io.mongock.api.annotations.RollbackBeforeExecution;
import io.mongock.examples.mongodb.springboot.quickstart.QuickStartApp;
import io.mongock.examples.mongodb.springboot.quickstart.client.Client;
import io.mongock.api.annotations.ChangeUnit;
import io.mongock.api.annotations.Execution;
import io.mongock.api.annotations.RollbackExecution;

import io.mongock.examples.mongodb.springboot.quickstart.client.ClientRepository;
import org.springframework.data.mongodb.core.MongoTemplate;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

@ChangeUnit(id="client-updater", order = "2", author = "mongock")
public class ClientUpdaterChangeUnit {

  @BeforeExecution
  public void beforeExecution(MongoTemplate mongoTemplate) {
  }

  @RollbackBeforeExecution
  public void rollbackBeforeExecution(MongoTemplate mongoTemplate) {
  }


  @Execution
  public void execution(MongoTemplate mongoTemplate) {

    mongoTemplate.findAll(Client.class, QuickStartApp.CLIENTS_COLLECTION_NAME)
            .stream()
            .map(client -> client.setName(client.getName() + "_updated"))
            .forEach(client -> mongoTemplate.save(client, QuickStartApp.CLIENTS_COLLECTION_NAME));
  }

  @RollbackExecution
  public void rollbackExecution(MongoTemplate mongoTemplate) {
      
    mongoTemplate.findAll(Client.class, QuickStartApp.CLIENTS_COLLECTION_NAME)
            .stream()
            .map(client -> client.setName(client.getName().substring(0, client.getName().length() - "_updated".length())))
            .forEach(client -> mongoTemplate.save(client, QuickStartApp.CLIENTS_COLLECTION_NAME));

  }
}
