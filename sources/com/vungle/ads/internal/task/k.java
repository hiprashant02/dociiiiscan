package com.vungle.ads.internal.task;

import android.content.Context;
import com.vungle.ads.internal.util.p;
import kotlin.jvm.internal.r;
/* compiled from: VungleJobCreator.kt */
/* loaded from: classes5.dex */
public final class k implements c {
    private final Context context;
    private final p pathProvider;

    public k(Context context, p pathProvider) {
        r.g(context, "context");
        r.g(pathProvider, "pathProvider");
        this.context = context;
        this.pathProvider = pathProvider;
    }

    @Override // com.vungle.ads.internal.task.c
    public b create(String tag) {
        boolean z10;
        r.g(tag, "tag");
        if (tag.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (r.b(tag, a.TAG)) {
                return new a(this.context, this.pathProvider);
            }
            if (r.b(tag, i.TAG)) {
                return new i(this.context, this.pathProvider);
            }
            throw new UnknownTagException("Unknown Job Type " + tag);
        }
        throw new UnknownTagException("Job tag is null");
    }

    public final Context getContext() {
        return this.context;
    }

    public final p getPathProvider() {
        return this.pathProvider;
    }
}
