package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f80 extends Exception {
    public final Throwable h;

    public f80(Throwable th, xx xxVar, vx vxVar) {
        super("Coroutine dispatcher " + xxVar + " threw an exception, context = " + vxVar, th);
        this.h = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.h;
    }
}
