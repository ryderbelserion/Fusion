package com.ryderbelserion.crazycrates.paper.config.migration;

import com.ryderbelserion.crazycrates.paper.config.migration.enums.PropertyStorage;
import com.ryderbelserion.fusion.paper.config.migration.MigrationService;
import com.ryderbelserion.fusion.paper.config.properties.interfaces.IPropertyData;
import org.jspecify.annotations.NullMarked;
import org.spongepowered.configurate.CommentedConfigurationNode;

@NullMarked
public class BeidouMigration implements MigrationService {

    @Override
    public boolean copy(final CommentedConfigurationNode configuration, final IPropertyData property) {
        return PropertyStorage.test_boolean.copy(configuration, property);
    }
}