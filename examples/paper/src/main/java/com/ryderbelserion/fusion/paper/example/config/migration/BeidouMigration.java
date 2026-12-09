package com.ryderbelserion.fusion.paper.example.config.migration;

import com.ryderbelserion.fusion.config.migration.MigrationService;
import com.ryderbelserion.fusion.config.properties.interfaces.AbstractPropertyData;
import com.ryderbelserion.fusion.paper.example.config.migration.enums.PropertyStorage;
import org.jspecify.annotations.NullMarked;
import org.spongepowered.configurate.CommentedConfigurationNode;

@NullMarked
public class BeidouMigration implements MigrationService {

    @Override
    public boolean copy(final CommentedConfigurationNode configuration, final AbstractPropertyData property) {
        return PropertyStorage.test_boolean.copy(configuration, property);
    }
}