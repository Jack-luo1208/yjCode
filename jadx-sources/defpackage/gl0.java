package defpackage;

import ai.workbuddy.mobile.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.b;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class gl0 extends u60 {
    public TextView A0;
    public final Handler u0 = new Handler(Looper.getMainLooper());
    public final a5 v0 = new a5(13, this);
    public mh w0;
    public int x0;
    public int y0;
    public ImageView z0;

    @Override // defpackage.dp0
    public final void H() {
        this.M = true;
        this.u0.removeCallbacksAndMessages(null);
    }

    @Override // defpackage.dp0
    public final void J() {
        this.M = true;
        mh mhVar = this.w0;
        mhVar.y = 0;
        mhVar.f(1);
        this.w0.e(q(R.string.fingerprint_dialog_touch_sensor));
    }

    @Override // defpackage.u60
    public final Dialog X() {
        f4 f4Var = new f4(R());
        b4 b4Var = (b4) f4Var.j;
        ie ieVar = this.w0.f;
        CharSequence charSequence = null;
        b4Var.d = ieVar != null ? (CharSequence) ieVar.j : null;
        View inflate = LayoutInflater.from(b4Var.a).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            this.w0.getClass();
            if (TextUtils.isEmpty(null)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText((CharSequence) null);
            }
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            this.w0.getClass();
            if (TextUtils.isEmpty(null)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText((CharSequence) null);
            }
        }
        this.z0 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.A0 = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (m83.H(this.w0.c())) {
            charSequence = q(R.string.confirm_device_credential_password);
        } else {
            mh mhVar = this.w0;
            String str = mhVar.k;
            if (str != null) {
                charSequence = str;
            } else {
                ie ieVar2 = mhVar.f;
                if (ieVar2 != null && (charSequence = (CharSequence) ieVar2.k) == null) {
                    charSequence = "";
                }
            }
        }
        lh lhVar = new lh(this);
        b4Var.i = charSequence;
        b4Var.j = lhVar;
        b4Var.q = inflate;
        g4 j = f4Var.j();
        j.setCanceledOnTouchOutside(false);
        return j;
    }

    public final int Y(int i) {
        Context n = n();
        x7 l = l();
        if (n == null || l == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        n.getTheme().resolveAttribute(i, typedValue, true);
        TypedArray obtainStyledAttributes = l.obtainStyledAttributes(typedValue.data, new int[]{i});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        return color;
    }

    @Override // defpackage.u60, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        mh mhVar = this.w0;
        if (mhVar.x == null) {
            mhVar.x = new b();
        }
        mh.h(mhVar.x, Boolean.TRUE);
    }

    @Override // defpackage.u60, defpackage.dp0
    public final void z(Bundle bundle) {
        super.z(bundle);
        x7 l = l();
        if (l != null) {
            mh mhVar = (mh) new z53(l).a(mh.class);
            this.w0 = mhVar;
            if (mhVar.z == null) {
                mhVar.z = new b();
            }
            mhVar.z.d(this, new dl0(this, r0));
            mh mhVar2 = this.w0;
            if (mhVar2.A == null) {
                mhVar2.A = new b();
            }
            mhVar2.A.d(this, new dl0(this, 1));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.x0 = Y(fl0.a());
        } else {
            Context n = n();
            this.x0 = n != null ? n.getColor(R.color.biometric_error_color) : 0;
        }
        this.y0 = Y(android.R.attr.textColorSecondary);
    }
}
