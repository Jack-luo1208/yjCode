package defpackage;

import android.graphics.Rect;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ta2 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final Rect h;
    public boolean i = false;
    public int j = 0;
    public int k = 0;
    public final /* synthetic */ va2 l;

    public ta2(va2 va2Var) {
        this.l = va2Var;
        f73.H(va2Var.getContext().getApplicationContext());
        this.h = new Rect();
    }

    public static WritableMap a(double d, double d2, double d3, double d4) {
        WritableMap createMap = Arguments.createMap();
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putDouble("height", d4);
        createMap2.putDouble("screenX", d2);
        createMap2.putDouble("width", d3);
        createMap2.putDouble("screenY", d);
        createMap.putMap("endCoordinates", createMap2);
        createMap.putString("easing", "keyboard");
        createMap.putDouble("duration", 0.0d);
        return createMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0137  */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onGlobalLayout() {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta2.onGlobalLayout():void");
    }
}
