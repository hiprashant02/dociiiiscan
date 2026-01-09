package androidx.camera.core.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
/* compiled from: ConvergenceUtils.java */
/* loaded from: classes.dex */
public class i0 {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<CameraCaptureMetaData$AfState> f2970a = Collections.unmodifiableSet(EnumSet.of(CameraCaptureMetaData$AfState.PASSIVE_FOCUSED, CameraCaptureMetaData$AfState.PASSIVE_NOT_FOCUSED, CameraCaptureMetaData$AfState.LOCKED_FOCUSED, CameraCaptureMetaData$AfState.LOCKED_NOT_FOCUSED));

    /* renamed from: b  reason: collision with root package name */
    private static final Set<CameraCaptureMetaData$AwbState> f2971b = Collections.unmodifiableSet(EnumSet.of(CameraCaptureMetaData$AwbState.CONVERGED, CameraCaptureMetaData$AwbState.UNKNOWN));

    /* renamed from: c  reason: collision with root package name */
    private static final Set<CameraCaptureMetaData$AeState> f2972c;

    /* renamed from: d  reason: collision with root package name */
    private static final Set<CameraCaptureMetaData$AeState> f2973d;

    static {
        CameraCaptureMetaData$AeState cameraCaptureMetaData$AeState = CameraCaptureMetaData$AeState.CONVERGED;
        CameraCaptureMetaData$AeState cameraCaptureMetaData$AeState2 = CameraCaptureMetaData$AeState.FLASH_REQUIRED;
        CameraCaptureMetaData$AeState cameraCaptureMetaData$AeState3 = CameraCaptureMetaData$AeState.UNKNOWN;
        Set<CameraCaptureMetaData$AeState> unmodifiableSet = Collections.unmodifiableSet(EnumSet.of(cameraCaptureMetaData$AeState, cameraCaptureMetaData$AeState2, cameraCaptureMetaData$AeState3));
        f2972c = unmodifiableSet;
        EnumSet copyOf = EnumSet.copyOf((Collection) unmodifiableSet);
        copyOf.remove(cameraCaptureMetaData$AeState2);
        copyOf.remove(cameraCaptureMetaData$AeState3);
        f2973d = Collections.unmodifiableSet(copyOf);
    }

    public static boolean a(o oVar, boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        if (oVar.j() != CameraCaptureMetaData$AfMode.OFF && oVar.j() != CameraCaptureMetaData$AfMode.UNKNOWN && !f2970a.contains(oVar.h())) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (oVar.g() == CameraCaptureMetaData$AeMode.OFF) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z10 ? !(z12 || f2972c.contains(oVar.k())) : !(z12 || f2973d.contains(oVar.k()))) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (oVar.e() == CameraCaptureMetaData$AwbMode.OFF) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (!z14 && !f2971b.contains(oVar.i())) {
            z15 = false;
        } else {
            z15 = true;
        }
        androidx.camera.core.n1.a("ConvergenceUtils", "checkCaptureResult, AE=" + oVar.k() + " AF =" + oVar.h() + " AWB=" + oVar.i());
        if (!z11 || !z13 || !z15) {
            return false;
        }
        return true;
    }
}
