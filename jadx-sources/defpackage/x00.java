package defpackage;

import android.graphics.Bitmap;
import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class x00 extends p30 {
    public final tf c;
    public final String d;
    public final qz1 e;
    public final dy0 f;
    public boolean g;
    public final a51 h;
    public int i;
    public final /* synthetic */ y00 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x00(y00 y00Var, lf lfVar, tf tfVar, int i) {
        super(lfVar);
        lfVar.getClass();
        this.j = y00Var;
        this.c = tfVar;
        this.d = "ProgressiveDecoder";
        this.e = tfVar.c;
        dy0 dy0Var = tfVar.a.g;
        dy0Var.getClass();
        this.f = dy0Var;
        this.h = new a51(y00Var.b, new v00(this, i, y00Var));
        tfVar.a(new w00(0, this));
    }

    @Override // defpackage.p30, defpackage.lf
    public final void b() {
        m(true);
        this.b.a();
    }

    @Override // defpackage.p30, defpackage.lf
    public final void d(Throwable th) {
        m(true);
        this.b.c(th);
    }

    @Override // defpackage.lf
    public final void f(int i, Object obj) {
        ed0 ed0Var = (ed0) obj;
        ir0.d0();
        boolean z = (i & 1) == 1;
        tf tfVar = this.c;
        if (z) {
            lf lfVar = this.b;
            if (ed0Var == null) {
                Object obj2 = tfVar.f.get("cached_value_found");
                ty0 ty0Var = tfVar.l;
                boolean h = a21.h(obj2, Boolean.TRUE);
                if (tfVar.e != wy0.FULL_FETCH && !h) {
                    ty0Var.t.getClass();
                }
                n70 n70Var = new n70("Encoded image is null.", 1);
                ty0Var.t.getClass();
                m(true);
                lfVar.c(n70Var);
                return;
            }
            if (!ed0Var.J()) {
                n70 n70Var2 = new n70("Encoded image is not valid.", 1);
                m(true);
                lfVar.c(n70Var2);
                return;
            }
        }
        if (o(ed0Var, i)) {
            boolean z2 = (i & 4) == 4;
            if (z || z2 || tfVar.f()) {
                this.h.c();
            }
        }
    }

    @Override // defpackage.p30, defpackage.lf
    public final void h(float f) {
        super.h(f * 0.99f);
    }

    public final gz0 j(hs hsVar, long j, hz0 hz0Var, boolean z, String str, String str2, String str3, String str4) {
        HashMap hashMap;
        Object obj;
        if (!this.e.j(this.c, "DecodeProducer")) {
            return null;
        }
        String valueOf = String.valueOf(j);
        String valueOf2 = String.valueOf(hz0Var.b);
        String valueOf3 = String.valueOf(z);
        String obj2 = (hsVar == null || (hashMap = ((kf) hsVar).h) == null || (obj = hashMap.get("non_fatal_decode_error")) == null) ? null : obj.toString();
        if (!(hsVar instanceof k10)) {
            String str5 = obj2;
            HashMap hashMap2 = new HashMap(7);
            hashMap2.put("queueTime", valueOf);
            hashMap2.put("hasGoodQuality", valueOf2);
            hashMap2.put("isFinal", valueOf3);
            hashMap2.put("encodedImageSize", str2);
            hashMap2.put("imageFormat", str);
            hashMap2.put("requestedImageSize", str3);
            hashMap2.put("sampleSize", str4);
            if (str5 != null) {
                hashMap2.put("non_fatal_decode_error", str5);
            }
            return new gz0(hashMap2);
        }
        Bitmap bitmap = ((k10) hsVar).l;
        if (bitmap == null) {
            w82.r("Required value was null.");
            return null;
        }
        String str6 = obj2;
        String str7 = bitmap.getWidth() + "x" + bitmap.getHeight();
        HashMap hashMap3 = new HashMap(8);
        hashMap3.put("bitmapSize", str7);
        hashMap3.put("queueTime", valueOf);
        hashMap3.put("hasGoodQuality", valueOf2);
        hashMap3.put("isFinal", valueOf3);
        hashMap3.put("encodedImageSize", str2);
        hashMap3.put("imageFormat", str);
        hashMap3.put("requestedImageSize", str3);
        hashMap3.put("sampleSize", str4);
        int byteCount = bitmap.getByteCount();
        StringBuilder sb = new StringBuilder();
        sb.append(byteCount);
        hashMap3.put("byteCount", sb.toString());
        if (str6 != null) {
            hashMap3.put("non_fatal_decode_error", str6);
        }
        return new gz0(hashMap3);
    }

    public abstract int k(ed0 ed0Var);

    public abstract hz0 l();

    public final void m(boolean z) {
        ed0 ed0Var;
        synchronized (this) {
            if (z) {
                if (!this.g) {
                    this.b.g(1.0f);
                    this.g = true;
                    a51 a51Var = this.h;
                    synchronized (a51Var) {
                        ed0Var = a51Var.e;
                        a51Var.e = null;
                        a51Var.f = 0;
                    }
                    ed0.j(ed0Var);
                }
            }
        }
    }

    public final void n(ed0 ed0Var, hs hsVar, int i) {
        tf tfVar = this.c;
        ed0Var.L();
        tfVar.h("encoded_width", Integer.valueOf(ed0Var.l));
        tf tfVar2 = this.c;
        ed0Var.L();
        tfVar2.h("encoded_height", Integer.valueOf(ed0Var.m));
        this.c.h("encoded_size", Integer.valueOf(ed0Var.u()));
        tf tfVar3 = this.c;
        ed0Var.L();
        tfVar3.h("image_color_space", ed0Var.q);
        if (hsVar instanceof k10) {
            Bitmap bitmap = ((k10) hsVar).l;
            this.c.h("bitmap_config", String.valueOf(bitmap != null ? bitmap.getConfig() : null));
        }
        this.c.h("last_scan_num", Integer.valueOf(i));
        if (hsVar != null) {
            ((kf) hsVar).b(this.c.f);
        }
    }

    public abstract boolean o(ed0 ed0Var, int i);
}
