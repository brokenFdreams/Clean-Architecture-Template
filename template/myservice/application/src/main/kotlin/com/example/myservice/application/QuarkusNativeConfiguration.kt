package {{GROUP_ID}}.{{ARTIFACT_ID}}.application

import io.quarkus.runtime.annotations.RegisterForReflection
import jakarta.enterprise.context.ApplicationScoped

@ApplicationScoped
@RegisterForReflection(
    targets = [
//        Example:
//        XXXModel::class,
//        XXXEntity::class
    ]
)
class QuarkusNativeConfiguration
