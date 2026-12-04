package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t implements Runnable {
    public final /* synthetic */ boolean h;
    public final /* synthetic */ uz i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ v k;

    public t(v vVar, boolean z, uz uzVar, boolean z2) {
        this.k = vVar;
        this.h = z;
        this.i = uzVar;
        this.j = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.h;
        uz uzVar = this.i;
        v vVar = this.k;
        if (z) {
            uzVar.b(vVar);
        } else if (this.j) {
            uzVar.c(vVar);
        } else {
            uzVar.d(vVar);
        }
    }
}
