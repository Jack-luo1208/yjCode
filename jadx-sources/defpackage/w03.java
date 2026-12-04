package defpackage;

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w03 {
    public static final /* synthetic */ v91[] k;
    public final v23 a;
    public final jr0 b;
    public Drawable f;
    public boolean g;
    public Drawable i;
    public final v03 c = new v03(this, 0);
    public final v03 d = new v03(this);
    public final v03 e = new v03(this, 2);
    public final k02 h = new k02();
    public x03 j = x03.i;

    static {
        cp1 cp1Var = new cp1(w03.class, "drawableResourceName", "getDrawableResourceName()Ljava/lang/String;", 0);
        bh2 bh2Var = ah2.a;
        k = new v91[]{bh2Var.d(cp1Var), jv1.c(w03.class, "tinting", "getTinting()Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenIconTinting;", 0, bh2Var), jv1.c(w03.class, "imageUri", "getImageUri()Ljava/lang/String;", 0, bh2Var)};
    }

    public w03(v23 v23Var, jr0 jr0Var) {
        this.a = v23Var;
        this.b = jr0Var;
    }

    public final void a() {
        this.j = b();
        Drawable drawable = this.i;
        if (drawable == null) {
            drawable = null;
        } else if (b() == x03.k) {
            drawable = new ns1(drawable);
        }
        if (drawable != this.f) {
            this.f = drawable;
            this.b.invoke();
        }
    }

    public final x03 b() {
        v91 v91Var = k[1];
        v03 v03Var = this.d;
        v03Var.getClass();
        v91Var.getClass();
        return (x03) v03Var.a;
    }

    public final void c() {
        if (this.g) {
            this.g = false;
            v91[] v91VarArr = k;
            v91VarArr[0].getClass();
            String str = (String) this.c.a;
            v91 v91Var = v91VarArr[2];
            v03 v03Var = this.e;
            v03Var.getClass();
            v91Var.getClass();
            this.h.a(this.a, str, (String) v03Var.a, new q(20, this));
        }
    }
}
