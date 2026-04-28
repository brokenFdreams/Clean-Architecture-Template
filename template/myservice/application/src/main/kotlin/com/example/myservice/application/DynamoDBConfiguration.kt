package {{GROUP_ID}}.{{ARTIFACT_ID}}.application

import jakarta.enterprise.context.ApplicationScoped
import jakarta.enterprise.inject.Produces
import jakarta.inject.Singleton
import org.eclipse.microprofile.config.inject.ConfigProperty
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable
import software.amazon.awssdk.enhanced.dynamodb.mapper.ImmutableTableSchema

@ApplicationScoped
class DynamoDBConfiguration(
    @param:ConfigProperty(name = "dynamodb.table.name")
    val ddbTableName: String
) {
//    Example:
//    @Produces
//    @Singleton
//    fun xxxTable(dynamoDbEnhancedClient: DynamoDbEnhancedClient): DynamoDbTable<XXXEntity> {
//        return dynamoDbEnhancedClient.table(ddbTableName, ImmutableTableSchema.create(XXXEntity::class.java))
//    }

}