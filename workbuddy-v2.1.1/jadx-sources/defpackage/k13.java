package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class k13 extends h13 {
    public final Runnable j;

    public k13(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.j = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.j.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.j;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(f00.I(runnable));
        sb.append(", ");
        sb.append(this.h);
        sb.append(", ");
        return st2.n(sb, this.i ? "Blocking" : "Non-blocking", ']');
    }
}
