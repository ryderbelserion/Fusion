package com.ryderbelserion.fusion.core.api.registry.message.adapter;

import com.ryderbelserion.fusion.core.api.registry.message.adapter.interfaces.AbstractMessageAdapter;
import com.ryderbelserion.fusion.core.utils.StringUtils;
import com.ryderbelserion.fusion.files.internal.configurate.CommentedConfigurationNode;
import org.jspecify.annotations.NullMarked;
import java.util.HashMap;
import java.util.Map;

@NullMarked
public final class YamlMessageAdapter extends AbstractMessageAdapter<CommentedConfigurationNode> {

    private final String value;

    public YamlMessageAdapter(final CommentedConfigurationNode configuration, final String defaultValue, final Map<String, String> placeholders, final Object... path) {
        super(configuration, defaultValue, path);

        this.value = this.fusion.replacePlaceholders(this.configuration.isList() ? StringUtils.toString(StringUtils.getStringList(this.configuration, defaultValue)) : this.configuration.getString(defaultValue), placeholders);
    }

    public YamlMessageAdapter(final CommentedConfigurationNode configuration, final String defaultValue, final Object... path) {
        this(configuration, defaultValue, new HashMap<>(), path);
    }

    @Override
    public String getValue(final Object object) {
        return this.fusion.papi(object, this.value);
    }

    @Override
    public String getValue() {
        return this.value;
    }
}