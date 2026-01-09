package com.ironsource;

import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
/* loaded from: classes4.dex */
public final class ll {

    /* renamed from: a  reason: collision with root package name */
    private final String f25198a;

    /* renamed from: b  reason: collision with root package name */
    private final int f25199b;

    public ll(String str, int i10) {
        this.f25198a = str;
        this.f25199b = i10;
    }

    private final String b() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        kotlin.jvm.internal.r.f(stackTrace, "stackTrace");
        String a10 = a(stackTrace, 6);
        String b10 = b(stackTrace, 6);
        kotlin.jvm.internal.j0 j0Var = kotlin.jvm.internal.j0.f48060a;
        String format = String.format("%s %s", Arrays.copyOf(new Object[]{a10, b10}, 2));
        kotlin.jvm.internal.r.f(format, "format(format, *args)");
        return format;
    }

    public final int a() {
        return this.f25199b;
    }

    public final String c() {
        boolean z10;
        String str = this.f25198a;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return b();
        }
        return b() + " - " + this.f25198a;
    }

    private final String a(StackTraceElement[] stackTraceElementArr, int i10) {
        List j10;
        boolean Q;
        List j11;
        boolean z10;
        boolean z11;
        if (stackTraceElementArr.length > i10) {
            String className = stackTraceElementArr[i10].getClassName();
            kotlin.jvm.internal.r.f(className, "stackTrace[depth]\n              .className");
            List<String> d10 = new kotlin.text.h("\\.").d(className, 0);
            if (!d10.isEmpty()) {
                ListIterator<String> listIterator = d10.listIterator(d10.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() == 0) {
                        z11 = true;
                        continue;
                    } else {
                        z11 = false;
                        continue;
                    }
                    if (!z11) {
                        j10 = yj.z.d0(d10, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            j10 = yj.r.j();
            String[] strArr = (String[]) j10.toArray(new String[0]);
            String str = strArr[strArr.length - 1];
            Q = kotlin.text.x.Q(str, "$", false, 2, null);
            if (Q) {
                List<String> d11 = new kotlin.text.h("\\$").d(str, 0);
                if (!d11.isEmpty()) {
                    ListIterator<String> listIterator2 = d11.listIterator(d11.size());
                    while (listIterator2.hasPrevious()) {
                        if (listIterator2.previous().length() == 0) {
                            z10 = true;
                            continue;
                        } else {
                            z10 = false;
                            continue;
                        }
                        if (!z10) {
                            j11 = yj.z.d0(d11, listIterator2.nextIndex() + 1);
                            break;
                        }
                    }
                }
                j11 = yj.r.j();
                return ((String[]) j11.toArray(new String[0]))[0];
            }
            return str;
        }
        return "";
    }

    private final String b(StackTraceElement[] stackTraceElementArr, int i10) {
        List j10;
        boolean Q;
        boolean Q2;
        int i11;
        List j11;
        String[] strArr;
        boolean z10;
        List j12;
        boolean z11;
        boolean z12;
        if (stackTraceElementArr.length > i10) {
            String className = stackTraceElementArr[i10].getClassName();
            kotlin.jvm.internal.r.f(className, "stackTrace[depth]\n              .className");
            List<String> d10 = new kotlin.text.h("\\.").d(className, 0);
            if (!d10.isEmpty()) {
                ListIterator<String> listIterator = d10.listIterator(d10.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() == 0) {
                        z12 = true;
                        continue;
                    } else {
                        z12 = false;
                        continue;
                    }
                    if (!z12) {
                        j10 = yj.z.d0(d10, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            j10 = yj.r.j();
            String[] strArr2 = (String[]) j10.toArray(new String[0]);
            String str = strArr2[strArr2.length - 1];
            Q = kotlin.text.x.Q(str, "$", false, 2, null);
            if (Q) {
                List<String> d11 = new kotlin.text.h("\\$").d(str, 0);
                if (!d11.isEmpty()) {
                    ListIterator<String> listIterator2 = d11.listIterator(d11.size());
                    while (listIterator2.hasPrevious()) {
                        if (listIterator2.previous().length() == 0) {
                            z11 = true;
                            continue;
                        } else {
                            z11 = false;
                            continue;
                        }
                        if (!z11) {
                            j12 = yj.z.d0(d11, listIterator2.nextIndex() + 1);
                            break;
                        }
                    }
                }
                j12 = yj.r.j();
                return ((String[]) j12.toArray(new String[0]))[1] + '.' + stackTraceElementArr[i10].getMethodName();
            }
            String methodName = stackTraceElementArr[i10].getMethodName();
            kotlin.jvm.internal.r.f(methodName, "stackTrace[depth].methodName");
            Q2 = kotlin.text.x.Q(methodName, "$", false, 2, null);
            if (!Q2 || stackTraceElementArr.length <= (i11 = i10 + 1)) {
                String methodName2 = stackTraceElementArr[i10].getMethodName();
                kotlin.jvm.internal.r.f(methodName2, "stackTrace[depth].methodName");
                return methodName2;
            }
            String className2 = stackTraceElementArr[i11].getClassName();
            kotlin.jvm.internal.r.f(className2, "stackTrace[depth + 1]\n                .className");
            List<String> d12 = new kotlin.text.h("\\$").d(className2, 0);
            if (!d12.isEmpty()) {
                ListIterator<String> listIterator3 = d12.listIterator(d12.size());
                while (listIterator3.hasPrevious()) {
                    if (listIterator3.previous().length() == 0) {
                        z10 = true;
                        continue;
                    } else {
                        z10 = false;
                        continue;
                    }
                    if (!z10) {
                        j11 = yj.z.d0(d12, listIterator3.nextIndex() + 1);
                        break;
                    }
                }
            }
            j11 = yj.r.j();
            if (((String[]) j11.toArray(new String[0])).length <= 1) {
                String methodName3 = stackTraceElementArr[i11].getMethodName();
                kotlin.jvm.internal.r.f(methodName3, "{\n              stackTra….methodName\n            }");
                return methodName3;
            }
            return strArr[1] + '.' + stackTraceElementArr[i11].getMethodName();
        }
        return "";
    }
}
