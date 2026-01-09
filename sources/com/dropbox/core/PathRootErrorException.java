package com.dropbox.core;

import com.dropbox.core.v2.common.PathRootError;
/* loaded from: classes2.dex */
public class PathRootErrorException extends DbxException {

    /* renamed from: b  reason: collision with root package name */
    private final PathRootError f15469b;

    public PathRootErrorException(String str, String str2, PathRootError pathRootError) {
        super(str, str2);
        this.f15469b = pathRootError;
    }
}
