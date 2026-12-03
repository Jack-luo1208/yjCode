package androidx.emoji2.text;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.a;
import defpackage.ac0;
import defpackage.b01;
import defpackage.cc0;
import defpackage.hh;
import defpackage.i20;
import defpackage.lu;
import defpackage.nf1;
import defpackage.rz;
import defpackage.um0;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class EmojiCompatInitializer implements b01 {
    @Override // defpackage.b01
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.b01
    public final Object b(Context context) {
        Object obj;
        um0 um0Var = new um0(new hh(context, 2));
        um0Var.a = 1;
        if (ac0.k == null) {
            synchronized (ac0.j) {
                try {
                    if (ac0.k == null) {
                        ac0.k = new ac0(um0Var);
                    }
                } finally {
                }
            }
        }
        rz G = rz.G(context);
        G.getClass();
        synchronized (rz.m) {
            try {
                obj = ((HashMap) G.i).get(ProcessLifecycleInitializer.class);
                if (obj == null) {
                    obj = G.y(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        final a h = ((nf1) obj).h();
        h.a(new i20(this) { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // defpackage.i20
            public final void b() {
                (Build.VERSION.SDK_INT >= 28 ? lu.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new cc0(), 500L);
                h.f(this);
            }
        });
        return Boolean.TRUE;
    }
}
