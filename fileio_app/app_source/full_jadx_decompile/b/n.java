package b;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class n extends e.AbstractC0316k {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ com.guild.glory.updated.dbs3.MainActivity f3735h;

    public n(com.guild.glory.updated.dbs3.MainActivity r1) {
            r0 = this;
            r0.f3735h = r1
            r0.<init>()
            return
    }

    @Override // e.AbstractC0316k
    public final void b(int r10, f.AbstractC0318a r11, java.lang.Object r12) {
            r9 = this;
            java.lang.String r0 = "contract"
            D1.i.e(r11, r0)
            com.guild.glory.updated.dbs3.MainActivity r1 = r9.f3735h
            E0.a r0 = r11.b(r1, r12)
            if (r0 == 0) goto L1f
            android.os.Handler r11 = new android.os.Handler
            android.os.Looper r12 = android.os.Looper.getMainLooper()
            r11.<init>(r12)
            b.l r12 = new b.l
            r12.<init>(r9, r10, r0)
            r11.post(r12)
            return
        L1f:
            android.content.Intent r11 = r11.a(r1, r12)
            android.os.Bundle r12 = r11.getExtras()
            if (r12 == 0) goto L3d
            android.os.Bundle r12 = r11.getExtras()
            D1.i.b(r12)
            java.lang.ClassLoader r12 = r12.getClassLoader()
            if (r12 != 0) goto L3d
            java.lang.ClassLoader r12 = r1.getClassLoader()
            r11.setExtrasClassLoader(r12)
        L3d:
            java.lang.String r12 = "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE"
            boolean r0 = r11.hasExtra(r12)
            if (r0 == 0) goto L4e
            android.os.Bundle r0 = r11.getBundleExtra(r12)
            r11.removeExtra(r12)
            r8 = r0
            goto L50
        L4e:
            r12 = 0
            r8 = r12
        L50:
            java.lang.String r12 = r11.getAction()
            java.lang.String r0 = "androidx.activity.result.contract.action.REQUEST_PERMISSIONS"
            boolean r12 = r0.equals(r12)
            if (r12 == 0) goto Ldd
            java.lang.String r12 = "androidx.activity.result.contract.extra.PERMISSIONS"
            java.lang.String[] r11 = r11.getStringArrayExtra(r12)
            r12 = 0
            if (r11 != 0) goto L67
            java.lang.String[] r11 = new java.lang.String[r12]
        L67:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r2 = r12
        L6d:
            int r3 = r11.length
            if (r2 >= r3) goto Laf
            r3 = r11[r2]
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L92
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 33
            if (r3 >= r4) goto L8f
            r3 = r11[r2]
            java.lang.String r4 = "android.permission.POST_NOTIFICATIONS"
            boolean r3 = android.text.TextUtils.equals(r3, r4)
            if (r3 == 0) goto L8f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r0.add(r3)
        L8f:
            int r2 = r2 + 1
            goto L6d
        L92:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "Permission request for permissions "
            r12.<init>(r0)
            java.lang.String r11 = java.util.Arrays.toString(r11)
            r12.append(r11)
            java.lang.String r11 = " must not contain null or empty values"
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            r10.<init>(r11)
            throw r10
        Laf:
            int r2 = r0.size()
            if (r2 <= 0) goto Lba
            int r3 = r11.length
            int r3 = r3 - r2
            java.lang.String[] r3 = new java.lang.String[r3]
            goto Lbb
        Lba:
            r3 = r11
        Lbb:
            if (r2 <= 0) goto Ld9
            int r4 = r11.length
            if (r2 != r4) goto Lc1
            goto L119
        Lc1:
            r2 = r12
        Lc2:
            int r4 = r11.length
            if (r12 >= r4) goto Ld9
            java.lang.Integer r4 = java.lang.Integer.valueOf(r12)
            boolean r4 = r0.contains(r4)
            if (r4 != 0) goto Ld6
            int r4 = r2 + 1
            r5 = r11[r12]
            r3[r2] = r5
            r2 = r4
        Ld6:
            int r12 = r12 + 1
            goto Lc2
        Ld9:
            r1.requestPermissions(r11, r10)
            goto L119
        Ldd:
            java.lang.String r12 = r11.getAction()
            java.lang.String r0 = "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST"
            boolean r12 = r0.equals(r12)
            if (r12 == 0) goto L116
            java.lang.String r12 = "androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST"
            android.os.Parcelable r11 = r11.getParcelableExtra(r12)
            e.m r11 = (e.m) r11
            D1.i.b(r11)     // Catch: android.content.IntentSender.SendIntentException -> L102
            android.content.IntentSender r2 = r11.f3997d     // Catch: android.content.IntentSender.SendIntentException -> L102
            android.content.Intent r4 = r11.f3998e     // Catch: android.content.IntentSender.SendIntentException -> L102
            int r5 = r11.f3999f     // Catch: android.content.IntentSender.SendIntentException -> L102
            int r6 = r11.f4000g     // Catch: android.content.IntentSender.SendIntentException -> L102
            r7 = 0
            r3 = r10
            r1.startIntentSenderForResult(r2, r3, r4, r5, r6, r7, r8)     // Catch: android.content.IntentSender.SendIntentException -> L102
            goto L119
        L102:
            r11 = move-exception
            android.os.Handler r12 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r12.<init>(r0)
            b.m r0 = new b.m
            r1 = 0
            r0.<init>(r9, r10, r11, r1)
            r12.post(r0)
            goto L119
        L116:
            r1.startActivityForResult(r11, r10, r8)
        L119:
            return
    }
}
