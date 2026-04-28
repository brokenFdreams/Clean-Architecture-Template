package {{GROUP_ID}}.{{ARTIFACT_ID}}.persistence.configuration

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import jakarta.enterprise.context.ApplicationScoped
import software.amazon.awssdk.enhanced.dynamodb.AttributeConverter
import software.amazon.awssdk.enhanced.dynamodb.AttributeValueType
import software.amazon.awssdk.enhanced.dynamodb.EnhancedType
import software.amazon.awssdk.services.dynamodb.model.AttributeValue

@ApplicationScoped
class CustomJsonAttributeConverter : AttributeConverter<DynamoDBJsonAttribute> {
    private val objectMapper = ObjectMapper().registerKotlinModule().apply {
        // Register the concrete types for polymorphic deserialization
//        Example:
//        registerSubtypes(
//            NamedType(XXXEntity::class.java, "XXX")
//        )
    }

    override fun transformFrom(input: DynamoDBJsonAttribute): AttributeValue {
        return AttributeValue.builder().s(objectMapper.writeValueAsString(input)).build()
    }

    override fun transformTo(input: AttributeValue): DynamoDBJsonAttribute? {
        if (input.type() == AttributeValue.Type.S) {
            try {
                return objectMapper.readValue<DynamoDBJsonAttribute>(input.s())
            } catch (e: Exception) {
                // Handle case where the JSON might be a simple string value
                // In this case, we can't create a DynamoDBJsonAttribute from a plain string
                // This might happen if there's legacy data or edge cases
                throw IllegalArgumentException("Unable to deserialize JSON to DynamoDBJsonAttribute: ${input.s()}", e)
            }
        }
        return null
    }

    override fun type(): EnhancedType<DynamoDBJsonAttribute> {
        return EnhancedType.of(DynamoDBJsonAttribute::class.java)
    }

    override fun attributeValueType(): AttributeValueType {
        return AttributeValueType.S
    }
}

@JsonTypeInfo(
    use = JsonTypeInfo.Id.DEDUCTION
)
@JsonSubTypes(
//    Example:
//    JsonSubTypes.Type(value = XXXEntity::class, name = "XXX"
)
interface DynamoDBJsonAttribute
