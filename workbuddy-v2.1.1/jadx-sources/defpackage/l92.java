package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.views.text.PreparedLayout;
import com.facebook.react.views.text.PreparedLayoutTextView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class l92 extends ClickableSpan implements sb2 {
    public final int h;

    public l92(int i) {
        this.h = i;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        view.getClass();
        Context context = view.getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        PreparedLayout preparedLayout = view instanceof PreparedLayoutTextView ? ((PreparedLayoutTextView) view).getPreparedLayout() : view instanceof pc2 ? ((pc2) view).getPreparedLayout() : null;
        if (preparedLayout == null) {
            return;
        }
        a21.x(reactContext).a(new z90(a21.C(reactContext), preparedLayout.d[this.h], 28));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
    }
}
