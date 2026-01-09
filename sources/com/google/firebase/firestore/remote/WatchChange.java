package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.model.MutableDocument;
import io.grpc.Status;
import java.util.List;
/* loaded from: classes2.dex */
public abstract class WatchChange {

    /* loaded from: classes2.dex */
    public enum WatchTargetChangeType {
        NoChange,
        Added,
        Removed,
        Current,
        Reset
    }

    /* loaded from: classes2.dex */
    public static final class b extends WatchChange {

        /* renamed from: a  reason: collision with root package name */
        private final List<Integer> f19146a;

        /* renamed from: b  reason: collision with root package name */
        private final List<Integer> f19147b;

        /* renamed from: c  reason: collision with root package name */
        private final com.google.firebase.firestore.model.k f19148c;

        /* renamed from: d  reason: collision with root package name */
        private final MutableDocument f19149d;

        public b(List<Integer> list, List<Integer> list2, com.google.firebase.firestore.model.k kVar, MutableDocument mutableDocument) {
            super();
            this.f19146a = list;
            this.f19147b = list2;
            this.f19148c = kVar;
            this.f19149d = mutableDocument;
        }

        public com.google.firebase.firestore.model.k a() {
            return this.f19148c;
        }

        public MutableDocument b() {
            return this.f19149d;
        }

        public List<Integer> c() {
            return this.f19147b;
        }

        public List<Integer> d() {
            return this.f19146a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (!this.f19146a.equals(bVar.f19146a) || !this.f19147b.equals(bVar.f19147b) || !this.f19148c.equals(bVar.f19148c)) {
                return false;
            }
            MutableDocument mutableDocument = this.f19149d;
            MutableDocument mutableDocument2 = bVar.f19149d;
            if (mutableDocument != null) {
                return mutableDocument.equals(mutableDocument2);
            }
            if (mutableDocument2 == null) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i10;
            int hashCode = ((((this.f19146a.hashCode() * 31) + this.f19147b.hashCode()) * 31) + this.f19148c.hashCode()) * 31;
            MutableDocument mutableDocument = this.f19149d;
            if (mutableDocument != null) {
                i10 = mutableDocument.hashCode();
            } else {
                i10 = 0;
            }
            return hashCode + i10;
        }

        public String toString() {
            return "DocumentChange{updatedTargetIds=" + this.f19146a + ", removedTargetIds=" + this.f19147b + ", key=" + this.f19148c + ", newDocument=" + this.f19149d + '}';
        }
    }

    /* loaded from: classes2.dex */
    public static final class c extends WatchChange {

        /* renamed from: a  reason: collision with root package name */
        private final int f19150a;

        /* renamed from: b  reason: collision with root package name */
        private final wc.a f19151b;

        public c(int i10, wc.a aVar) {
            super();
            this.f19150a = i10;
            this.f19151b = aVar;
        }

        public wc.a a() {
            return this.f19151b;
        }

        public int b() {
            return this.f19150a;
        }

        public String toString() {
            return "ExistenceFilterWatchChange{targetId=" + this.f19150a + ", existenceFilter=" + this.f19151b + '}';
        }
    }

    /* loaded from: classes2.dex */
    public static final class d extends WatchChange {

        /* renamed from: a  reason: collision with root package name */
        private final WatchTargetChangeType f19152a;

        /* renamed from: b  reason: collision with root package name */
        private final List<Integer> f19153b;

        /* renamed from: c  reason: collision with root package name */
        private final com.google.protobuf.k f19154c;

        /* renamed from: d  reason: collision with root package name */
        private final Status f19155d;

        public d(WatchTargetChangeType watchTargetChangeType, List<Integer> list, com.google.protobuf.k kVar, Status status) {
            super();
            boolean z10;
            if (status != null && watchTargetChangeType != WatchTargetChangeType.Removed) {
                z10 = false;
            } else {
                z10 = true;
            }
            xc.b.d(z10, "Got cause for a target change that was not a removal", new Object[0]);
            this.f19152a = watchTargetChangeType;
            this.f19153b = list;
            this.f19154c = kVar;
            if (status != null && !status.o()) {
                this.f19155d = status;
            } else {
                this.f19155d = null;
            }
        }

        public Status a() {
            return this.f19155d;
        }

        public WatchTargetChangeType b() {
            return this.f19152a;
        }

        public com.google.protobuf.k c() {
            return this.f19154c;
        }

        public List<Integer> d() {
            return this.f19153b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f19152a != dVar.f19152a || !this.f19153b.equals(dVar.f19153b) || !this.f19154c.equals(dVar.f19154c)) {
                return false;
            }
            Status status = this.f19155d;
            if (status != null) {
                if (dVar.f19155d != null && status.m().equals(dVar.f19155d.m())) {
                    return true;
                }
                return false;
            } else if (dVar.f19155d == null) {
                return true;
            } else {
                return false;
            }
        }

        public int hashCode() {
            int i10;
            int hashCode = ((((this.f19152a.hashCode() * 31) + this.f19153b.hashCode()) * 31) + this.f19154c.hashCode()) * 31;
            Status status = this.f19155d;
            if (status != null) {
                i10 = status.m().hashCode();
            } else {
                i10 = 0;
            }
            return hashCode + i10;
        }

        public String toString() {
            return "WatchTargetChange{changeType=" + this.f19152a + ", targetIds=" + this.f19153b + '}';
        }
    }

    private WatchChange() {
    }
}
