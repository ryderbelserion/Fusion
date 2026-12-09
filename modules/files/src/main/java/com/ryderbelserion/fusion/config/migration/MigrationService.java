package com.ryderbelserion.fusion.config.migration;

import com.ryderbelserion.fusion.config.properties.interfaces.AbstractPropertyData;
import org.spongepowered.configurate.CommentedConfigurationNode;

public interface MigrationService {

    // true = required
    // false = not required
    boolean copy(final CommentedConfigurationNode configuration, final AbstractPropertyData property);

}