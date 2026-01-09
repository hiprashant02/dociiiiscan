package com.google.firebase.firestore;

import android.util.SparseArray;
import com.google.firebase.FirebaseException;
/* loaded from: classes2.dex */
public class FirebaseFirestoreException extends FirebaseException {

    /* renamed from: a  reason: collision with root package name */
    private final Code f18643a;

    /* loaded from: classes2.dex */
    public enum Code {
        OK(0),
        CANCELLED(1),
        UNKNOWN(2),
        INVALID_ARGUMENT(3),
        DEADLINE_EXCEEDED(4),
        NOT_FOUND(5),
        ALREADY_EXISTS(6),
        PERMISSION_DENIED(7),
        RESOURCE_EXHAUSTED(8),
        FAILED_PRECONDITION(9),
        ABORTED(10),
        OUT_OF_RANGE(11),
        UNIMPLEMENTED(12),
        INTERNAL(13),
        UNAVAILABLE(14),
        DATA_LOSS(15),
        UNAUTHENTICATED(16);
        
        private static final SparseArray<Code> STATUS_LIST = buildStatusList();
        private final int value;

        Code(int i10) {
            this.value = i10;
        }

        private static SparseArray<Code> buildStatusList() {
            Code[] values;
            SparseArray<Code> sparseArray = new SparseArray<>();
            for (Code code : values()) {
                Code code2 = sparseArray.get(code.value());
                if (code2 == null) {
                    sparseArray.put(code.value(), code);
                } else {
                    throw new IllegalStateException("Code value duplication between " + code2 + "&" + code.name());
                }
            }
            return sparseArray;
        }

        public static Code fromValue(int i10) {
            return STATUS_LIST.get(i10, UNKNOWN);
        }

        public int value() {
            return this.value;
        }
    }

    public FirebaseFirestoreException(String str, Code code) {
        super(str);
        xc.n.c(str, "Provided message must not be null.");
        xc.b.d(code != Code.OK, "A FirebaseFirestoreException should never be thrown for OK", new Object[0]);
        this.f18643a = (Code) xc.n.c(code, "Provided code must not be null.");
    }

    public FirebaseFirestoreException(String str, Code code, Throwable th2) {
        super(str, th2);
        xc.n.c(str, "Provided message must not be null.");
        xc.b.d(code != Code.OK, "A FirebaseFirestoreException should never be thrown for OK", new Object[0]);
        this.f18643a = (Code) xc.n.c(code, "Provided code must not be null.");
    }
}
