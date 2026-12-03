package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hq2 {
    public static final hq2 i;
    public static final /* synthetic */ hq2[] j;
    public static final /* synthetic */ nd0 k;
    public final int h;

    static {
        hq2 hq2Var = new hq2("Undefined", 0, 1);
        hq2 hq2Var2 = new hq2("Null", 1, 2);
        hq2 hq2Var3 = new hq2("Boolean", 2, 3);
        hq2 hq2Var4 = new hq2("Number", 3, 4);
        hq2 hq2Var5 = new hq2("BigInt", 4, 5);
        hq2 hq2Var6 = new hq2("String", 5, 6);
        hq2 hq2Var7 = new hq2("Object", 6, 7);
        hq2 hq2Var8 = new hq2("Array", 7, 8);
        hq2 hq2Var9 = new hq2("Map", 8, 9);
        hq2 hq2Var10 = new hq2("Set", 9, 10);
        hq2 hq2Var11 = new hq2("Worklet", 10, 11);
        i = hq2Var11;
        hq2[] hq2VarArr = {hq2Var, hq2Var2, hq2Var3, hq2Var4, hq2Var5, hq2Var6, hq2Var7, hq2Var8, hq2Var9, hq2Var10, hq2Var11, new hq2("RemoteFunction", 11, 12), new hq2("Handle", 12, 13), new hq2("HostObject", 13, 14), new hq2("HostFunction", 14, 15), new hq2("ArrayBuffer", 15, 16), new hq2("TurboModuleLike", 16, 17), new hq2("Import", 17, 18), new hq2("Synchronizable", 18, 19), new hq2("Custom", 19, 20)};
        j = hq2VarArr;
        k = new nd0(hq2VarArr);
    }

    public hq2(String str, int i2, int i3) {
        this.h = i3;
    }

    public static hq2 valueOf(String str) {
        return (hq2) Enum.valueOf(hq2.class, str);
    }

    public static hq2[] values() {
        return (hq2[]) j.clone();
    }
}
