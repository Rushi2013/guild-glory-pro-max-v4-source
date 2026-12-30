package androidx.core.graphics.drawable;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class IconCompat extends androidx.versionedparcelable.CustomVersionedParcelable {

    /* renamed from: k  reason: collision with root package name */
    public static final android.graphics.PorterDuff.Mode f3594k = null;

    /* renamed from: a  reason: collision with root package name */
    public int f3595a;

    /* renamed from: b  reason: collision with root package name */
    public java.lang.Object f3596b;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f3597c;

    /* renamed from: d  reason: collision with root package name */
    public android.os.Parcelable f3598d;

    /* renamed from: e  reason: collision with root package name */
    public int f3599e;

    /* renamed from: f  reason: collision with root package name */
    public int f3600f;

    /* renamed from: g  reason: collision with root package name */
    public android.content.res.ColorStateList f3601g;

    /* renamed from: h  reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f3602h;

    /* renamed from: i  reason: collision with root package name */
    public java.lang.String f3603i;

    /* renamed from: j  reason: collision with root package name */
    public java.lang.String f3604j;

    static {
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_IN
            androidx.core.graphics.drawable.IconCompat.f3594k = r0
            return
    }

    public IconCompat() {
            r2 = this;
            r2.<init>()
            r0 = -1
            r2.f3595a = r0
            r0 = 0
            r2.f3597c = r0
            r2.f3598d = r0
            r1 = 0
            r2.f3599e = r1
            r2.f3600f = r1
            r2.f3601g = r0
            android.graphics.PorterDuff$Mode r1 = androidx.core.graphics.drawable.IconCompat.f3594k
            r2.f3602h = r1
            r2.f3603i = r0
            return
    }

    public static androidx.core.graphics.drawable.IconCompat a(int r3) {
            if (r3 == 0) goto L23
            androidx.core.graphics.drawable.IconCompat r0 = new androidx.core.graphics.drawable.IconCompat
            r0.<init>()
            r1 = 0
            r0.f3597c = r1
            r0.f3598d = r1
            r2 = 0
            r0.f3600f = r2
            r0.f3601g = r1
            android.graphics.PorterDuff$Mode r2 = androidx.core.graphics.drawable.IconCompat.f3594k
            r0.f3602h = r2
            r0.f3603i = r1
            r1 = 2
            r0.f3595a = r1
            r0.f3599e = r3
            java.lang.String r3 = ""
            r0.f3596b = r3
            r0.f3604j = r3
            return r0
        L23:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Drawable resource ID must not be 0"
            r3.<init>(r0)
            throw r3
    }

    public final int b() {
            r7 = this;
            int r0 = r7.f3595a
            r1 = -1
            if (r0 != r1) goto L3f
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.Object r1 = r7.f3596b
            java.lang.String r2 = "Unable to get icon resource"
            java.lang.String r3 = "IconCompat"
            r4 = 28
            if (r0 < r4) goto L16
            int r0 = Q0.f.b(r1)
            goto L3e
        L16:
            r0 = 0
            java.lang.Class r4 = r1.getClass()     // Catch: java.lang.NoSuchMethodException -> L2d java.lang.reflect.InvocationTargetException -> L2f java.lang.IllegalAccessException -> L31
            java.lang.String r5 = "getResId"
            r6 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r6)     // Catch: java.lang.NoSuchMethodException -> L2d java.lang.reflect.InvocationTargetException -> L2f java.lang.IllegalAccessException -> L31
            java.lang.Object r1 = r4.invoke(r1, r6)     // Catch: java.lang.NoSuchMethodException -> L2d java.lang.reflect.InvocationTargetException -> L2f java.lang.IllegalAccessException -> L31
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.NoSuchMethodException -> L2d java.lang.reflect.InvocationTargetException -> L2f java.lang.IllegalAccessException -> L31
            int r0 = r1.intValue()     // Catch: java.lang.NoSuchMethodException -> L2d java.lang.reflect.InvocationTargetException -> L2f java.lang.IllegalAccessException -> L31
            goto L3e
        L2d:
            r1 = move-exception
            goto L33
        L2f:
            r1 = move-exception
            goto L37
        L31:
            r1 = move-exception
            goto L3b
        L33:
            android.util.Log.e(r3, r2, r1)
            goto L3e
        L37:
            android.util.Log.e(r3, r2, r1)
            goto L3e
        L3b:
            android.util.Log.e(r3, r2, r1)
        L3e:
            return r0
        L3f:
            r1 = 2
            if (r0 != r1) goto L45
            int r0 = r7.f3599e
            return r0
        L45:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "called getResId() on "
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final android.net.Uri c() {
            r6 = this;
            int r0 = r6.f3595a
            r1 = -1
            if (r0 != r1) goto L3b
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.Object r1 = r6.f3596b
            java.lang.String r2 = "Unable to get icon uri"
            java.lang.String r3 = "IconCompat"
            r4 = 28
            if (r0 < r4) goto L16
            android.net.Uri r0 = Q0.f.i(r1)
            goto L3a
        L16:
            r0 = 0
            java.lang.Class r4 = r1.getClass()     // Catch: java.lang.NoSuchMethodException -> L29 java.lang.reflect.InvocationTargetException -> L2b java.lang.IllegalAccessException -> L2d
            java.lang.String r5 = "getUri"
            java.lang.reflect.Method r4 = r4.getMethod(r5, r0)     // Catch: java.lang.NoSuchMethodException -> L29 java.lang.reflect.InvocationTargetException -> L2b java.lang.IllegalAccessException -> L2d
            java.lang.Object r1 = r4.invoke(r1, r0)     // Catch: java.lang.NoSuchMethodException -> L29 java.lang.reflect.InvocationTargetException -> L2b java.lang.IllegalAccessException -> L2d
            android.net.Uri r1 = (android.net.Uri) r1     // Catch: java.lang.NoSuchMethodException -> L29 java.lang.reflect.InvocationTargetException -> L2b java.lang.IllegalAccessException -> L2d
            r0 = r1
            goto L3a
        L29:
            r1 = move-exception
            goto L2f
        L2b:
            r1 = move-exception
            goto L33
        L2d:
            r1 = move-exception
            goto L37
        L2f:
            android.util.Log.e(r3, r2, r1)
            goto L3a
        L33:
            android.util.Log.e(r3, r2, r1)
            goto L3a
        L37:
            android.util.Log.e(r3, r2, r1)
        L3a:
            return r0
        L3b:
            r1 = 4
            if (r0 == r1) goto L56
            r1 = 6
            if (r0 != r1) goto L42
            goto L56
        L42:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "called getUri() on "
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L56:
            java.lang.Object r0 = r6.f3596b
            java.lang.String r0 = (java.lang.String) r0
            android.net.Uri r0 = android.net.Uri.parse(r0)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            int r0 = r3.f3595a
            r1 = -1
            if (r0 != r1) goto Lc
            java.lang.Object r0 = r3.f3596b
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        Lc:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Icon(typ="
            r0.<init>(r1)
            int r1 = r3.f3595a
            switch(r1) {
                case 1: goto L2a;
                case 2: goto L27;
                case 3: goto L24;
                case 4: goto L21;
                case 5: goto L1e;
                case 6: goto L1b;
                default: goto L18;
            }
        L18:
            java.lang.String r1 = "UNKNOWN"
            goto L2c
        L1b:
            java.lang.String r1 = "URI_MASKABLE"
            goto L2c
        L1e:
            java.lang.String r1 = "BITMAP_MASKABLE"
            goto L2c
        L21:
            java.lang.String r1 = "URI"
            goto L2c
        L24:
            java.lang.String r1 = "DATA"
            goto L2c
        L27:
            java.lang.String r1 = "RESOURCE"
            goto L2c
        L2a:
            java.lang.String r1 = "BITMAP"
        L2c:
            r0.append(r1)
            int r1 = r3.f3595a
            switch(r1) {
                case 1: goto L7e;
                case 2: goto L59;
                case 3: goto L40;
                case 4: goto L35;
                case 5: goto L7e;
                case 6: goto L35;
                default: goto L34;
            }
        L34:
            goto L9e
        L35:
            java.lang.String r1 = " uri="
            r0.append(r1)
            java.lang.Object r1 = r3.f3596b
            r0.append(r1)
            goto L9e
        L40:
            java.lang.String r1 = " len="
            r0.append(r1)
            int r1 = r3.f3599e
            r0.append(r1)
            int r1 = r3.f3600f
            if (r1 == 0) goto L9e
            java.lang.String r1 = " off="
            r0.append(r1)
            int r1 = r3.f3600f
            r0.append(r1)
            goto L9e
        L59:
            java.lang.String r1 = " pkg="
            r0.append(r1)
            java.lang.String r1 = r3.f3604j
            r0.append(r1)
            java.lang.String r1 = " id="
            r0.append(r1)
            int r1 = r3.b()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "0x%08x"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r0.append(r1)
            goto L9e
        L7e:
            java.lang.String r1 = " size="
            r0.append(r1)
            java.lang.Object r1 = r3.f3596b
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            int r1 = r1.getWidth()
            r0.append(r1)
            java.lang.String r1 = "x"
            r0.append(r1)
            java.lang.Object r1 = r3.f3596b
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            int r1 = r1.getHeight()
            r0.append(r1)
        L9e:
            android.content.res.ColorStateList r1 = r3.f3601g
            if (r1 == 0) goto Lac
            java.lang.String r1 = " tint="
            r0.append(r1)
            android.content.res.ColorStateList r1 = r3.f3601g
            r0.append(r1)
        Lac:
            android.graphics.PorterDuff$Mode r1 = r3.f3602h
            android.graphics.PorterDuff$Mode r2 = androidx.core.graphics.drawable.IconCompat.f3594k
            if (r1 == r2) goto Lbc
            java.lang.String r1 = " mode="
            r0.append(r1)
            android.graphics.PorterDuff$Mode r1 = r3.f3602h
            r0.append(r1)
        Lbc:
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
