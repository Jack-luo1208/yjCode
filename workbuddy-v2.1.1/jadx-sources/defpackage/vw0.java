package defpackage;

import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vw0 extends n20 {
    public final int k;
    public final ExecutorService l;
    public final RealtimeSinceBootClock m;

    public vw0(int i) {
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.get();
        this.l = Executors.newFixedThreadPool(3);
        this.m = realtimeSinceBootClock;
        this.k = i;
    }

    @Override // defpackage.n20
    public final void C(ph0 ph0Var, jp0 jp0Var) {
        uw0 uw0Var = (uw0) ph0Var;
        uw0Var.f = this.m.now();
        uw0Var.b.a(new tw0(this.l.submit(new uu0(this, uw0Var, jp0Var, 1)), 0, jp0Var));
    }

    @Override // defpackage.n20
    public final Map F(ph0 ph0Var, int i) {
        uw0 uw0Var = (uw0) ph0Var;
        HashMap hashMap = new HashMap(4);
        hashMap.put("queue_time", Long.toString(uw0Var.g - uw0Var.f));
        hashMap.put("fetch_time", Long.toString(uw0Var.h - uw0Var.g));
        hashMap.put("total_time", Long.toString(uw0Var.h - uw0Var.f));
        hashMap.put("image_size", Integer.toString(i));
        return hashMap;
    }

    @Override // defpackage.n20
    public final void U(ph0 ph0Var) {
        ((uw0) ph0Var).h = this.m.now();
    }

    public final HttpURLConnection p0(Uri uri, int i) {
        String format;
        Uri uri2 = ha3.a;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri.toString()).openConnection();
            httpURLConnection.setConnectTimeout(this.k);
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode >= 200 && responseCode < 300) {
                return httpURLConnection;
            }
            if (responseCode != 307 && responseCode != 308) {
                switch (responseCode) {
                    case 300:
                    case 301:
                    case 302:
                    case 303:
                        break;
                    default:
                        httpURLConnection.disconnect();
                        throw new IOException(String.format("Image URL %s returned HTTP code %d", uri.toString(), Integer.valueOf(responseCode)));
                }
            }
            String headerField = httpURLConnection.getHeaderField("Location");
            httpURLConnection.disconnect();
            Uri parse = headerField == null ? null : Uri.parse(headerField);
            String scheme = uri.getScheme();
            if (i > 0 && parse != null && !wu1.s(parse.getScheme(), scheme)) {
                return p0(parse, i - 1);
            }
            if (i == 0) {
                String uri3 = uri.toString();
                Locale.getDefault();
                format = "URL " + uri3 + " follows too many redirects";
            } else {
                format = String.format(Locale.getDefault(), "URL %s returned %d without a valid redirect", uri.toString(), Integer.valueOf(responseCode));
            }
            ya.t(format);
            return null;
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // defpackage.n20
    public final ph0 v(lf lfVar, tf tfVar) {
        return new uw0(lfVar, tfVar);
    }
}
