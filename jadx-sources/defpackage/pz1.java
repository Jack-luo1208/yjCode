package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pz1 {
    public final mt0 a;
    public final ey0 b;
    public final uz1 c;
    public final h90 d;
    public final boolean e;
    public final lf0 f;
    public final ContentResolver g;
    public final Resources h;
    public final AssetManager i;
    public final jp0 j;
    public final sy2 k;
    public final jp0 l;
    public final vl1 m;
    public final h10 n;
    public final px1 o;
    public final tw2 p;
    public final int q;
    public final ty0 r;

    public pz1(Context context, mt0 mt0Var, x10 x10Var, uz1 uz1Var, h90 h90Var, boolean z, l lVar, jp0 jp0Var, vl1 vl1Var, jp0 jp0Var2, u70 u70Var, h10 h10Var, px1 px1Var, tw2 tw2Var, ty0 ty0Var) {
        context.getClass();
        x10Var.getClass();
        uz1Var.getClass();
        h90Var.getClass();
        lVar.getClass();
        u70Var.getClass();
        h10Var.getClass();
        tw2Var.getClass();
        ty0Var.getClass();
        this.a = mt0Var;
        this.b = x10Var;
        this.c = uz1Var;
        this.d = h90Var;
        this.e = z;
        this.f = lVar;
        ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
        contentResolver.getClass();
        this.g = contentResolver;
        Resources resources = context.getApplicationContext().getResources();
        resources.getClass();
        this.h = resources;
        AssetManager assets = context.getApplicationContext().getAssets();
        assets.getClass();
        this.i = assets;
        this.j = jp0Var;
        this.m = vl1Var;
        this.l = jp0Var2;
        this.k = u70Var;
        this.n = h10Var;
        this.o = px1Var;
        new ms1();
        new ms1();
        this.q = 2048;
        this.p = tw2Var;
        this.r = ty0Var;
    }

    public final ji2 a(oz1 oz1Var, boolean z, ez0 ez0Var) {
        ExecutorService executorService = (ExecutorService) ((l) this.f).k;
        ez0Var.getClass();
        return new ji2(executorService, this.j, oz1Var, z, ez0Var);
    }
}
