package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class pp2 {
    public static final np2 a = new np2(new byte[0], 0, 0, false, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i = 0; i < highestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(np2 np2Var) {
        np2Var.getClass();
        if (np2Var.f != null || np2Var.g != null) {
            ya.i("Failed requirement.");
            return;
        }
        if (np2Var.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (b - 1))];
        np2 np2Var2 = a;
        np2 np2Var3 = (np2) atomicReference.getAndSet(np2Var2);
        if (np2Var3 == np2Var2) {
            return;
        }
        int i = np2Var3 != null ? np2Var3.c : 0;
        if (i >= 65536) {
            atomicReference.set(np2Var3);
            return;
        }
        np2Var.f = np2Var3;
        np2Var.b = 0;
        np2Var.c = i + 8192;
        atomicReference.set(np2Var);
    }

    public static final np2 b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (b - 1))];
        np2 np2Var = a;
        np2 np2Var2 = (np2) atomicReference.getAndSet(np2Var);
        if (np2Var2 == np2Var) {
            return new np2();
        }
        if (np2Var2 == null) {
            atomicReference.set(null);
            return new np2();
        }
        atomicReference.set(np2Var2.f);
        np2Var2.f = null;
        np2Var2.c = 0;
        return np2Var2;
    }
}
