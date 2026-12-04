package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jl2 extends nd1 {
    public final float[] d;
    public final float[] e;

    public jl2() {
        int[] iArr = je3.a;
        this.d = new float[9];
        this.e = new float[9];
        for (int i = 0; i < 9; i++) {
            this.d[i] = Float.NaN;
            this.e[i] = Float.NaN;
        }
    }

    @Override // defpackage.nd1
    @ra2(names = {"margin", "marginVertical", "marginHorizontal", "marginStart", "marginEnd", "marginTop", "marginBottom", "marginLeft", "marginRight"})
    public void setMargins(int i, Dynamic dynamic) {
        dynamic.getClass();
        this.e[je3.b[i]] = dynamic.getType() == ReadableType.Number ? (float) dynamic.asDouble() : Float.NaN;
        super.setMargins(i, dynamic);
    }

    @Override // defpackage.nd1
    @ra2(names = {"padding", "paddingVertical", "paddingHorizontal", "paddingStart", "paddingEnd", "paddingTop", "paddingBottom", "paddingLeft", "paddingRight"})
    public void setPaddings(int i, Dynamic dynamic) {
        dynamic.getClass();
        this.d[je3.b[i]] = dynamic.getType() == ReadableType.Number ? (float) dynamic.asDouble() : Float.NaN;
        super.setPaddings(i, dynamic);
    }
}
