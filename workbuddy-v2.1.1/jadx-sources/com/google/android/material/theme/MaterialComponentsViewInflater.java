package com.google.android.material.theme;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.button.MaterialButton;
import defpackage.a42;
import defpackage.a8;
import defpackage.c8;
import defpackage.dl1;
import defpackage.e8;
import defpackage.f00;
import defpackage.n9;
import defpackage.na;
import defpackage.pa3;
import defpackage.rk1;
import defpackage.va;
import defpackage.vk1;
import defpackage.xj1;
import defpackage.zk2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class MaterialComponentsViewInflater extends va {
    @Override // defpackage.va
    public final a8 a(Context context, AttributeSet attributeSet) {
        return new xj1(context, attributeSet);
    }

    @Override // defpackage.va
    public final c8 b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // defpackage.va
    public final e8 c(Context context, AttributeSet attributeSet) {
        return new rk1(context, attributeSet);
    }

    @Override // defpackage.va
    public final n9 d(Context context, AttributeSet attributeSet) {
        vk1 vk1Var = new vk1(zk2.K(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = vk1Var.getContext();
        TypedArray Y = pa3.Y(context2, attributeSet, a42.w, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (Y.hasValue(0)) {
            vk1Var.setButtonTintList(f00.D(context2, Y, 0));
        }
        vk1Var.m = Y.getBoolean(1, false);
        Y.recycle();
        return vk1Var;
    }

    @Override // defpackage.va
    public final na e(Context context, AttributeSet attributeSet) {
        dl1 dl1Var = new dl1(zk2.K(context, attributeSet, android.R.attr.textViewStyle, 0), attributeSet, android.R.attr.textViewStyle);
        Context context2 = dl1Var.getContext();
        if (pa3.k0(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = a42.A;
            TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
            int i = dl1.i(context2, obtainStyledAttributes, 1, 2);
            obtainStyledAttributes.recycle();
            if (i == -1) {
                TypedArray obtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
                int resourceId = obtainStyledAttributes2.getResourceId(0, -1);
                obtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray obtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, a42.z);
                    int i2 = dl1.i(dl1Var.getContext(), obtainStyledAttributes3, 2, 4);
                    obtainStyledAttributes3.recycle();
                    if (i2 >= 0) {
                        dl1Var.setLineHeight(i2);
                    }
                }
            }
        }
        return dl1Var;
    }
}
