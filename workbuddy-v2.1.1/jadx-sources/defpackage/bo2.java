package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bo2 extends me0 {
    public static final my1 o = new my1(3);
    public float e;
    public float f;
    public float g;
    public float h;
    public int i;
    public int j;
    public int k;
    public int l;
    public co2 m;
    public long n;

    @Override // defpackage.me0
    public final boolean a() {
        return this.m == co2.k;
    }

    @Override // defpackage.me0
    public final WritableMap h() {
        WritableMap createMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("top", 0.0d);
        readableMapBuilder.put("bottom", 0.0d);
        readableMapBuilder.put("left", 0.0d);
        readableMapBuilder.put("right", 0.0d);
        WritableMap createMap2 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(createMap2);
        readableMapBuilder2.put("x", jo0.b0(this.e));
        readableMapBuilder2.put("y", jo0.b0(this.f));
        WritableMap createMap3 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder3 = new ReadableMapBuilder(createMap3);
        readableMapBuilder3.put("width", jo0.b0(this.i));
        readableMapBuilder3.put("height", jo0.b0(this.j));
        WritableMap createMap4 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder4 = new ReadableMapBuilder(createMap4);
        readableMapBuilder4.put("width", jo0.b0(this.k));
        readableMapBuilder4.put("height", jo0.b0(this.l));
        WritableMap createMap5 = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder5 = new ReadableMapBuilder(createMap5);
        readableMapBuilder5.put("x", jo0.b0(this.g));
        readableMapBuilder5.put("y", jo0.b0(this.h));
        WritableMap createMap6 = Arguments.createMap();
        createMap6.putMap("contentInset", createMap);
        createMap6.putMap("contentOffset", createMap2);
        createMap6.putMap("contentSize", createMap3);
        createMap6.putMap("layoutMeasurement", createMap4);
        createMap6.putMap("velocity", createMap5);
        createMap6.putInt("target", this.b);
        createMap6.putDouble("timestamp", this.n);
        createMap6.putBoolean("responderIgnoreScroll", !ir0.d.shouldTriggerResponderTransferOnScrollAndroid());
        return createMap6;
    }

    @Override // defpackage.me0
    public final String i() {
        co2 co2Var = this.m;
        f73.i(co2Var);
        co2.h.getClass();
        return js1.i(co2Var);
    }

    @Override // defpackage.me0
    public final void k() {
        try {
            o.a(this);
        } catch (IllegalStateException e) {
            ReactSoftExceptionLogger.logSoftException("bo2", e);
        }
    }
}
