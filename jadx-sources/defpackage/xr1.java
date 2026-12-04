package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xr1 implements i11 {
    public final /* synthetic */ String a;
    public final /* synthetic */ ReactApplicationContext b;
    public final /* synthetic */ int c;

    public xr1(String str, ReactApplicationContext reactApplicationContext, int i) {
        this.a = str;
        this.b = reactApplicationContext;
        this.c = i;
    }

    @Override // defpackage.i11
    public final xi2 a(zd2 zd2Var) {
        xi2 b = zd2Var.b(zd2Var.f);
        yi2 yi2Var = b.o;
        if (yi2Var == null) {
            w82.r("Required value was null.");
            return null;
        }
        e02 e02Var = new e02(yi2Var, new yr1(this.a, this.b, this.c));
        wi2 m = b.m();
        m.g = e02Var;
        return m.a();
    }
}
