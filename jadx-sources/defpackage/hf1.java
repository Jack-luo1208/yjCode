package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hf1 {
    private static final /* synthetic */ hf1[] $VALUES;
    public static final ff1 Companion;
    public static final hf1 ON_ANY;
    public static final hf1 ON_CREATE;
    public static final hf1 ON_DESTROY;
    public static final hf1 ON_PAUSE;
    public static final hf1 ON_RESUME;
    public static final hf1 ON_START;
    public static final hf1 ON_STOP;

    static {
        hf1 hf1Var = new hf1("ON_CREATE", 0);
        ON_CREATE = hf1Var;
        hf1 hf1Var2 = new hf1("ON_START", 1);
        ON_START = hf1Var2;
        hf1 hf1Var3 = new hf1("ON_RESUME", 2);
        ON_RESUME = hf1Var3;
        hf1 hf1Var4 = new hf1("ON_PAUSE", 3);
        ON_PAUSE = hf1Var4;
        hf1 hf1Var5 = new hf1("ON_STOP", 4);
        ON_STOP = hf1Var5;
        hf1 hf1Var6 = new hf1("ON_DESTROY", 5);
        ON_DESTROY = hf1Var6;
        hf1 hf1Var7 = new hf1("ON_ANY", 6);
        ON_ANY = hf1Var7;
        $VALUES = new hf1[]{hf1Var, hf1Var2, hf1Var3, hf1Var4, hf1Var5, hf1Var6, hf1Var7};
        Companion = new ff1();
    }

    public static hf1 valueOf(String str) {
        return (hf1) Enum.valueOf(hf1.class, str);
    }

    public static hf1[] values() {
        return (hf1[]) $VALUES.clone();
    }

    public final if1 a() {
        switch (gf1.a[ordinal()]) {
            case 1:
            case 2:
                return if1.j;
            case 3:
            case 4:
                return if1.k;
            case BinaryTag.DOUBLE /* 5 */:
                return if1.l;
            case BinaryTag.LIST /* 6 */:
                return if1.h;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
