package io.github.expo.modules.v2.binary;

import defpackage.jv1;
import defpackage.us;
import defpackage.w82;
import defpackage.ya;
import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.kolibri.binary.ListHeader;
import io.github.expo.modules.v2.jsi.JavaScriptObject;
import io.github.expo.modules.v2.jsi.JavaScriptValue;
import io.github.expo.modules.v2.records.Record;
import io.github.expo.modules.v2.records.RecordRegistry;
import io.github.expo.modules.v2.records.RecordType;
import io.github.expo.modules.v2.records.SchemaId;
import io.github.expo.modules.v2.records.readers.BufferRecordReader;
import io.github.expo.modules.v2.records.writers.BufferRecordWriter;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0013\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u00152\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002¢\u0006\u0002\u0010\u001aJ\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\b\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010!\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\"H\u0002¢\u0006\u0004\b#\u0010$J7\u0010%\u001a\"\u0012\u0004\u0012\u00020'\u0012\u0006\u0012\u0004\u0018\u00010\u00010&j\u0010\u0012\u0004\u0012\u00020'\u0012\u0006\u0012\u0004\u0018\u00010\u0001`(2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b,\u0010\n¨\u0006-"}, d2 = {"Lio/github/expo/modules/v2/binary/BinaryValueCodec;", "", "<init>", "()V", "writeDynamic", "", "buf", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "value", "writeDynamic-uOnPpUM$react_release", "(Ljava/nio/ByteBuffer;Ljava/lang/Object;)V", "readDynamic", "readDynamic-R_h_rCc$react_release", "(Ljava/nio/ByteBuffer;)Ljava/lang/Object;", "writeDynamicList", "list", "", "writeDynamicList-uOnPpUM", "(Ljava/nio/ByteBuffer;Ljava/util/List;)V", "readDynamicList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "readDynamicList-R_h_rCc", "(Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;", "dynamicScalarTagOf", "", "(Ljava/util/List;)Ljava/lang/Integer;", "(Ljava/lang/Object;)Ljava/lang/Integer;", "writeDynamicScalar", "scalarTag", "writeDynamicScalar-i6ZDxrg", "(Ljava/nio/ByteBuffer;Ljava/lang/Object;I)V", "writeDynamicMap", "map", "", "writeDynamicMap-uOnPpUM", "(Ljava/nio/ByteBuffer;Ljava/util/Map;)V", "readDynamicMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "readDynamicMap-R_h_rCc", "(Ljava/nio/ByteBuffer;)Ljava/util/HashMap;", "writeDynamicExternalSchema", "writeDynamicExternalSchema-uOnPpUM", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BinaryValueCodec {
    public static final BinaryValueCodec INSTANCE = new BinaryValueCodec();

    private BinaryValueCodec() {
    }

    private final Integer dynamicScalarTagOf(Object value) {
        if (value instanceof Double) {
            return 5;
        }
        if (value instanceof Integer) {
            return 2;
        }
        if (value instanceof Long) {
            return 3;
        }
        if (value instanceof Float) {
            return 4;
        }
        return value instanceof Boolean ? 0 : null;
    }

    private final Integer dynamicScalarTagOf(List<?> list) {
        Integer dynamicScalarTagOf;
        Integer dynamicScalarTagOf2;
        Object k0 = us.k0(list);
        if (k0 == null || (dynamicScalarTagOf = dynamicScalarTagOf(k0)) == null) {
            return null;
        }
        int intValue = dynamicScalarTagOf.intValue();
        if (list.isEmpty()) {
            return dynamicScalarTagOf;
        }
        for (Object obj : list) {
            if (obj == null || (dynamicScalarTagOf2 = INSTANCE.dynamicScalarTagOf(obj)) == null || dynamicScalarTagOf2.intValue() != intValue) {
                return null;
            }
        }
        return dynamicScalarTagOf;
    }

    /* renamed from: readDynamicList-R_h_rCc, reason: not valid java name */
    private final ArrayList<Object> m104readDynamicListR_h_rCc(ByteBuffer buf) {
        ListHeader m31getListHeaderimpl = BinaryBuffer.m31getListHeaderimpl(buf);
        int count = m31getListHeaderimpl.getCount();
        int elementTag = m31getListHeaderimpl.getElementTag();
        ArrayList<Object> arrayList = new ArrayList<>(count);
        int i = 0;
        if (elementTag == 0) {
            while (i < count) {
                arrayList.add(Boolean.valueOf(BinaryBuffer.m16getBooleanimpl(buf)));
                i++;
            }
        } else if (elementTag == 255) {
            while (i < count) {
                arrayList.add(INSTANCE.m110readDynamicR_h_rCc$react_release(buf));
                i++;
            }
        } else if (elementTag == 2) {
            int[] m29getIntsimpl = BinaryBuffer.m29getIntsimpl(buf, count);
            int length = m29getIntsimpl.length;
            while (i < length) {
                arrayList.add(Integer.valueOf(m29getIntsimpl[i]));
                i++;
            }
        } else if (elementTag == 3) {
            long[] m34getLongsimpl = BinaryBuffer.m34getLongsimpl(buf, count);
            int length2 = m34getLongsimpl.length;
            while (i < length2) {
                arrayList.add(Long.valueOf(m34getLongsimpl[i]));
                i++;
            }
        } else if (elementTag == 4) {
            float[] m26getFloatsimpl = BinaryBuffer.m26getFloatsimpl(buf, count);
            int length3 = m26getFloatsimpl.length;
            while (i < length3) {
                arrayList.add(Float.valueOf(m26getFloatsimpl[i]));
                i++;
            }
        } else {
            if (elementTag != 5) {
                w82.r(jv1.d(elementTag, "Unknown list element tag: "));
                return null;
            }
            double[] m22getDoublesimpl = BinaryBuffer.m22getDoublesimpl(buf, count);
            int length4 = m22getDoublesimpl.length;
            while (i < length4) {
                arrayList.add(Double.valueOf(m22getDoublesimpl[i]));
                i++;
            }
        }
        return arrayList;
    }

    /* renamed from: readDynamicMap-R_h_rCc, reason: not valid java name */
    private final HashMap<String, Object> m105readDynamicMapR_h_rCc(ByteBuffer buf) {
        int m35getMapSizeimpl = BinaryBuffer.m35getMapSizeimpl(buf);
        HashMap<String, Object> hashMap = new HashMap<>(((m35getMapSizeimpl * 4) / 3) + 1);
        for (int i = 0; i < m35getMapSizeimpl; i++) {
            hashMap.put(BinaryBuffer.m38getStringimpl(buf), INSTANCE.m110readDynamicR_h_rCc$react_release(buf));
        }
        return hashMap;
    }

    /* renamed from: writeDynamicExternalSchema-uOnPpUM, reason: not valid java name */
    private final void m106writeDynamicExternalSchemauOnPpUM(ByteBuffer buf, Object value) {
        RecordType<?> typeFor$react_release = RecordRegistry.INSTANCE.typeFor$react_release(value.getClass());
        if (typeFor$react_release == null) {
            ya.i(jv1.g("No external schema registered for ", value.getClass().getName(), "; annotate the class with @io.github.expo.modules.v2.Record, or call RecordRegistry.register before the payload encode begins"));
            return;
        }
        BinaryBuffer.m50putExternalSchemaHeaderWPjWIpM(buf, typeFor$react_release.m175getSchemaIdGvrSWAs());
        typeFor$react_release.getAnyCodec().encode((Record) value, new BufferRecordWriter(buf, null));
    }

    /* renamed from: writeDynamicList-uOnPpUM, reason: not valid java name */
    private final void m107writeDynamicListuOnPpUM(ByteBuffer buf, List<?> list) {
        Integer dynamicScalarTagOf = dynamicScalarTagOf(list);
        if (dynamicScalarTagOf == null) {
            BinaryBuffer.m57putListHeadercwiCPus(buf, list.size(), 255);
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                m111writeDynamicuOnPpUM$react_release(buf, it.next());
            }
            return;
        }
        BinaryBuffer.m57putListHeadercwiCPus(buf, list.size(), dynamicScalarTagOf.intValue());
        for (Object obj : list) {
            obj.getClass();
            m109writeDynamicScalari6ZDxrg(buf, obj, dynamicScalarTagOf.intValue());
        }
    }

    /* renamed from: writeDynamicMap-uOnPpUM, reason: not valid java name */
    private final void m108writeDynamicMapuOnPpUM(ByteBuffer buf, Map<?, ?> map) {
        BinaryBuffer.m61putMapHeaderWPjWIpM(buf, map.size());
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (!(key instanceof String)) {
                ya.i("Cannot binary-encode a Map with non-String key");
                return;
            } else {
                BinaryBuffer.m62putStringWPjWIpM(buf, (String) key);
                m111writeDynamicuOnPpUM$react_release(buf, value);
            }
        }
    }

    /* renamed from: writeDynamicScalar-i6ZDxrg, reason: not valid java name */
    private final void m109writeDynamicScalari6ZDxrg(ByteBuffer buf, Object value, int scalarTag) {
        if (scalarTag == 0) {
            value.getClass();
            BinaryBuffer.m43putBooleanWPjWIpM(buf, ((Boolean) value).booleanValue());
            return;
        }
        if (scalarTag == 2) {
            value.getClass();
            BinaryBuffer.m54putIntWPjWIpM(buf, ((Integer) value).intValue());
            return;
        }
        if (scalarTag == 3) {
            value.getClass();
            BinaryBuffer.m58putLongWPjWIpM(buf, ((Long) value).longValue());
        } else if (scalarTag == 4) {
            value.getClass();
            BinaryBuffer.m51putFloatWPjWIpM(buf, ((Float) value).floatValue());
        } else if (scalarTag != 5) {
            w82.r(jv1.d(scalarTag, "Not a bulk-run element tag: "));
        } else {
            value.getClass();
            BinaryBuffer.m47putDoubleWPjWIpM(buf, ((Double) value).doubleValue());
        }
    }

    /* renamed from: readDynamic-R_h_rCc$react_release, reason: not valid java name */
    public final Object m110readDynamicR_h_rCc$react_release(ByteBuffer buf) {
        buf.getClass();
        int m39getTagimpl = BinaryBuffer.m39getTagimpl(buf);
        DefaultConstructorMarker defaultConstructorMarker = null;
        switch (m39getTagimpl) {
            case 0:
                return Boolean.valueOf(BinaryBuffer.m16getBooleanimpl(buf));
            case 1:
                return BinaryBuffer.m38getStringimpl(buf);
            case 2:
                return Integer.valueOf(BinaryBuffer.m27getIntimpl(buf));
            case 3:
                return Long.valueOf(BinaryBuffer.m32getLongimpl(buf));
            case 4:
                return Float.valueOf(BinaryBuffer.m24getFloatimpl(buf));
            case BinaryTag.DOUBLE /* 5 */:
                return Double.valueOf(BinaryBuffer.m20getDoubleimpl(buf));
            case BinaryTag.LIST /* 6 */:
                return m104readDynamicListR_h_rCc(buf);
            case BinaryTag.MAP /* 7 */:
                return m105readDynamicMapR_h_rCc(buf);
            case 8:
                return null;
            case 9:
                return BinaryBuffer.m18getByteArrayimpl(buf);
            case 10:
                return RecordRegistry.INSTANCE.m171typeForvoaxQT4$react_release(SchemaId.m177constructorimpl(BinaryBuffer.m23getExternalSchemaIdimpl(buf))).getCodec().decode(new BufferRecordReader(buf, defaultConstructorMarker));
            default:
                w82.r(jv1.d(m39getTagimpl, "Unknown binary tag: "));
                return null;
        }
    }

    /* renamed from: writeDynamic-uOnPpUM$react_release, reason: not valid java name */
    public final void m111writeDynamicuOnPpUM$react_release(ByteBuffer buf, Object value) {
        buf.getClass();
        if (value == null) {
            BinaryBuffer.m10boximpl(BinaryBuffer.m71putTaggedNullBdoBPnE(buf));
            return;
        }
        if (value instanceof Boolean) {
            BinaryBuffer.m10boximpl(BinaryBuffer.m65putTaggedBooleanWPjWIpM(buf, ((Boolean) value).booleanValue()));
            return;
        }
        if (value instanceof Integer) {
            BinaryBuffer.m10boximpl(BinaryBuffer.m69putTaggedIntWPjWIpM(buf, ((Number) value).intValue()));
            return;
        }
        if (value instanceof Long) {
            BinaryBuffer.m10boximpl(BinaryBuffer.m70putTaggedLongWPjWIpM(buf, ((Number) value).longValue()));
            return;
        }
        if (value instanceof Float) {
            BinaryBuffer.m10boximpl(BinaryBuffer.m68putTaggedFloatWPjWIpM(buf, ((Number) value).floatValue()));
            return;
        }
        if (value instanceof Double) {
            BinaryBuffer.m10boximpl(BinaryBuffer.m67putTaggedDoubleWPjWIpM(buf, ((Number) value).doubleValue()));
            return;
        }
        if (value instanceof String) {
            BinaryBuffer.m10boximpl(BinaryBuffer.m72putTaggedStringWPjWIpM(buf, (String) value));
            return;
        }
        if (value instanceof List) {
            m107writeDynamicListuOnPpUM(buf, (List) value);
            return;
        }
        if (value instanceof Map) {
            m108writeDynamicMapuOnPpUM(buf, (Map) value);
            return;
        }
        if (value instanceof double[]) {
            double[] dArr = (double[]) value;
            BinaryBuffer.m10boximpl(BinaryBuffer.m49putDoublesWPjWIpM(BinaryBuffer.m57putListHeadercwiCPus(buf, dArr.length, 5), dArr));
            return;
        }
        if (value instanceof int[]) {
            int[] iArr = (int[]) value;
            BinaryBuffer.m10boximpl(BinaryBuffer.m56putIntsWPjWIpM(BinaryBuffer.m57putListHeadercwiCPus(buf, iArr.length, 2), iArr));
            return;
        }
        if (value instanceof long[]) {
            long[] jArr = (long[]) value;
            BinaryBuffer.m10boximpl(BinaryBuffer.m60putLongsWPjWIpM(BinaryBuffer.m57putListHeadercwiCPus(buf, jArr.length, 3), jArr));
            return;
        }
        if (value instanceof float[]) {
            float[] fArr = (float[]) value;
            BinaryBuffer.m10boximpl(BinaryBuffer.m53putFloatsWPjWIpM(BinaryBuffer.m57putListHeadercwiCPus(buf, fArr.length, 4), fArr));
            return;
        }
        if (value instanceof boolean[]) {
            boolean[] zArr = (boolean[]) value;
            BinaryBuffer.m57putListHeadercwiCPus(buf, zArr.length, 0);
            for (boolean z : zArr) {
                BinaryBuffer.m43putBooleanWPjWIpM(buf, z);
            }
            return;
        }
        if (value instanceof byte[]) {
            BinaryBuffer.m10boximpl(BinaryBuffer.m66putTaggedByteArrayWPjWIpM(buf, (byte[]) value));
        } else {
            if ((value instanceof JavaScriptValue) || (value instanceof JavaScriptObject) || value.equals(Unit.INSTANCE)) {
                throw new SlotOnlyValueException();
            }
            m106writeDynamicExternalSchemauOnPpUM(buf, value);
        }
    }
}
