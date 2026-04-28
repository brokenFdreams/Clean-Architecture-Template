#!/bin/bash

./gradlew clean :{{ARTIFACT_ID}}:application:quarkusDev -Dquarkus.profile=local
