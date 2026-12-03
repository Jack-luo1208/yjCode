package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g23 extends j1 {
    public final TextInputLayout d;

    public g23(TextInputLayout textInputLayout) {
        this.d = textInputLayout;
    }

    @Override // defpackage.j1
    public final void d(View view, b2 b2Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = b2Var.a;
        this.a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        TextInputLayout textInputLayout = this.d;
        EditText editText = textInputLayout.getEditText();
        CharSequence text = editText != null ? editText.getText() : null;
        CharSequence hint = textInputLayout.getHint();
        CharSequence error = textInputLayout.getError();
        CharSequence placeholderText = textInputLayout.getPlaceholderText();
        int counterMaxLength = textInputLayout.getCounterMaxLength();
        CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
        boolean isEmpty = TextUtils.isEmpty(text);
        boolean isEmpty2 = TextUtils.isEmpty(hint);
        boolean z = textInputLayout.C0;
        boolean isEmpty3 = TextUtils.isEmpty(error);
        boolean z2 = (isEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
        String charSequence = !isEmpty2 ? hint.toString() : "";
        ex2 ex2Var = textInputLayout.i;
        na naVar = ex2Var.i;
        if (naVar.getVisibility() == 0) {
            accessibilityNodeInfo.setLabelFor(naVar);
            accessibilityNodeInfo.setTraversalAfter(naVar);
        } else {
            accessibilityNodeInfo.setTraversalAfter(ex2Var.k);
        }
        if (!isEmpty) {
            b2Var.q(text);
        } else if (!TextUtils.isEmpty(charSequence)) {
            b2Var.q(charSequence);
            if (!z && placeholderText != null) {
                b2Var.q(charSequence + ", " + ((Object) placeholderText));
            }
        } else if (placeholderText != null) {
            b2Var.q(placeholderText);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            int i = Build.VERSION.SDK_INT;
            if (i < 26) {
                if (!isEmpty) {
                    charSequence = ((Object) text) + ", " + charSequence;
                }
                b2Var.q(charSequence);
            } else if (i >= 26) {
                accessibilityNodeInfo.setHintText(charSequence);
            } else {
                accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
            }
            if (i >= 26) {
                accessibilityNodeInfo.setShowingHintText(isEmpty);
            } else {
                b2Var.i(4, isEmpty);
            }
        }
        if (text == null || text.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
        if (z2) {
            if (isEmpty3) {
                error = counterOverflowDescription;
            }
            accessibilityNodeInfo.setError(error);
        }
        na naVar2 = textInputLayout.r.y;
        if (naVar2 != null) {
            accessibilityNodeInfo.setLabelFor(naVar2);
        }
        textInputLayout.j.b().m(b2Var);
    }

    @Override // defpackage.j1
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        super.e(view, accessibilityEvent);
        this.d.j.b().n(accessibilityEvent);
    }
}
