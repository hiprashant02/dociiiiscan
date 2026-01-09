package com.google.firebase.components;

import hc.c;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes2.dex */
public class DependencyCycleException extends DependencyException {

    /* renamed from: a  reason: collision with root package name */
    private final List<c<?>> f18469a;

    public DependencyCycleException(List<c<?>> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.f18469a = list;
    }
}
