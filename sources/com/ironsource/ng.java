package com.ironsource;

import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public interface ng<T> {

    /* loaded from: classes4.dex */
    public static final class a implements ng<ISDemandOnlyInterstitialListener> {

        /* renamed from: a  reason: collision with root package name */
        private mg f26331a = new mg();

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, mg> f26332b = new HashMap();

        @Override // com.ironsource.ng
        /* renamed from: b */
        public ISDemandOnlyInterstitialListener a(String instanceId) {
            kotlin.jvm.internal.r.g(instanceId, "instanceId");
            mg mgVar = this.f26332b.get(instanceId);
            if (mgVar == null) {
                return this.f26331a;
            }
            return mgVar;
        }

        @Override // com.ironsource.ng
        public void a(ISDemandOnlyInterstitialListener listener) {
            kotlin.jvm.internal.r.g(listener, "listener");
            this.f26331a.a(listener);
            for (String str : this.f26332b.keySet()) {
                mg mgVar = this.f26332b.get(str);
                if (mgVar != null) {
                    mgVar.a(listener);
                }
            }
        }

        @Override // com.ironsource.ng
        public void a(String instanceId, ISDemandOnlyInterstitialListener listener) {
            kotlin.jvm.internal.r.g(instanceId, "instanceId");
            kotlin.jvm.internal.r.g(listener, "listener");
            if (!this.f26332b.containsKey(instanceId)) {
                this.f26332b.put(instanceId, new mg(listener));
                return;
            }
            mg mgVar = this.f26332b.get(instanceId);
            if (mgVar != null) {
                mgVar.a(listener);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements ng<ISDemandOnlyRewardedVideoListener> {

        /* renamed from: a  reason: collision with root package name */
        private pg f26333a = new pg();

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, pg> f26334b = new HashMap();

        @Override // com.ironsource.ng
        /* renamed from: b */
        public ISDemandOnlyRewardedVideoListener a(String instanceId) {
            kotlin.jvm.internal.r.g(instanceId, "instanceId");
            pg pgVar = this.f26334b.get(instanceId);
            if (pgVar == null) {
                return this.f26333a;
            }
            return pgVar;
        }

        @Override // com.ironsource.ng
        public void a(ISDemandOnlyRewardedVideoListener listener) {
            kotlin.jvm.internal.r.g(listener, "listener");
            this.f26333a.a(listener);
            for (String str : this.f26334b.keySet()) {
                pg pgVar = this.f26334b.get(str);
                if (pgVar != null) {
                    pgVar.a(listener);
                }
            }
        }

        @Override // com.ironsource.ng
        public void a(String instanceId, ISDemandOnlyRewardedVideoListener listener) {
            kotlin.jvm.internal.r.g(instanceId, "instanceId");
            kotlin.jvm.internal.r.g(listener, "listener");
            if (!this.f26334b.containsKey(instanceId)) {
                this.f26334b.put(instanceId, new pg(listener));
                return;
            }
            pg pgVar = this.f26334b.get(instanceId);
            if (pgVar != null) {
                pgVar.a(listener);
            }
        }
    }

    T a(String str);

    void a(T t10);

    void a(String str, T t10);
}
