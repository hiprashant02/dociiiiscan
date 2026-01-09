package com.google.firebase.firestore.remote;

import android.content.Context;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.remote.y;
import com.google.firebase.firestore.remote.z;
import com.google.firebase.firestore.util.AsyncQueue;
import io.grpc.Status;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import javax.net.ssl.SSLHandshakeException;
/* compiled from: Datastore.java */
/* loaded from: classes2.dex */
public class k {

    /* renamed from: e  reason: collision with root package name */
    static final Set<String> f19203e = new HashSet(Arrays.asList("date", "x-google-backends", "x-google-netmon-label", "x-google-service", "x-google-gfe-request-trace"));

    /* renamed from: a  reason: collision with root package name */
    private final com.google.firebase.firestore.core.l f19204a;

    /* renamed from: b  reason: collision with root package name */
    private final t f19205b;

    /* renamed from: c  reason: collision with root package name */
    private final AsyncQueue f19206c;

    /* renamed from: d  reason: collision with root package name */
    private final o f19207d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Datastore.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19208a;

        static {
            int[] iArr = new int[FirebaseFirestoreException.Code.values().length];
            f19208a = iArr;
            try {
                iArr[FirebaseFirestoreException.Code.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19208a[FirebaseFirestoreException.Code.CANCELLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19208a[FirebaseFirestoreException.Code.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19208a[FirebaseFirestoreException.Code.DEADLINE_EXCEEDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19208a[FirebaseFirestoreException.Code.RESOURCE_EXHAUSTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19208a[FirebaseFirestoreException.Code.INTERNAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19208a[FirebaseFirestoreException.Code.UNAVAILABLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f19208a[FirebaseFirestoreException.Code.UNAUTHENTICATED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f19208a[FirebaseFirestoreException.Code.INVALID_ARGUMENT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f19208a[FirebaseFirestoreException.Code.NOT_FOUND.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f19208a[FirebaseFirestoreException.Code.ALREADY_EXISTS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f19208a[FirebaseFirestoreException.Code.PERMISSION_DENIED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f19208a[FirebaseFirestoreException.Code.FAILED_PRECONDITION.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f19208a[FirebaseFirestoreException.Code.ABORTED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f19208a[FirebaseFirestoreException.Code.OUT_OF_RANGE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f19208a[FirebaseFirestoreException.Code.UNIMPLEMENTED.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f19208a[FirebaseFirestoreException.Code.DATA_LOSS.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public k(com.google.firebase.firestore.core.l lVar, AsyncQueue asyncQueue, qc.a<qc.j> aVar, qc.a<String> aVar2, Context context, wc.k kVar) {
        this.f19204a = lVar;
        this.f19206c = asyncQueue;
        this.f19205b = new t(lVar.a());
        this.f19207d = c(lVar, asyncQueue, aVar, aVar2, context, kVar);
    }

    public static boolean d(Status status) {
        status.m();
        Throwable l10 = status.l();
        if (l10 instanceof SSLHandshakeException) {
            l10.getMessage().contains("no ciphers available");
            return false;
        }
        return false;
    }

    public static boolean e(FirebaseFirestoreException.Code code) {
        switch (a.f19208a[code.ordinal()]) {
            case 1:
                throw new IllegalArgumentException("Treated status OK as error");
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return false;
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                return true;
            default:
                throw new IllegalArgumentException("Unknown gRPC status code: " + code);
        }
    }

    public static boolean f(Status status) {
        return e(FirebaseFirestoreException.Code.fromValue(status.m().value()));
    }

    public static boolean g(Status status) {
        if (f(status) && !status.m().equals(Status.Code.ABORTED)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public y a(y.a aVar) {
        return new y(this.f19207d, this.f19206c, this.f19205b, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z b(z.a aVar) {
        return new z(this.f19207d, this.f19206c, this.f19205b, aVar);
    }

    o c(com.google.firebase.firestore.core.l lVar, AsyncQueue asyncQueue, qc.a<qc.j> aVar, qc.a<String> aVar2, Context context, wc.k kVar) {
        return new o(asyncQueue, context, aVar, aVar2, lVar, kVar);
    }
}
