package defpackage;

import android.util.SparseArray;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class il0 implements rh, je2 {
    public static final String[] i = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};
    public int h;

    public /* synthetic */ il0(int i2) {
        this.h = i2;
    }

    @Override // defpackage.rh
    public void a() {
    }

    @Override // defpackage.rh
    public void b() {
    }

    @Override // defpackage.rh
    public void c(d10 d10Var, qh qhVar, ph phVar, int i2) {
        d10 d10Var2;
        qh qhVar2;
        ph phVar2;
        d10Var.getClass();
        int i3 = this.h;
        int i4 = 1;
        if (1 > i3) {
            return;
        }
        while (true) {
            int z = (i2 + i4) % phVar.c.z();
            wg0.a.getClass();
            if (js1.k(2)) {
                wg0.l(il0.class, "Preparing frame %d, last drawn: %d", Integer.valueOf(z), Integer.valueOf(i2));
            }
            int hashCode = (phVar.hashCode() * 31) + z;
            synchronized (((SparseArray) d10Var.m)) {
                if (((SparseArray) d10Var.m).get(hashCode) != null) {
                    wg0.n("Already scheduled decode job for frame %d", Integer.valueOf(z), d10.class);
                } else if (qhVar.a(z)) {
                    wg0.n("Frame %d is cached already.", Integer.valueOf(z), d10.class);
                } else {
                    d10Var2 = d10Var;
                    qhVar2 = qhVar;
                    phVar2 = phVar;
                    c10 c10Var = new c10(d10Var2, phVar2, qhVar2, z, hashCode);
                    ((SparseArray) d10Var2.m).put(hashCode, c10Var);
                    ((m20) ((gq2) d10Var2.l)).execute(c10Var);
                }
                d10Var2 = d10Var;
                qhVar2 = qhVar;
                phVar2 = phVar;
            }
            if (i4 == i3) {
                return;
            }
            i4++;
            d10Var = d10Var2;
            phVar = phVar2;
            qhVar = qhVar2;
        }
    }

    @Override // defpackage.rh
    public j10 d(int i2, int i3, int i4) {
        return null;
    }

    @Override // defpackage.rh
    public void e(int i2, int i3) {
    }

    public void f(String str, String str2) {
        str.getClass();
        int i2 = this.h;
        if (str2 == null) {
            wg0.v("BridgelessReact", "ReactHost{%d}.%s", Integer.valueOf(i2), str);
        } else {
            wg0.v("BridgelessReact", "ReactHost{%d}.%s: %s", Integer.valueOf(i2), str, str2);
        }
    }

    public int g(int i2) {
        int i3 = this.h;
        int i4 = i2 % i3;
        Integer valueOf = Integer.valueOf(i4);
        if (valueOf.intValue() < 0) {
            valueOf = null;
        }
        return valueOf != null ? valueOf.intValue() : i4 + i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x009d, code lost:
    
        r2 = (defpackage.cf) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009f, code lost:
    
        android.util.Log.e("SoLoader", "Preparing BackupSoSource for the first time BackupSoSource");
        r2.d(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b8, code lost:
    
        r8 = r10.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b9, code lost:
    
        if (r1 >= r8) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bb, code lost:
    
        r9 = r10[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bf, code lost:
    
        if ((r9 instanceof defpackage.k70) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c4, code lost:
    
        if ((r9 instanceof defpackage.cf) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c7, code lost:
    
        ((defpackage.k70) r9).b |= 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ce, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d2, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d3, code lost:
    
        android.util.Log.e("SoLoader", "Encountered an exception while reunpacking BackupSoSource BackupSoSource for library " + r0 + ": ", r8);
     */
    @Override // defpackage.je2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean i(java.lang.UnsatisfiedLinkError r9, defpackage.mt2[] r10) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.il0.i(java.lang.UnsatisfiedLinkError, mt2[]):boolean");
    }
}
