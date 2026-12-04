package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u8 extends w8 {
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ z8 d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(z8 z8Var, Context context) {
        super(z8Var);
        this.d = z8Var;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(z8 z8Var, z53 z53Var) {
        super(z8Var);
        this.d = z8Var;
        this.e = z53Var;
    }

    @Override // defpackage.w8
    public final IntentFilter f() {
        switch (this.c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // defpackage.w8
    public final int g() {
        Location location;
        boolean z;
        long j;
        Location location2;
        int i = this.c;
        Object obj = this.e;
        switch (i) {
            case 0:
                if (!p8.a((PowerManager) obj)) {
                    break;
                }
                break;
            default:
                z53 z53Var = (z53) obj;
                y53 y53Var = (y53) z53Var.c;
                LocationManager locationManager = (LocationManager) z53Var.b;
                if (y53Var.b > System.currentTimeMillis()) {
                    z = y53Var.a;
                } else {
                    Context context = (Context) z53Var.a;
                    Location location3 = null;
                    if (n20.f(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        if (locationManager.isProviderEnabled("network")) {
                            location2 = locationManager.getLastKnownLocation("network");
                            location = location2;
                        }
                        location2 = null;
                        location = location2;
                    } else {
                        location = null;
                    }
                    if (n20.f(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                location3 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (location3 == null || location == null ? location3 != null : location3.getTime() > location.getTime()) {
                        location = location3;
                    }
                    if (location != null) {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (x53.d == null) {
                            x53.d = new x53();
                        }
                        x53 x53Var = x53.d;
                        x53Var.a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                        x53Var.a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                        z = x53Var.c == 1;
                        long j2 = x53Var.b;
                        long j3 = x53Var.a;
                        x53Var.a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                        long j4 = x53Var.b;
                        if (j2 == -1 || j3 == -1) {
                            j = currentTimeMillis + 43200000;
                        } else {
                            if (currentTimeMillis > j3) {
                                j2 = j4;
                            } else if (currentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        y53Var.a = z;
                        y53Var.b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i2 = Calendar.getInstance().get(11);
                        if (i2 < 6 || i2 >= 22) {
                            z = true;
                        }
                    }
                }
                if (!z) {
                    break;
                }
                break;
        }
        return 1;
    }

    @Override // defpackage.w8
    public final void j() {
        int i = this.c;
        z8 z8Var = this.d;
        switch (i) {
            case 0:
                z8Var.n(true, true);
                break;
            default:
                z8Var.n(true, true);
                break;
        }
    }
}
