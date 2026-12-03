package ai.workbuddy.mobile;

import android.app.Application;
import android.content.res.Configuration;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop;
import com.facebook.react.soloader.OpenSourceMergedSoMapping;
import com.facebook.react.views.view.WindowUtilKt;
import com.facebook.soloader.SoLoader;
import defpackage.at;
import defpackage.c7;
import defpackage.dg0;
import defpackage.ij;
import defpackage.ir0;
import defpackage.ka1;
import defpackage.kh2;
import defpackage.n20;
import defpackage.qz2;
import defpackage.st2;
import defpackage.tx2;
import defpackage.w92;
import defpackage.wu1;
import defpackage.x92;
import defpackage.yv1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lai/workbuddy/mobile/MainApplication;", "Landroid/app/Application;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class MainApplication extends Application {
    public static final /* synthetic */ int i = 0;
    public final qz2 h = new qz2(new c7(16, this));

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        ArrayList arrayList = wu1.e;
        if (arrayList == null) {
            qz2 qz2Var = dg0.b;
            List u = ij.u();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = u.iterator();
            while (it.hasNext()) {
                ((yv1) it.next()).b();
                List list = Collections.EMPTY_LIST;
                list.getClass();
                at.W(arrayList2, list);
            }
            wu1.e = arrayList2;
            arrayList = arrayList2;
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            throw st2.d(it2);
        }
    }

    @Override // android.app.Application
    public final void onCreate() {
        kh2 kh2Var;
        super.onCreate();
        try {
            String upperCase = "stable".toUpperCase(Locale.ROOT);
            upperCase.getClass();
            kh2Var = kh2.valueOf(upperCase);
        } catch (IllegalArgumentException unused) {
            kh2Var = kh2.h;
        }
        kh2Var.getClass();
        tx2.b = kh2Var;
        try {
            OpenSourceMergedSoMapping openSourceMergedSoMapping = OpenSourceMergedSoMapping.a;
            boolean z = SoLoader.a;
            synchronized (SoLoader.class) {
                SoLoader.o = openSourceMergedSoMapping;
            }
            SoLoader.init(this, 0);
            int ordinal = tx2.b.ordinal();
            if (ordinal == 0) {
                x92 x92Var = new x92(0);
                ir0.d.getClass();
                ReactNativeFeatureFlagsCxxInterop.override(x92Var);
            } else if (ordinal == 1) {
                w92 w92Var = new w92(0);
                ir0.d.getClass();
                ReactNativeFeatureFlagsCxxInterop.override(w92Var);
            } else if (ordinal != 2) {
                ka1.a();
                return;
            } else {
                w92 w92Var2 = new w92(1);
                ir0.d.getClass();
                ReactNativeFeatureFlagsCxxInterop.override(w92Var2);
            }
            n20.O();
            WindowUtilKt.setEdgeToEdgeFeatureFlagOn();
            ArrayList arrayList = wu1.e;
            if (arrayList == null) {
                qz2 qz2Var = dg0.b;
                List u = ij.u();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = u.iterator();
                while (it.hasNext()) {
                    ((yv1) it.next()).b();
                    List list = Collections.EMPTY_LIST;
                    list.getClass();
                    at.W(arrayList2, list);
                }
                wu1.e = arrayList2;
                arrayList = arrayList2;
            }
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                throw st2.d(it2);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
