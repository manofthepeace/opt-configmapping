package org.acme;

import io.smallrye.config.SmallRyeConfig;
import io.smallrye.config.SmallRyeConfigBuilder;
import io.smallrye.config.SmallRyeConfigBuilderCustomizer;

public class OptionalFeatureCustomizer implements SmallRyeConfigBuilderCustomizer {
    @Override
    public void configBuilder(SmallRyeConfigBuilder builder) {
        SmallRyeConfig config = new SmallRyeConfigBuilder().addDefaultSources().build();
        if (!config.getValue("feature.enabled", Boolean.class)) {
            builder.getMappingsBuilder().getMappings().remove(MyOptionalConfig.class);
        }
    }

    @Override
    public int priority() {
        return Integer.MAX_VALUE;
    }
}