package defpackage;

import android.util.Base64;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.network.NetworkingModule;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zr1 implements rm {
    public final /* synthetic */ NetworkingModule h;
    public final /* synthetic */ int i;
    public final /* synthetic */ ReactApplicationContext j;
    public final /* synthetic */ String k;
    public final /* synthetic */ String l;
    public final /* synthetic */ boolean m;

    public zr1(NetworkingModule networkingModule, int i, ReactApplicationContext reactApplicationContext, String str, String str2, boolean z) {
        this.h = networkingModule;
        this.i = i;
        this.j = reactApplicationContext;
        this.k = str;
        this.l = str2;
        this.m = z;
    }

    @Override // defpackage.rm
    public final void onFailure(km kmVar, IOException iOException) {
        boolean z;
        NetworkingModule networkingModule = this.h;
        z = networkingModule.shuttingDown;
        if (z) {
            return;
        }
        int i = this.i;
        networkingModule.removeRequest(i);
        String message = iOException.getMessage();
        if (message == null) {
            message = "Error while executing request: ".concat(iOException.getClass().getSimpleName());
        }
        aq1.X(this.j, i, this.k, message, iOException);
    }

    @Override // defpackage.rm
    public final void onResponse(km kmVar, xi2 xi2Var) {
        boolean z;
        yi2 yi2Var;
        List list;
        String str;
        vr1 vr1Var;
        fl1 fl1Var;
        xu0 xu0Var = xi2Var.n;
        yi2 yi2Var2 = xi2Var.o;
        c9 c9Var = xi2Var.i;
        NetworkingModule networkingModule = this.h;
        z = networkingModule.shuttingDown;
        if (z) {
            return;
        }
        int i = this.i;
        networkingModule.removeRequest(i);
        String str2 = ((sw0) c9Var.j).i;
        int i2 = xi2Var.l;
        LinkedHashMap P = aq1.P(xu0Var);
        long m = yi2Var2 != null ? yi2Var2.m() : 0L;
        ReactApplicationContext reactApplicationContext = this.j;
        int i3 = this.i;
        String str3 = this.k;
        aq1.Z(reactApplicationContext, i3, str3, str2, i2, P, m);
        ReactApplicationContext reactApplicationContext2 = this.j;
        try {
            try {
                if (yi2Var2 == null) {
                    aq1.X(reactApplicationContext2, i, str3, "Response body is null", null);
                    return;
                }
                String c = xu0Var.c("Content-Encoding");
                if (c == null) {
                    c = null;
                }
                if ("gzip".equalsIgnoreCase(c)) {
                    lu0 lu0Var = new lu0(yi2Var2.r());
                    String c2 = xu0Var.c("Content-Type");
                    if (c2 == null) {
                        c2 = null;
                    }
                    if (c2 != null) {
                        Pattern pattern = fl1.d;
                        try {
                            fl1Var = aq1.z(c2);
                        } catch (IllegalArgumentException unused) {
                        }
                        yi2Var = new ae2(new rd2(lu0Var), fl1Var, -1L);
                    }
                    fl1Var = null;
                    yi2Var = new ae2(new rd2(lu0Var), fl1Var, -1L);
                } else {
                    yi2Var = yi2Var2;
                }
                list = networkingModule.responseHandlers;
                Iterator it = list.iterator();
                do {
                    boolean hasNext = it.hasNext();
                    str = this.l;
                    if (!hasNext) {
                        if (this.m && a21.h(str, "text")) {
                            networkingModule.readWithProgress(i, str3, yi2Var);
                            aq1.Y(reactApplicationContext2, i, str3, yi2Var.m());
                            return;
                        }
                        String str4 = "";
                        if (a21.h(str, "text")) {
                            try {
                                str4 = yi2Var.u();
                            } catch (IOException e) {
                                if (!gy2.x0((String) c9Var.k, "HEAD")) {
                                    aq1.X(reactApplicationContext2, i, str3, e.getMessage(), e);
                                }
                            }
                        } else if (a21.h(str, "base64")) {
                            str4 = Base64.encodeToString(yi2Var.j(), 2);
                        }
                        aq1.S(reactApplicationContext2, i, str3, str4, str);
                        aq1.Y(reactApplicationContext2, i, str3, yi2Var.m());
                        return;
                    }
                    vr1Var = (vr1) it.next();
                    ((ci) vr1Var).getClass();
                    str.getClass();
                } while (!str.equals("blob"));
                byte[] j = yi2Var.j();
                aq1.R(reactApplicationContext2, i, str3, ((ci) vr1Var).a(j), j);
                aq1.Y(reactApplicationContext2, i, str3, yi2Var.m());
            } catch (IOException e2) {
                aq1.X(reactApplicationContext2, i, str3, e2.getMessage(), e2);
            }
        } catch (OutOfMemoryError unused2) {
            aq1.X(reactApplicationContext2, i, str3, "Out of memory while processing network response", null);
        }
    }
}
