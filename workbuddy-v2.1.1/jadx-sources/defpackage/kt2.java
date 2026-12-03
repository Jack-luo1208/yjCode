package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kt2 extends lt2 {
    public static kt2 a(String str, Context context, mt2[] mt2VarArr) {
        StringBuilder q = st2.q("couldn't find DSO to load: ", str, "\n\texisting SO sources: ");
        for (int i = 0; i < mt2VarArr.length; i++) {
            q.append("\n\t\tSoSource ");
            q.append(i);
            q.append(": ");
            q.append(mt2VarArr[i].toString());
        }
        if (context != null) {
            q.append("\n\tNative lib dir: ");
            q.append(context.getApplicationInfo().nativeLibraryDir);
            q.append("\n");
        }
        return new kt2(str, q.toString());
    }
}
