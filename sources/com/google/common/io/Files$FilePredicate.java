package com.google.common.io;

import com.google.common.base.p;
import java.io.File;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
abstract class Files$FilePredicate implements p<File> {
    public static final Files$FilePredicate IS_DIRECTORY = new AnonymousClass1("IS_DIRECTORY", 0);
    public static final Files$FilePredicate IS_FILE = new AnonymousClass2("IS_FILE", 1);
    private static final /* synthetic */ Files$FilePredicate[] $VALUES = $values();

    /* renamed from: com.google.common.io.Files$FilePredicate$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass1 extends Files$FilePredicate {
        AnonymousClass1(String str, int i10) {
            super(str, i10, null);
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Files.isDirectory()";
        }

        @Override // com.google.common.io.Files$FilePredicate
        public boolean apply(File file) {
            return file.isDirectory();
        }
    }

    /* renamed from: com.google.common.io.Files$FilePredicate$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass2 extends Files$FilePredicate {
        AnonymousClass2(String str, int i10) {
            super(str, i10, null);
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Files.isFile()";
        }

        @Override // com.google.common.io.Files$FilePredicate
        public boolean apply(File file) {
            return file.isFile();
        }
    }

    private static /* synthetic */ Files$FilePredicate[] $values() {
        return new Files$FilePredicate[]{IS_DIRECTORY, IS_FILE};
    }

    private Files$FilePredicate(String str, int i10) {
    }

    public static Files$FilePredicate valueOf(String str) {
        return (Files$FilePredicate) Enum.valueOf(Files$FilePredicate.class, str);
    }

    public static Files$FilePredicate[] values() {
        return (Files$FilePredicate[]) $VALUES.clone();
    }

    public abstract /* synthetic */ boolean apply(Object obj);

    /* synthetic */ Files$FilePredicate(String str, int i10, b bVar) {
        this(str, i10);
    }
}
