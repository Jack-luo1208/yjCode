package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class xp2 {
    public static final kc0 b;
    public static final kc0 c;
    public static final kc0 d;
    public static final kc0 e;
    public static final int a = fr0.J(100, 12, "kotlinx.coroutines.semaphore.maxSpinCycles");
    public static final int f = fr0.J(16, 12, "kotlinx.coroutines.semaphore.segmentSize");

    static {
        int i = 2;
        b = new kc0("PERMIT", i);
        c = new kc0("TAKEN", i);
        d = new kc0("BROKEN", i);
        e = new kc0("CANCELLED", i);
    }
}
