package com.ryderbelserion.fusion.paper.config.migration;

import com.ryderbelserion.fusion.paper.config.properties.interfaces.IPropertyData;
import org.spongepowered.configurate.CommentedConfigurationNode;

public interface MigrationService {

    // true = required
    // false = not required
    boolean copy(final CommentedConfigurationNode configuration, final IPropertyData property);

}