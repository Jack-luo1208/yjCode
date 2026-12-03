package com.facebook.react.bridge;

import com.facebook.yoga.YogaValue;
import defpackage.oj3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/facebook/react/bridge/DimensionPropConverter;", "", "<init>", "()V", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DimensionPropConverter {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0007¨\u0006\u0007"}, d2 = {"Lcom/facebook/react/bridge/DimensionPropConverter$Companion;", "", "<init>", "()V", "getDimension", "Lcom/facebook/yoga/YogaValue;", "value", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final YogaValue getDimension(Object value) {
            if (value == null) {
                return null;
            }
            boolean z = value instanceof Double;
            oj3 oj3Var = oj3.POINT;
            if (z) {
                return new YogaValue((float) ((Number) value).doubleValue(), oj3Var);
            }
            if (!(value instanceof String)) {
                throw new JSApplicationCausedNativeException("DimensionValue: the value must be a number or string.");
            }
            String str = (String) value;
            return "undefined".equals(str) ? YogaValue.c : "auto".equals(str) ? YogaValue.d : str.endsWith("%") ? new YogaValue(Float.parseFloat(str.substring(0, str.length() - 1)), oj3.PERCENT) : new YogaValue(Float.parseFloat(str), oj3Var);
        }
    }

    public static final YogaValue getDimension(Object obj) {
        return INSTANCE.getDimension(obj);
    }
}
