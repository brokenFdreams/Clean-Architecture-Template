#!/bin/bash

./gradlew clean build -Dquarkus.native.enabled=true -Dquarkus.package.jar.enabled=false
