package com.google.protobuf;

import com.google.protobuf.WireFormat;
import com.google.protobuf.Writer;
import com.google.protobuf.m0;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CodedOutputStreamWriter.java */
/* loaded from: classes2.dex */
public final class n implements Writer {
    private final CodedOutputStream output;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CodedOutputStreamWriter.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private n(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) c0.checkNotNull(codedOutputStream, "output");
        this.output = codedOutputStream2;
        codedOutputStream2.wrapper = this;
    }

    public static n forCodedOutput(CodedOutputStream codedOutputStream) {
        n nVar = codedOutputStream.wrapper;
        if (nVar != null) {
            return nVar;
        }
        return new n(codedOutputStream);
    }

    private <V> void writeDeterministicBooleanMapEntry(int i10, boolean z10, V v10, m0.b<Boolean, V> bVar) {
        this.output.writeTag(i10, 2);
        this.output.writeUInt32NoTag(m0.computeSerializedSize(bVar, Boolean.valueOf(z10), v10));
        m0.writeTo(this.output, bVar, Boolean.valueOf(z10), v10);
    }

    private <V> void writeDeterministicIntegerMap(int i10, m0.b<Integer, V> bVar, Map<Integer, V> map) {
        int size = map.size();
        int[] iArr = new int[size];
        int i11 = 0;
        for (Integer num : map.keySet()) {
            iArr[i11] = num.intValue();
            i11++;
        }
        Arrays.sort(iArr);
        for (int i12 = 0; i12 < size; i12++) {
            int i13 = iArr[i12];
            V v10 = map.get(Integer.valueOf(i13));
            this.output.writeTag(i10, 2);
            this.output.writeUInt32NoTag(m0.computeSerializedSize(bVar, Integer.valueOf(i13), v10));
            m0.writeTo(this.output, bVar, Integer.valueOf(i13), v10);
        }
    }

    private <V> void writeDeterministicLongMap(int i10, m0.b<Long, V> bVar, Map<Long, V> map) {
        int size = map.size();
        long[] jArr = new long[size];
        int i11 = 0;
        for (Long l10 : map.keySet()) {
            jArr[i11] = l10.longValue();
            i11++;
        }
        Arrays.sort(jArr);
        for (int i12 = 0; i12 < size; i12++) {
            long j10 = jArr[i12];
            V v10 = map.get(Long.valueOf(j10));
            this.output.writeTag(i10, 2);
            this.output.writeUInt32NoTag(m0.computeSerializedSize(bVar, Long.valueOf(j10), v10));
            m0.writeTo(this.output, bVar, Long.valueOf(j10), v10);
        }
    }

    private <K, V> void writeDeterministicMap(int i10, m0.b<K, V> bVar, Map<K, V> map) {
        switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[bVar.keyType.ordinal()]) {
            case 1:
                V v10 = map.get(Boolean.FALSE);
                if (v10 != null) {
                    writeDeterministicBooleanMapEntry(i10, false, v10, bVar);
                }
                V v11 = map.get(Boolean.TRUE);
                if (v11 != null) {
                    writeDeterministicBooleanMapEntry(i10, true, v11, bVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                writeDeterministicIntegerMap(i10, bVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                writeDeterministicLongMap(i10, bVar, map);
                return;
            case 12:
                writeDeterministicStringMap(i10, bVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + bVar.keyType);
        }
    }

    private <V> void writeDeterministicStringMap(int i10, m0.b<String, V> bVar, Map<String, V> map) {
        int size = map.size();
        String[] strArr = new String[size];
        int i11 = 0;
        for (String str : map.keySet()) {
            strArr[i11] = str;
            i11++;
        }
        Arrays.sort(strArr);
        for (int i12 = 0; i12 < size; i12++) {
            String str2 = strArr[i12];
            V v10 = map.get(str2);
            this.output.writeTag(i10, 2);
            this.output.writeUInt32NoTag(m0.computeSerializedSize(bVar, str2, v10));
            m0.writeTo(this.output, bVar, str2, v10);
        }
    }

    private void writeLazyString(int i10, Object obj) {
        if (obj instanceof String) {
            this.output.writeString(i10, (String) obj);
        } else {
            this.output.writeBytes(i10, (k) obj);
        }
    }

    @Override // com.google.protobuf.Writer
    public Writer.FieldOrder fieldOrder() {
        return Writer.FieldOrder.ASCENDING;
    }

    public int getTotalBytesWritten() {
        return this.output.getTotalBytesWritten();
    }

    @Override // com.google.protobuf.Writer
    public void writeBool(int i10, boolean z10) {
        this.output.writeBool(i10, z10);
    }

    @Override // com.google.protobuf.Writer
    public void writeBoolList(int i10, List<Boolean> list, boolean z10) {
        int i11 = 0;
        if (z10) {
            this.output.writeTag(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.computeBoolSizeNoTag(list.get(i13).booleanValue());
            }
            this.output.writeUInt32NoTag(i12);
            while (i11 < list.size()) {
                this.output.writeBoolNoTag(list.get(i11).booleanValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.output.writeBool(i10, list.get(i11).booleanValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeBytes(int i10, k kVar) {
        this.output.writeBytes(i10, kVar);
    }

    @Override // com.google.protobuf.Writer
    public void writeBytesList(int i10, List<k> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.output.writeBytes(i10, list.get(i11));
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeDouble(int i10, double d10) {
        this.output.writeDouble(i10, d10);
    }

    @Override // com.google.protobuf.Writer
    public void writeDoubleList(int i10, List<Double> list, boolean z10) {
        int i11 = 0;
        if (z10) {
            this.output.writeTag(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.computeDoubleSizeNoTag(list.get(i13).doubleValue());
            }
            this.output.writeUInt32NoTag(i12);
            while (i11 < list.size()) {
                this.output.writeDoubleNoTag(list.get(i11).doubleValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.output.writeDouble(i10, list.get(i11).doubleValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    @Deprecated
    public void writeEndGroup(int i10) {
        this.output.writeTag(i10, 4);
    }

    @Override // com.google.protobuf.Writer
    public void writeEnum(int i10, int i11) {
        this.output.writeEnum(i10, i11);
    }

    @Override // com.google.protobuf.Writer
    public void writeEnumList(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (z10) {
            this.output.writeTag(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.computeEnumSizeNoTag(list.get(i13).intValue());
            }
            this.output.writeUInt32NoTag(i12);
            while (i11 < list.size()) {
                this.output.writeEnumNoTag(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.output.writeEnum(i10, list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed32(int i10, int i11) {
        this.output.writeFixed32(i10, i11);
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed32List(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (z10) {
            this.output.writeTag(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.computeFixed32SizeNoTag(list.get(i13).intValue());
            }
            this.output.writeUInt32NoTag(i12);
            while (i11 < list.size()) {
                this.output.writeFixed32NoTag(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.output.writeFixed32(i10, list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed64(int i10, long j10) {
        this.output.writeFixed64(i10, j10);
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed64List(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (z10) {
            this.output.writeTag(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.computeFixed64SizeNoTag(list.get(i13).longValue());
            }
            this.output.writeUInt32NoTag(i12);
            while (i11 < list.size()) {
                this.output.writeFixed64NoTag(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.output.writeFixed64(i10, list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeFloat(int i10, float f10) {
        this.output.writeFloat(i10, f10);
    }

    @Override // com.google.protobuf.Writer
    public void writeFloatList(int i10, List<Float> list, boolean z10) {
        int i11 = 0;
        if (z10) {
            this.output.writeTag(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.computeFloatSizeNoTag(list.get(i13).floatValue());
            }
            this.output.writeUInt32NoTag(i12);
            while (i11 < list.size()) {
                this.output.writeFloatNoTag(list.get(i11).floatValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.output.writeFloat(i10, list.get(i11).floatValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    @Deprecated
    public void writeGroup(int i10, Object obj) {
        this.output.writeGroup(i10, (t0) obj);
    }

    @Override // com.google.protobuf.Writer
    @Deprecated
    public void writeGroupList(int i10, List<?> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            writeGroup(i10, list.get(i11));
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeInt32(int i10, int i11) {
        this.output.writeInt32(i10, i11);
    }

    @Override // com.google.protobuf.Writer
    public void writeInt32List(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (z10) {
            this.output.writeTag(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.computeInt32SizeNoTag(list.get(i13).intValue());
            }
            this.output.writeUInt32NoTag(i12);
            while (i11 < list.size()) {
                this.output.writeInt32NoTag(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.output.writeInt32(i10, list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeInt64(int i10, long j10) {
        this.output.writeInt64(i10, j10);
    }

    @Override // com.google.protobuf.Writer
    public void writeInt64List(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (z10) {
            this.output.writeTag(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.computeInt64SizeNoTag(list.get(i13).longValue());
            }
            this.output.writeUInt32NoTag(i12);
            while (i11 < list.size()) {
                this.output.writeInt64NoTag(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.output.writeInt64(i10, list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public <K, V> void writeMap(int i10, m0.b<K, V> bVar, Map<K, V> map) {
        if (this.output.isSerializationDeterministic()) {
            writeDeterministicMap(i10, bVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.output.writeTag(i10, 2);
            this.output.writeUInt32NoTag(m0.computeSerializedSize(bVar, entry.getKey(), entry.getValue()));
            m0.writeTo(this.output, bVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeMessage(int i10, Object obj) {
        this.output.writeMessage(i10, (t0) obj);
    }

    @Override // com.google.protobuf.Writer
    public void writeMessageList(int i10, List<?> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            writeMessage(i10, list.get(i11));
        }
    }

    @Override // com.google.protobuf.Writer
    public final void writeMessageSetItem(int i10, Object obj) {
        if (obj instanceof k) {
            this.output.writeRawMessageSetExtension(i10, (k) obj);
        } else {
            this.output.writeMessageSetExtension(i10, (t0) obj);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed32(int i10, int i11) {
        this.output.writeSFixed32(i10, i11);
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed32List(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (z10) {
            this.output.writeTag(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.computeSFixed32SizeNoTag(list.get(i13).intValue());
            }
            this.output.writeUInt32NoTag(i12);
            while (i11 < list.size()) {
                this.output.writeSFixed32NoTag(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.output.writeSFixed32(i10, list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed64(int i10, long j10) {
        this.output.writeSFixed64(i10, j10);
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed64List(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (z10) {
            this.output.writeTag(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.computeSFixed64SizeNoTag(list.get(i13).longValue());
            }
            this.output.writeUInt32NoTag(i12);
            while (i11 < list.size()) {
                this.output.writeSFixed64NoTag(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.output.writeSFixed64(i10, list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt32(int i10, int i11) {
        this.output.writeSInt32(i10, i11);
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt32List(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (z10) {
            this.output.writeTag(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.computeSInt32SizeNoTag(list.get(i13).intValue());
            }
            this.output.writeUInt32NoTag(i12);
            while (i11 < list.size()) {
                this.output.writeSInt32NoTag(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.output.writeSInt32(i10, list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt64(int i10, long j10) {
        this.output.writeSInt64(i10, j10);
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt64List(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (z10) {
            this.output.writeTag(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.computeSInt64SizeNoTag(list.get(i13).longValue());
            }
            this.output.writeUInt32NoTag(i12);
            while (i11 < list.size()) {
                this.output.writeSInt64NoTag(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.output.writeSInt64(i10, list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    @Deprecated
    public void writeStartGroup(int i10) {
        this.output.writeTag(i10, 3);
    }

    @Override // com.google.protobuf.Writer
    public void writeString(int i10, String str) {
        this.output.writeString(i10, str);
    }

    @Override // com.google.protobuf.Writer
    public void writeStringList(int i10, List<String> list) {
        int i11 = 0;
        if (list instanceof i0) {
            i0 i0Var = (i0) list;
            while (i11 < list.size()) {
                writeLazyString(i10, i0Var.getRaw(i11));
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.output.writeString(i10, list.get(i11));
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt32(int i10, int i11) {
        this.output.writeUInt32(i10, i11);
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt32List(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (z10) {
            this.output.writeTag(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.computeUInt32SizeNoTag(list.get(i13).intValue());
            }
            this.output.writeUInt32NoTag(i12);
            while (i11 < list.size()) {
                this.output.writeUInt32NoTag(list.get(i11).intValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.output.writeUInt32(i10, list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt64(int i10, long j10) {
        this.output.writeUInt64(i10, j10);
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt64List(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (z10) {
            this.output.writeTag(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += CodedOutputStream.computeUInt64SizeNoTag(list.get(i13).longValue());
            }
            this.output.writeUInt32NoTag(i12);
            while (i11 < list.size()) {
                this.output.writeUInt64NoTag(list.get(i11).longValue());
                i11++;
            }
            return;
        }
        while (i11 < list.size()) {
            this.output.writeUInt64(i10, list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeGroup(int i10, Object obj, l1 l1Var) {
        this.output.writeGroup(i10, (t0) obj, l1Var);
    }

    @Override // com.google.protobuf.Writer
    public void writeMessage(int i10, Object obj, l1 l1Var) {
        this.output.writeMessage(i10, (t0) obj, l1Var);
    }

    @Override // com.google.protobuf.Writer
    public void writeGroupList(int i10, List<?> list, l1 l1Var) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            writeGroup(i10, list.get(i11), l1Var);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeMessageList(int i10, List<?> list, l1 l1Var) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            writeMessage(i10, list.get(i11), l1Var);
        }
    }
}
