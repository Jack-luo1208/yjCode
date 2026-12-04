package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class js0 {

    /* JADX INFO: Fake field, exist only in values array */
    js0 EF5;
    public static final /* synthetic */ js0[] i = {new js0("Function", 0), new js0("SuspendFunction", 1), new js0("KFunction", 2), new js0("KSuspendFunction", 3), new js0("UNKNOWN", 4)};
    public static final ls1 h = new ls1(19);

    public static js0 valueOf(String str) {
        return (js0) Enum.valueOf(js0.class, str);
    }

    public static js0[] values() {
        return (js0[]) i.clone();
    }
}
