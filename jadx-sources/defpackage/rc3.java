package defpackage;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class rc3 {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static ew b(View view, ew ewVar) {
        ContentInfo m = ewVar.a.m();
        Objects.requireNonNull(m);
        ContentInfo performReceiveContent = view.performReceiveContent(m);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == m ? ewVar : new ew(new tw2(performReceiveContent));
    }
}
