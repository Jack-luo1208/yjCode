package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b60 implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final is1 a;
    public final hw1 b;

    public b60(Context context, is1 is1Var) {
        context.getClass();
        this.a = is1Var;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        defaultSharedPreferences.getClass();
        this.b = new hw1(context);
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        sharedPreferences.getClass();
        if ("fps_debug".equals(str) || "js_dev_mode_debug".equals(str)) {
            return;
        }
        "js_minify_debug".equals(str);
    }
}
