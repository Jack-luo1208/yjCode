package defpackage;

import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public interface wx0 extends xx0 {
    void addView(View view, View view2, int i);

    View getChildAt(View view, int i);

    int getChildCount(View view);

    default void removeAllViews(View view) {
        view.getClass();
        UiThreadUtil.assertOnUiThread();
        int childCount = getChildCount(view);
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                return;
            } else {
                removeViewAt(view, childCount);
            }
        }
    }

    void removeViewAt(View view, int i);
}
