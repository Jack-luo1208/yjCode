package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ii2 extends p30 {
    public final boolean c;
    public final ez0 d;
    public final tf e;
    public boolean f;
    public final a51 g;
    public final /* synthetic */ ji2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii2(ji2 ji2Var, lf lfVar, tf tfVar, boolean z, ez0 ez0Var) {
        super(lfVar);
        this.h = ji2Var;
        this.f = false;
        this.e = tfVar;
        tfVar.a.getClass();
        this.c = z;
        this.d = ez0Var;
        this.g = new a51(ji2Var.a, new uz1(5, this));
        tfVar.a(new tw0(this, lfVar, 3, false));
    }

    @Override // defpackage.lf
    public final void f(int i, Object obj) {
        char c;
        boolean z;
        ed0 ed0Var = (ed0) obj;
        if (this.f) {
            return;
        }
        boolean z2 = (i & 1) == 1;
        lf lfVar = this.b;
        if (ed0Var == null) {
            if (z2) {
                lfVar.e(1, null);
                return;
            }
            return;
        }
        ed0Var.L();
        gy0 gy0Var = ed0Var.i;
        tf tfVar = this.e;
        xy0 xy0Var = tfVar.a;
        dz0 createImageTranscoder = this.d.createImageTranscoder(gy0Var, this.c);
        createImageTranscoder.getClass();
        ed0Var.L();
        if (ed0Var.i == gy0.c) {
            c = 3;
        } else {
            ed0Var.L();
            c = 2;
            if (createImageTranscoder.d(ed0Var.i)) {
                ak2 ak2Var = xy0Var.i;
                ak2Var.getClass();
                if (f51.b(ak2Var, ed0Var) == 0) {
                    if (ak2Var.a != -2) {
                        fz0 fz0Var = f51.a;
                        ed0Var.L();
                        z = fz0Var.contains(Integer.valueOf(ed0Var.k));
                    } else {
                        ed0Var.k = 0;
                        z = false;
                    }
                    if (!z && !createImageTranscoder.f(ed0Var, xy0Var.i, xy0Var.h)) {
                        ed0Var.L();
                        createImageTranscoder.e(ed0Var.i);
                    }
                }
                c = 1;
            }
        }
        if (z2 || c != 3) {
            if (c == 1) {
                a51 a51Var = this.g;
                if (a51Var.e(ed0Var, i)) {
                    if (z2 || tfVar.f()) {
                        a51Var.c();
                        return;
                    }
                    return;
                }
                return;
            }
            if (gy0Var == z10.a || gy0Var == z10.k) {
                xy0Var.i.getClass();
                ed0Var.L();
                if (ed0Var.j != 0) {
                    ed0Var.L();
                    if (ed0Var.j != -1 && (ed0Var = ed0.b(ed0Var)) != null) {
                        ed0Var.j = 0;
                    }
                }
            } else {
                int i2 = xy0Var.i.a;
                if (i2 != -1 && i2 != -2) {
                    if (i2 == -1) {
                        w82.r("Rotation is set to use EXIF");
                        return;
                    } else {
                        ed0Var = ed0.b(ed0Var);
                        if (ed0Var != null) {
                            ed0Var.j = i2;
                        }
                    }
                }
            }
            lfVar.e(i, ed0Var);
        }
    }

    public final gz0 j(ed0 ed0Var, ki2 ki2Var, f4 f4Var, String str) {
        String str2;
        long j;
        tf tfVar = this.e;
        if (!tfVar.c.j(tfVar, "ResizeAndRotateProducer")) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        ed0Var.L();
        sb.append(ed0Var.l);
        sb.append("x");
        ed0Var.L();
        sb.append(ed0Var.m);
        String sb2 = sb.toString();
        if (ki2Var != null) {
            str2 = ki2Var.a + "x" + ki2Var.b;
        } else {
            str2 = "Unspecified";
        }
        HashMap hashMap = new HashMap();
        ed0Var.L();
        hashMap.put("Image format", String.valueOf(ed0Var.i));
        hashMap.put("Original size", sb2);
        hashMap.put("Requested size", str2);
        a51 a51Var = this.g;
        synchronized (a51Var) {
            j = a51Var.i - a51Var.h;
        }
        hashMap.put("queueTime", String.valueOf(j));
        hashMap.put("Transcoder id", str);
        hashMap.put("Transcoding result", String.valueOf(f4Var));
        return new gz0(hashMap);
    }
}
