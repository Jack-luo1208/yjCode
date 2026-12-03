package defpackage;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fc0 extends InputConnectionWrapper {
    public final TextView a;
    public final nb0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc0(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        super(inputConnection, false);
        nb0 nb0Var = new nb0(18);
        this.a = textView;
        this.b = nb0Var;
        if (ac0.k != null) {
            ac0 a = ac0.a();
            if (a.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            xb0 xb0Var = a.e;
            xb0Var.getClass();
            Bundle bundle = editorInfo.extras;
            in1 in1Var = (in1) xb0Var.c.i;
            int c = in1Var.c(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", c != 0 ? ((ByteBuffer) in1Var.k).getInt(c + in1Var.h) : 0);
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        Editable editableText = this.a.getEditableText();
        this.b.getClass();
        return nb0.o(this, editableText, i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        Editable editableText = this.a.getEditableText();
        this.b.getClass();
        return nb0.o(this, editableText, i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }
}
