package com.ryderbelserion.fusion.runtime.objects;

import com.ryderbelserion.fusion.runtime.objects.other.RemoteDependency;
import com.ryderbelserion.fusion.runtime.objects.other.RemoteRepository;
import java.util.ArrayList;
import java.util.List;

public class FusionResolver {

    private final List<RemoteRepository> repositories = new ArrayList<>();
    private final List<RemoteDependency> dependencies = new ArrayList<>();

    public void addRepository(final RemoteRepository repository) {
        this.repositories.add(repository);
    }

    public void addDependency(final RemoteDependency dependency) {
        this.dependencies.add(dependency);
    }

    public List<RemoteRepository> getRepositories() {
        return this.repositories;
    }

    public List<RemoteDependency> getDependencies() {
        return this.dependencies;
    }
}