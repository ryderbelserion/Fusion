package com.ryderbelserion.fusion.runtime.objects.other;

@SuppressWarnings("ClassCanBeRecord")
public class RemoteRepository {

    private final String scope;
    private final String url;
    private final String id;

    public RemoteRepository(final String scope, final String url, final String id) {
        this.scope = scope;
        this.url = url;
        this.id = id;
    }

    public String getScope() {
        return this.scope;
    }

    public String getUrl() {
        return this.url;
    }

    public String getId() {
        return this.id;
    }

    public static Builder builder(final String scope, final String url, final String id) {
        return new Builder(scope, url, id);
    }

    public static class Builder {
        private final String scope;
        private final String url;
        private final String id;

        public Builder(final String scope, final String url, final String id) {
            this.scope = scope;
            this.url = url;
            this.id = id;
        }

        public RemoteRepository build() {
            return new RemoteRepository(this.scope, this.url, this.id);
        }
    }
}