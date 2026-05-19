package io.quarkiverse.quarkus.security.webauthn.spc.deployment;

import io.quarkus.deployment.annotations.BuildStep;
import io.quarkus.deployment.builditem.FeatureBuildItem;

class SecurityWebauthnSpcProcessor {

    private static final String FEATURE = "security-webauthn-spc";

    @BuildStep
    FeatureBuildItem feature() {
        return new FeatureBuildItem(FEATURE);
    }
}
