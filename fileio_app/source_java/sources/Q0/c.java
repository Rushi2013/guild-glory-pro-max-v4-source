package Q0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final android.os.Bundle f2693a;

    /* renamed from: b  reason: collision with root package name */
    public androidx.core.graphics.drawable.IconCompat f2694b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f2695c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f2696d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2697e;

    /* renamed from: f  reason: collision with root package name */
    public final java.lang.CharSequence f2698f;

    /* renamed from: g  reason: collision with root package name */
    public final android.app.PendingIntent f2699g;

    public c(int r10, android.app.PendingIntent r11) {
            r9 = this;
            r0 = 0
            if (r10 != 0) goto L5
            r10 = r0
            goto L9
        L5:
            androidx.core.graphics.drawable.IconCompat r10 = androidx.core.graphics.drawable.IconCompat.a(r10)
        L9:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            r9.<init>()
            r2 = 1
            r9.f2696d = r2
            r9.f2694b = r10
            if (r10 == 0) goto L84
            int r3 = r10.f3595a
            r4 = -1
            if (r3 != r4) goto L7b
            int r3 = android.os.Build.VERSION.SDK_INT
            java.lang.Object r5 = r10.f3596b
            java.lang.String r6 = "Unable to get icon type "
            java.lang.String r7 = "IconCompat"
            r8 = 28
            if (r3 < r8) goto L2f
            int r0 = Q0.f.h(r5)
        L2d:
            r3 = r0
            goto L7b
        L2f:
            java.lang.Class r3 = r5.getClass()     // Catch: java.lang.NoSuchMethodException -> L44 java.lang.reflect.InvocationTargetException -> L46 java.lang.IllegalAccessException -> L48
            java.lang.String r8 = "getType"
            java.lang.reflect.Method r3 = r3.getMethod(r8, r0)     // Catch: java.lang.NoSuchMethodException -> L44 java.lang.reflect.InvocationTargetException -> L46 java.lang.IllegalAccessException -> L48
            java.lang.Object r0 = r3.invoke(r5, r0)     // Catch: java.lang.NoSuchMethodException -> L44 java.lang.reflect.InvocationTargetException -> L46 java.lang.IllegalAccessException -> L48
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.NoSuchMethodException -> L44 java.lang.reflect.InvocationTargetException -> L46 java.lang.IllegalAccessException -> L48
            int r0 = r0.intValue()     // Catch: java.lang.NoSuchMethodException -> L44 java.lang.reflect.InvocationTargetException -> L46 java.lang.IllegalAccessException -> L48
            goto L2d
        L44:
            r0 = move-exception
            goto L4a
        L46:
            r0 = move-exception
            goto L5b
        L48:
            r0 = move-exception
            goto L6b
        L4a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r6)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            android.util.Log.e(r7, r3, r0)
        L59:
            r3 = r4
            goto L7b
        L5b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r6)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            android.util.Log.e(r7, r3, r0)
            goto L59
        L6b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r6)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            android.util.Log.e(r7, r3, r0)
            goto L59
        L7b:
            r0 = 2
            if (r3 != r0) goto L84
            int r10 = r10.b()
            r9.f2697e = r10
        L84:
            java.lang.String r10 = "Stop"
            java.lang.CharSequence r10 = Q0.d.a(r10)
            r9.f2698f = r10
            r9.f2699g = r11
            r9.f2693a = r1
            r9.f2695c = r2
            r9.f2696d = r2
            return
    }
}
