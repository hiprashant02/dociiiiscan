package org.opencv.core;

import vo.a;
import vo.e;
/* loaded from: classes5.dex */
public class Mat {

    /* renamed from: a  reason: collision with root package name */
    public final long f49931a;

    public Mat(long j10) {
        if (j10 != 0) {
            this.f49931a = j10;
            return;
        }
        throw new UnsupportedOperationException("Native object address is NULL");
    }

    private static native void locateROI_0(long j10, double[] dArr, double[] dArr2);

    public static Mat n(e eVar, int i10) {
        return new Mat(n_ones(eVar.f54033a, eVar.f54034b, i10));
    }

    private static native String nDump(long j10);

    private static native double[] nGet(long j10, int i10, int i11);

    private static native int nGetB(long j10, int i10, int i11, int i12, byte[] bArr);

    private static native int nGetD(long j10, int i10, int i11, int i12, double[] dArr);

    private static native int nGetF(long j10, int i10, int i11, int i12, float[] fArr);

    private static native int nGetI(long j10, int i10, int i11, int i12, int[] iArr);

    private static native int nGetS(long j10, int i10, int i11, int i12, short[] sArr);

    private static native int nPutB(long j10, int i10, int i11, int i12, byte[] bArr);

    private static native int nPutD(long j10, int i10, int i11, int i12, double[] dArr);

    private static native int nPutF(long j10, int i10, int i11, int i12, float[] fArr);

    private static native int nPutI(long j10, int i10, int i11, int i12, int[] iArr);

    private static native int nPutS(long j10, int i10, int i11, int i12, short[] sArr);

    private static native long n_Mat();

    private static native long n_Mat(double d10, double d11, int i10);

    private static native long n_Mat(double d10, double d11, int i10, double d12, double d13, double d14, double d15);

    private static native long n_Mat(int i10, int i11, int i12);

    private static native long n_Mat(int i10, int i11, int i12, double d10, double d11, double d12, double d13);

    private static native long n_Mat(long j10, int i10, int i11);

    private static native long n_Mat(long j10, int i10, int i11, int i12, int i13);

    private static native long n_adjustROI(long j10, int i10, int i11, int i12, int i13);

    private static native void n_assignTo(long j10, long j11);

    private static native void n_assignTo(long j10, long j11, int i10);

    private static native int n_channels(long j10);

    private static native int n_checkVector(long j10, int i10);

    private static native int n_checkVector(long j10, int i10, int i11);

    private static native int n_checkVector(long j10, int i10, int i11, boolean z10);

    private static native long n_clone(long j10);

    private static native long n_col(long j10, int i10);

    private static native long n_colRange(long j10, int i10, int i11);

    private static native int n_cols(long j10);

    private static native void n_convertTo(long j10, long j11, int i10);

    private static native void n_convertTo(long j10, long j11, int i10, double d10);

    private static native void n_convertTo(long j10, long j11, int i10, double d10, double d11);

    private static native void n_copyTo(long j10, long j11);

    private static native void n_copyTo(long j10, long j11, long j12);

    private static native void n_create(long j10, double d10, double d11, int i10);

    private static native void n_create(long j10, int i10, int i11, int i12);

    private static native long n_cross(long j10, long j11);

    private static native long n_dataAddr(long j10);

    private static native void n_delete(long j10);

    private static native int n_depth(long j10);

    private static native long n_diag(long j10);

    private static native long n_diag(long j10, int i10);

    private static native int n_dims(long j10);

    private static native double n_dot(long j10, long j11);

    private static native long n_elemSize(long j10);

    private static native long n_elemSize1(long j10);

    private static native boolean n_empty(long j10);

    private static native long n_eye(double d10, double d11, int i10);

    private static native long n_eye(int i10, int i11, int i12);

    private static native long n_inv(long j10);

    private static native long n_inv(long j10, int i10);

    private static native boolean n_isContinuous(long j10);

    private static native boolean n_isSubmatrix(long j10);

    private static native long n_mul(long j10, long j11);

    private static native long n_mul(long j10, long j11, double d10);

    private static native long n_ones(double d10, double d11, int i10);

    private static native long n_ones(int i10, int i11, int i12);

    private static native void n_push_back(long j10, long j11);

    private static native void n_release(long j10);

    private static native long n_reshape(long j10, int i10);

    private static native long n_reshape(long j10, int i10, int i11);

    private static native long n_row(long j10, int i10);

    private static native long n_rowRange(long j10, int i10, int i11);

    private static native int n_rows(long j10);

    private static native long n_setTo(long j10, double d10, double d11, double d12, double d13);

    private static native long n_setTo(long j10, double d10, double d11, double d12, double d13, long j11);

    private static native long n_setTo(long j10, long j11);

    private static native long n_setTo(long j10, long j11, long j12);

    private static native double[] n_size(long j10);

    private static native long n_step1(long j10);

    private static native long n_step1(long j10, int i10);

    private static native long n_submat(long j10, int i10, int i11, int i12, int i13);

    private static native long n_submat_rr(long j10, int i10, int i11, int i12, int i13);

    private static native long n_t(long j10);

    private static native long n_total(long j10);

    private static native int n_type(long j10);

    private static native long n_zeros(double d10, double d11, int i10);

    private static native long n_zeros(int i10, int i11, int i12);

    public static Mat y(e eVar, int i10) {
        return new Mat(n_zeros(eVar.f54033a, eVar.f54034b, i10));
    }

    public int a() {
        return n_channels(this.f49931a);
    }

    /* renamed from: b */
    public Mat clone() {
        return new Mat(n_clone(this.f49931a));
    }

    public int c() {
        return n_cols(this.f49931a);
    }

    public void d(Mat mat, int i10, double d10) {
        n_convertTo(this.f49931a, mat.f49931a, i10, d10);
    }

    public void e(int i10, int i11, int i12) {
        n_create(this.f49931a, i10, i11, i12);
    }

    public long f() {
        return n_dataAddr(this.f49931a);
    }

    protected void finalize() {
        n_delete(this.f49931a);
        super.finalize();
    }

    public boolean g() {
        return n_empty(this.f49931a);
    }

    public int h(int i10, int i11, float[] fArr) {
        int length;
        int w10 = w();
        if (fArr != null && fArr.length % a.h(w10) == 0) {
            if (a.i(w10) == 5) {
                return nGetF(this.f49931a, i10, i11, fArr.length, fArr);
            }
            throw new UnsupportedOperationException("Mat data type is not compatible: " + w10);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Provided data element number (");
        if (fArr == null) {
            length = 0;
        } else {
            length = fArr.length;
        }
        sb2.append(length);
        sb2.append(") should be multiple of the Mat channels count (");
        sb2.append(a.h(w10));
        sb2.append(")");
        throw new UnsupportedOperationException(sb2.toString());
    }

    public int i(int i10, int i11, int[] iArr) {
        int length;
        int w10 = w();
        if (iArr != null && iArr.length % a.h(w10) == 0) {
            if (a.i(w10) == 4) {
                return nGetI(this.f49931a, i10, i11, iArr.length, iArr);
            }
            throw new UnsupportedOperationException("Mat data type is not compatible: " + w10);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Provided data element number (");
        if (iArr == null) {
            length = 0;
        } else {
            length = iArr.length;
        }
        sb2.append(length);
        sb2.append(") should be multiple of the Mat channels count (");
        sb2.append(a.h(w10));
        sb2.append(")");
        throw new UnsupportedOperationException(sb2.toString());
    }

    public long j() {
        return this.f49931a;
    }

    public int k() {
        return t();
    }

    public boolean l() {
        return n_isContinuous(this.f49931a);
    }

    public boolean m() {
        return n_isSubmatrix(this.f49931a);
    }

    public int o(int i10, int i11, byte[] bArr) {
        int length;
        int w10 = w();
        if (bArr != null && bArr.length % a.h(w10) == 0) {
            if (a.i(w10) != 0 && a.i(w10) != 1) {
                throw new UnsupportedOperationException("Mat data type is not compatible: " + w10);
            }
            return nPutB(this.f49931a, i10, i11, bArr.length, bArr);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Provided data element number (");
        if (bArr == null) {
            length = 0;
        } else {
            length = bArr.length;
        }
        sb2.append(length);
        sb2.append(") should be multiple of the Mat channels count (");
        sb2.append(a.h(w10));
        sb2.append(")");
        throw new UnsupportedOperationException(sb2.toString());
    }

    public int p(int i10, int i11, double... dArr) {
        int length;
        int w10 = w();
        if (dArr != null && dArr.length % a.h(w10) == 0) {
            return nPutD(this.f49931a, i10, i11, dArr.length, dArr);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Provided data element number (");
        if (dArr == null) {
            length = 0;
        } else {
            length = dArr.length;
        }
        sb2.append(length);
        sb2.append(") should be multiple of the Mat channels count (");
        sb2.append(a.h(w10));
        sb2.append(")");
        throw new UnsupportedOperationException(sb2.toString());
    }

    public int q(int i10, int i11, float[] fArr) {
        int length;
        int w10 = w();
        if (fArr != null && fArr.length % a.h(w10) == 0) {
            if (a.i(w10) == 5) {
                return nPutF(this.f49931a, i10, i11, fArr.length, fArr);
            }
            throw new UnsupportedOperationException("Mat data type is not compatible: " + w10);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Provided data element number (");
        if (fArr == null) {
            length = 0;
        } else {
            length = fArr.length;
        }
        sb2.append(length);
        sb2.append(") should be multiple of the Mat channels count (");
        sb2.append(a.h(w10));
        sb2.append(")");
        throw new UnsupportedOperationException(sb2.toString());
    }

    public int r(int i10, int i11, int[] iArr) {
        int length;
        int w10 = w();
        if (iArr != null && iArr.length % a.h(w10) == 0) {
            if (a.i(w10) == 4) {
                return nPutI(this.f49931a, i10, i11, iArr.length, iArr);
            }
            throw new UnsupportedOperationException("Mat data type is not compatible: " + w10);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Provided data element number (");
        if (iArr == null) {
            length = 0;
        } else {
            length = iArr.length;
        }
        sb2.append(length);
        sb2.append(") should be multiple of the Mat channels count (");
        sb2.append(a.h(w10));
        sb2.append(")");
        throw new UnsupportedOperationException(sb2.toString());
    }

    public void s() {
        n_release(this.f49931a);
    }

    public int t() {
        return n_rows(this.f49931a);
    }

    public String toString() {
        return "Mat [ " + t() + "*" + c() + "*" + a.k(w()) + ", isCont=" + l() + ", isSubmat=" + m() + ", nativeObj=0x" + Long.toHexString(this.f49931a) + ", dataAddr=0x" + Long.toHexString(f()) + " ]";
    }

    public e u() {
        return new e(n_size(this.f49931a));
    }

    public Mat v(int i10, int i11, int i12, int i13) {
        return new Mat(n_submat_rr(this.f49931a, i10, i11, i12, i13));
    }

    public int w() {
        return n_type(this.f49931a);
    }

    public int x() {
        return c();
    }

    public Mat() {
        this.f49931a = n_Mat();
    }

    public Mat(int i10, int i11, int i12) {
        this.f49931a = n_Mat(i10, i11, i12);
    }
}
