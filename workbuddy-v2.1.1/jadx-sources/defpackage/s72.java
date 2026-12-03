package defpackage;

import ai.workbuddy.mobile.R;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class s72 {
    public static final ArrayList a = new ArrayList();
    public static final HashMap b = new HashMap();

    public static final View a(View view, String str) {
        Object tag = view.getTag(R.id.view_tag_native_id);
        if (a21.h(tag instanceof String ? (String) tag : null, str)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.getClass();
                View a2 = a(childAt, str);
                if (a2 != null) {
                    return a2;
                }
            }
        }
        return null;
    }
}
