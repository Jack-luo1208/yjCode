package com.swmansion.reanimated.css;

import android.graphics.drawable.Drawable;
import android.view.View;
import defpackage.f00;
import defpackage.fu;
import defpackage.mi;
import defpackage.qi1;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"Lcom/swmansion/reanimated/css/BorderColorAccess;", "Lcom/swmansion/reanimated/css/ColorAccess;", "<init>", "()V", "read", "", "view", "Landroid/view/View;", "(Landroid/view/View;)Ljava/lang/Integer;", "write", "", "color", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
final class BorderColorAccess implements ColorAccess {
    public static final BorderColorAccess INSTANCE = new BorderColorAccess();

    private BorderColorAccess() {
    }

    @Override // com.swmansion.reanimated.css.ColorAccess
    public Integer read(View view) {
        Integer num;
        view.getClass();
        Drawable background = view.getBackground();
        fu fuVar = background instanceof fu ? (fu) background : null;
        mi miVar = fuVar != null ? fuVar.m : null;
        if (miVar == null) {
            return null;
        }
        Integer[] numArr = miVar.f;
        return Integer.valueOf((numArr == null || (num = numArr[0]) == null) ? -16777216 : num.intValue());
    }

    @Override // com.swmansion.reanimated.css.ColorAccess
    public void write(View view, int color) {
        view.getClass();
        f00.b0(view, qi1.i, Integer.valueOf(color));
    }
}
