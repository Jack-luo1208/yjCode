package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xe {
    public static final xe h;
    public static final xe i;
    public static final xe j;
    public static final xe k;
    public static final /* synthetic */ xe[] l;

    static {
        xe xeVar = new xe("Repeat", 0);
        h = xeVar;
        xe xeVar2 = new xe("Space", 1);
        i = xeVar2;
        xe xeVar3 = new xe("Round", 2);
        j = xeVar3;
        xe xeVar4 = new xe("NoRepeat", 3);
        k = xeVar4;
        l = new xe[]{xeVar, xeVar2, xeVar3, xeVar4};
    }

    public static xe valueOf(String str) {
        return (xe) Enum.valueOf(xe.class, str);
    }

    public static xe[] values() {
        return (xe[]) l.clone();
    }
}
