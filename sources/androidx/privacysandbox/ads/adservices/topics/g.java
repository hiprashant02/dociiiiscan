package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import androidx.core.os.o;
import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.internal.r;
import sk.n;
/* compiled from: TopicsManagerImplCommon.kt */
/* loaded from: classes.dex */
public class g extends d {

    /* renamed from: b  reason: collision with root package name */
    private final TopicsManager f5991b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TopicsManagerImplCommon.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon", f = "TopicsManagerImplCommon.kt", l = {22}, m = "getTopics$suspendImpl")
    /* loaded from: classes.dex */
    public static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: f  reason: collision with root package name */
        Object f5992f;

        /* renamed from: g  reason: collision with root package name */
        /* synthetic */ Object f5993g;

        /* renamed from: i  reason: collision with root package name */
        int f5995i;

        a(bk.e<? super a> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f5993g = obj;
            this.f5995i |= Integer.MIN_VALUE;
            return g.e(g.this, null, this);
        }
    }

    public g(TopicsManager mTopicsManager) {
        r.g(mTopicsManager, "mTopicsManager");
        this.f5991b = mTopicsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object e(androidx.privacysandbox.ads.adservices.topics.g r4, androidx.privacysandbox.ads.adservices.topics.a r5, bk.e<? super androidx.privacysandbox.ads.adservices.topics.b> r6) {
        /*
            boolean r0 = r6 instanceof androidx.privacysandbox.ads.adservices.topics.g.a
            if (r0 == 0) goto L13
            r0 = r6
            androidx.privacysandbox.ads.adservices.topics.g$a r0 = (androidx.privacysandbox.ads.adservices.topics.g.a) r0
            int r1 = r0.f5995i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5995i = r1
            goto L18
        L13:
            androidx.privacysandbox.ads.adservices.topics.g$a r0 = new androidx.privacysandbox.ads.adservices.topics.g$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f5993g
            java.lang.Object r1 = ck.a.f()
            int r2 = r0.f5995i
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f5992f
            androidx.privacysandbox.ads.adservices.topics.g r4 = (androidx.privacysandbox.ads.adservices.topics.g) r4
            xj.q.b(r6)
            goto L47
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            xj.q.b(r6)
            android.adservices.topics.GetTopicsRequest r5 = r4.c(r5)
            r0.f5992f = r4
            r0.f5995i = r3
            java.lang.Object r6 = r4.f(r5, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            android.adservices.topics.GetTopicsResponse r6 = (android.adservices.topics.GetTopicsResponse) r6
            androidx.privacysandbox.ads.adservices.topics.b r4 = r4.d(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.privacysandbox.ads.adservices.topics.g.e(androidx.privacysandbox.ads.adservices.topics.g, androidx.privacysandbox.ads.adservices.topics.a, bk.e):java.lang.Object");
    }

    private final Object f(GetTopicsRequest getTopicsRequest, bk.e<? super GetTopicsResponse> eVar) {
        bk.e c10;
        Object f10;
        c10 = ck.b.c(eVar);
        n nVar = new n(c10, 1);
        nVar.C();
        this.f5991b.getTopics(getTopicsRequest, new p1.b(), o.a(nVar));
        Object v10 = nVar.v();
        f10 = ck.c.f();
        if (v10 == f10) {
            h.c(eVar);
        }
        return v10;
    }

    @Override // androidx.privacysandbox.ads.adservices.topics.d
    public Object a(androidx.privacysandbox.ads.adservices.topics.a aVar, bk.e<? super b> eVar) {
        return e(this, aVar, eVar);
    }

    public GetTopicsRequest c(androidx.privacysandbox.ads.adservices.topics.a request) {
        r.g(request, "request");
        GetTopicsRequest build = new GetTopicsRequest.Builder().setAdsSdkName(request.a()).build();
        r.f(build, "Builder()\n            .s…ame)\n            .build()");
        return build;
    }

    public final b d(GetTopicsResponse response) {
        r.g(response, "response");
        ArrayList arrayList = new ArrayList();
        for (Topic topic : response.getTopics()) {
            arrayList.add(new c(topic.getTaxonomyVersion(), topic.getModelVersion(), topic.getTopicId()));
        }
        return new b(arrayList);
    }
}
