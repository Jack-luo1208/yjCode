package defpackage;

import java.util.HashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o70 implements qw {
    public final /* synthetic */ t70 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ tf c;
    public final /* synthetic */ qz1 d;
    public final /* synthetic */ lf e;
    public final /* synthetic */ p70 f;

    public o70(p70 p70Var, t70 t70Var, String str, ds2 ds2Var, tf tfVar, qz1 qz1Var, lf lfVar) {
        this.f = p70Var;
        this.a = t70Var;
        this.b = str;
        this.c = tfVar;
        this.d = qz1Var;
        this.e = lfVar;
    }

    @Override // defpackage.qw
    public final void a(j13 j13Var) {
        boolean z;
        Object obj;
        p70 p70Var = this.f;
        lf lfVar = this.e;
        qz1 qz1Var = this.d;
        tf tfVar = this.c;
        t70 t70Var = this.a;
        String str = this.b;
        if (str != null) {
        }
        if (str != null) {
            tfVar.h("disk_cache_id", str);
        }
        synchronized (j13Var.a) {
            z = j13Var.c;
        }
        if (z || (j13Var.d() && (j13Var.c() instanceof CancellationException))) {
            qz1Var.g(tfVar, "DiskCacheProducer");
            lfVar.a();
            return;
        }
        if (j13Var.d()) {
            qz1Var.i(tfVar, "DiskCacheProducer", j13Var.c(), null);
            ((p70) p70Var.d).b(lfVar, tfVar);
            return;
        }
        synchronized (j13Var.a) {
            obj = j13Var.d;
        }
        ed0 ed0Var = (ed0) obj;
        xy0 xy0Var = tfVar.a;
        if (ed0Var == null) {
            qz1Var.b(tfVar, "DiskCacheProducer", p70.c(qz1Var, tfVar, false, ed0Var == null ? 0 : ed0Var.u()));
            ((p70) p70Var.d).b(lfVar, tfVar);
            return;
        }
        HashMap hashMap = ed0Var.s;
        xy0Var.getClass();
        qz1Var.b(tfVar, "DiskCacheProducer", p70.c(qz1Var, tfVar, true, ed0Var.u()));
        qz1Var.c(tfVar, "DiskCacheProducer", true);
        tfVar.j("disk", "default");
        String str2 = (String) hashMap.get("origin_sub");
        if (str2 != null) {
            tfVar.h("origin_sub", str2);
        }
        tfVar.h("encoded_size", Integer.valueOf(ed0Var.u()));
        ed0Var.L();
        tfVar.h("encoded_width", Integer.valueOf(ed0Var.l));
        ed0Var.L();
        tfVar.h("encoded_height", Integer.valueOf(ed0Var.m));
        tfVar.h("smart_query", hashMap.get("smart_query"));
        lfVar.g(1.0f);
        lfVar.e(1, ed0Var);
        ed0Var.close();
    }
}
