package F0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public java.lang.Object f1268a;

    /* renamed from: b  reason: collision with root package name */
    public java.lang.Object f1269b;

    /* renamed from: c  reason: collision with root package name */
    public java.lang.Object f1270c;

    public n(int r2) {
            r1 = this;
            switch(r2) {
                case 2: goto L3d;
                case 4: goto L24;
                case 11: goto L17;
                default: goto L3;
            }
        L3:
            r1.<init>()
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            O.s r0 = O.t.f2273a
            r2.<init>(r0)
            r1.f1269b = r2
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            r1.f1268a = r2
            return
        L17:
            r1.<init>()
            A.K r2 = new A.K
            r0 = 15
            r2.<init>(r0, r1)
            r1.f1268a = r2
            return
        L24:
            r1.<init>()
            java.util.WeakHashMap r2 = new java.util.WeakHashMap
            r2.<init>()
            r1.f1269b = r2
            java.util.WeakHashMap r2 = new java.util.WeakHashMap
            r2.<init>()
            r1.f1268a = r2
            java.util.WeakHashMap r2 = new java.util.WeakHashMap
            r2.<init>()
            r1.f1270c = r2
            return
        L3d:
            r1.<init>()
            E0.a r2 = new E0.a
            r0 = 4
            r2.<init>(r0)
            r1.f1270c = r2
            return
    }

    public n(E0.t r1, F0.n r2) {
            r0 = this;
            r0.<init>()
            r0.f1269b = r1
            r0.f1270c = r2
            java.lang.Object r1 = r1.f1009d
            r0.f1268a = r1
            return
    }

    public n(Q0.d r21) {
            r20 = this;
            r1 = r20
            r2 = r21
            r20.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1.f1270c = r0
            r1.f1268a = r2
            android.content.ContextWrapper r0 = r2.f2700a
            int r3 = android.os.Build.VERSION.SDK_INT
            java.lang.String r4 = r2.f2710k
            r5 = 26
            if (r3 < r5) goto L26
            android.app.Notification$Builder r0 = Q0.e.a(r0, r4)
            r1.f1269b = r0
            goto L2f
        L26:
            android.app.Notification$Builder r0 = new android.app.Notification$Builder
            android.content.ContextWrapper r3 = r2.f2700a
            r0.<init>(r3)
            r1.f1269b = r0
        L2f:
            android.app.Notification r3 = r2.f2712m
            java.lang.Object r0 = r1.f1269b
            android.app.Notification$Builder r0 = (android.app.Notification.Builder) r0
            long r6 = r3.when
            android.app.Notification$Builder r0 = r0.setWhen(r6)
            int r6 = r3.icon
            int r7 = r3.iconLevel
            android.app.Notification$Builder r0 = r0.setSmallIcon(r6, r7)
            android.widget.RemoteViews r6 = r3.contentView
            android.app.Notification$Builder r0 = r0.setContent(r6)
            java.lang.CharSequence r6 = r3.tickerText
            r7 = 0
            android.app.Notification$Builder r0 = r0.setTicker(r6, r7)
            long[] r6 = r3.vibrate
            android.app.Notification$Builder r0 = r0.setVibrate(r6)
            int r6 = r3.ledARGB
            int r8 = r3.ledOnMS
            int r9 = r3.ledOffMS
            android.app.Notification$Builder r0 = r0.setLights(r6, r8, r9)
            int r6 = r3.flags
            r8 = 2
            r6 = r6 & r8
            r9 = 0
            r10 = 1
            if (r6 == 0) goto L6a
            r6 = r10
            goto L6b
        L6a:
            r6 = r9
        L6b:
            android.app.Notification$Builder r0 = r0.setOngoing(r6)
            int r6 = r3.flags
            r6 = r6 & 8
            if (r6 == 0) goto L77
            r6 = r10
            goto L78
        L77:
            r6 = r9
        L78:
            android.app.Notification$Builder r0 = r0.setOnlyAlertOnce(r6)
            int r6 = r3.flags
            r6 = r6 & 16
            if (r6 == 0) goto L84
            r6 = r10
            goto L85
        L84:
            r6 = r9
        L85:
            android.app.Notification$Builder r0 = r0.setAutoCancel(r6)
            int r6 = r3.defaults
            android.app.Notification$Builder r0 = r0.setDefaults(r6)
            java.lang.CharSequence r6 = r2.f2704e
            android.app.Notification$Builder r0 = r0.setContentTitle(r6)
            java.lang.CharSequence r6 = r2.f2705f
            android.app.Notification$Builder r0 = r0.setContentText(r6)
            android.app.Notification$Builder r0 = r0.setContentInfo(r7)
            android.app.Notification$Builder r0 = r0.setContentIntent(r7)
            android.app.PendingIntent r6 = r3.deleteIntent
            android.app.Notification$Builder r0 = r0.setDeleteIntent(r6)
            int r6 = r3.flags
            r6 = r6 & 128(0x80, float:1.8E-43)
            if (r6 == 0) goto Lb0
            goto Lb1
        Lb0:
            r10 = r9
        Lb1:
            android.app.Notification$Builder r0 = r0.setFullScreenIntent(r7, r10)
            android.app.Notification$Builder r0 = r0.setNumber(r9)
            r0.setProgress(r9, r9, r9)
            java.lang.Object r0 = r1.f1269b
            android.app.Notification$Builder r0 = (android.app.Notification.Builder) r0
            r0.setLargeIcon(r7)
            java.lang.Object r0 = r1.f1269b
            android.app.Notification$Builder r0 = (android.app.Notification.Builder) r0
            android.app.Notification$Builder r0 = r0.setSubText(r7)
            android.app.Notification$Builder r0 = r0.setUsesChronometer(r9)
            int r6 = r2.f2706g
            r0.setPriority(r6)
            java.util.ArrayList r0 = r2.f2701b
            java.util.Iterator r6 = r0.iterator()
        Lda:
            boolean r0 = r6.hasNext()
            java.lang.String r11 = "android.support.allowGeneratedReplies"
            if (r0 == 0) goto L2e1
            java.lang.Object r0 = r6.next()
            r13 = r0
            Q0.c r13 = (Q0.c) r13
            int r14 = android.os.Build.VERSION.SDK_INT
            androidx.core.graphics.drawable.IconCompat r0 = r13.f2694b
            if (r0 != 0) goto Lf9
            int r0 = r13.f2697e
            if (r0 == 0) goto Lf9
            androidx.core.graphics.drawable.IconCompat r0 = androidx.core.graphics.drawable.IconCompat.a(r0)
            r13.f2694b = r0
        Lf9:
            androidx.core.graphics.drawable.IconCompat r15 = r13.f2694b
            if (r15 == 0) goto L27c
            int r0 = r15.f3595a
            java.lang.String r10 = "IconCompat"
            switch(r0) {
                case -1: goto L270;
                case 0: goto L104;
                case 1: goto L250;
                case 2: goto L1da;
                case 3: goto L1c7;
                case 4: goto L1b8;
                case 5: goto L139;
                case 6: goto L10c;
                default: goto L104;
            }
        L104:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Unknown type"
            r0.<init>(r2)
            throw r0
        L10c:
            r0 = 30
            if (r14 < r0) goto L121
            android.net.Uri r0 = r15.c()
            android.graphics.drawable.Icon r0 = U0.a.a(r0)
        L118:
            r19 = r3
            r17 = r4
            r16 = r6
            r4 = r8
            goto L25f
        L121:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Context is required to resolve the file uri of the icon: "
            r2.<init>(r3)
            android.net.Uri r3 = r15.c()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L139:
            if (r14 < r5) goto L144
            java.lang.Object r0 = r15.f3596b
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            android.graphics.drawable.Icon r0 = Q0.e.b(r0)
            goto L118
        L144:
            java.lang.Object r0 = r15.f3596b
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            int r10 = r0.getWidth()
            int r5 = r0.getHeight()
            int r5 = java.lang.Math.min(r10, r5)
            float r5 = (float) r5
            r10 = 1059760811(0x3f2aaaab, float:0.6666667)
            float r5 = r5 * r10
            int r5 = (int) r5
            android.graphics.Bitmap$Config r10 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r10 = android.graphics.Bitmap.createBitmap(r5, r5, r10)
            android.graphics.Canvas r9 = new android.graphics.Canvas
            r9.<init>(r10)
            android.graphics.Paint r8 = new android.graphics.Paint
            r7 = 3
            r8.<init>(r7)
            float r7 = (float) r5
            r16 = 1056964608(0x3f000000, float:0.5)
            float r7 = r7 * r16
            r16 = 1063955115(0x3f6aaaab, float:0.9166667)
            float r12 = r7 * r16
            r16 = r6
            r6 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r8.setColor(r6)
            android.graphics.BitmapShader r6 = new android.graphics.BitmapShader
            r17 = r4
            android.graphics.Shader$TileMode r4 = android.graphics.Shader.TileMode.CLAMP
            r6.<init>(r0, r4, r4)
            android.graphics.Matrix r4 = new android.graphics.Matrix
            r4.<init>()
            int r18 = r0.getWidth()
            r19 = r3
            int r3 = r18 - r5
            int r3 = -r3
            float r3 = (float) r3
            r18 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r18
            int r0 = r0.getHeight()
            int r0 = r0 - r5
            int r0 = -r0
            float r0 = (float) r0
            float r0 = r0 / r18
            r4.setTranslate(r3, r0)
            r6.setLocalMatrix(r4)
            r8.setShader(r6)
            r9.drawCircle(r7, r7, r12, r8)
            r0 = 0
            r9.setBitmap(r0)
            android.graphics.drawable.Icon r0 = android.graphics.drawable.Icon.createWithBitmap(r10)
        L1b5:
            r4 = 2
            goto L25f
        L1b8:
            r19 = r3
            r17 = r4
            r16 = r6
            java.lang.Object r0 = r15.f3596b
            java.lang.String r0 = (java.lang.String) r0
            android.graphics.drawable.Icon r0 = android.graphics.drawable.Icon.createWithContentUri(r0)
            goto L1b5
        L1c7:
            r19 = r3
            r17 = r4
            r16 = r6
            java.lang.Object r0 = r15.f3596b
            byte[] r0 = (byte[]) r0
            int r3 = r15.f3599e
            int r4 = r15.f3600f
            android.graphics.drawable.Icon r0 = android.graphics.drawable.Icon.createWithData(r0, r3, r4)
            goto L1b5
        L1da:
            r19 = r3
            r17 = r4
            r16 = r6
            r3 = -1
            if (r0 != r3) goto L217
            java.lang.Object r0 = r15.f3596b
            java.lang.String r3 = "Unable to get icon package"
            r4 = 28
            if (r14 < r4) goto L1f0
            java.lang.String r0 = Q0.f.c(r0)
            goto L215
        L1f0:
            java.lang.Class r4 = r0.getClass()     // Catch: java.lang.NoSuchMethodException -> L202 java.lang.reflect.InvocationTargetException -> L204 java.lang.IllegalAccessException -> L206
            java.lang.String r5 = "getResPackage"
            r6 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r6)     // Catch: java.lang.NoSuchMethodException -> L202 java.lang.reflect.InvocationTargetException -> L204 java.lang.IllegalAccessException -> L206
            java.lang.Object r0 = r4.invoke(r0, r6)     // Catch: java.lang.NoSuchMethodException -> L202 java.lang.reflect.InvocationTargetException -> L204 java.lang.IllegalAccessException -> L206
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.NoSuchMethodException -> L202 java.lang.reflect.InvocationTargetException -> L204 java.lang.IllegalAccessException -> L206
            goto L215
        L202:
            r0 = move-exception
            goto L208
        L204:
            r0 = move-exception
            goto L20d
        L206:
            r0 = move-exception
            goto L211
        L208:
            android.util.Log.e(r10, r3, r0)
        L20b:
            r0 = 0
            goto L215
        L20d:
            android.util.Log.e(r10, r3, r0)
            goto L20b
        L211:
            android.util.Log.e(r10, r3, r0)
            goto L20b
        L215:
            r4 = 2
            goto L235
        L217:
            r4 = 2
            if (r0 != r4) goto L23c
            java.lang.String r0 = r15.f3604j
            if (r0 == 0) goto L228
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L225
            goto L228
        L225:
            java.lang.String r0 = r15.f3604j
            goto L235
        L228:
            java.lang.Object r0 = r15.f3596b
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r5 = ":"
            java.lang.String[] r0 = r0.split(r5, r3)
            r3 = 0
            r0 = r0[r3]
        L235:
            int r3 = r15.f3599e
            android.graphics.drawable.Icon r0 = android.graphics.drawable.Icon.createWithResource(r0, r3)
            goto L25f
        L23c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "called getResPackage() on "
            r2.<init>(r3)
            r2.append(r15)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L250:
            r19 = r3
            r17 = r4
            r16 = r6
            r4 = r8
            java.lang.Object r0 = r15.f3596b
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            android.graphics.drawable.Icon r0 = android.graphics.drawable.Icon.createWithBitmap(r0)
        L25f:
            android.content.res.ColorStateList r3 = r15.f3601g
            if (r3 == 0) goto L266
            r0.setTintList(r3)
        L266:
            android.graphics.PorterDuff$Mode r3 = r15.f3602h
            android.graphics.PorterDuff$Mode r5 = androidx.core.graphics.drawable.IconCompat.f3594k
            if (r3 == r5) goto L284
            r0.setTintMode(r3)
            goto L284
        L270:
            r19 = r3
            r17 = r4
            r16 = r6
            r4 = r8
            java.lang.Object r0 = r15.f3596b
            android.graphics.drawable.Icon r0 = (android.graphics.drawable.Icon) r0
            goto L284
        L27c:
            r19 = r3
            r17 = r4
            r16 = r6
            r4 = r8
            r0 = 0
        L284:
            android.app.Notification$Action$Builder r3 = new android.app.Notification$Action$Builder
            java.lang.CharSequence r5 = r13.f2698f
            android.app.PendingIntent r6 = r13.f2699g
            r3.<init>(r0, r5, r6)
            android.os.Bundle r0 = r13.f2693a
            if (r0 == 0) goto L297
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>(r0)
            goto L29c
        L297:
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
        L29c:
            boolean r0 = r13.f2695c
            r5.putBoolean(r11, r0)
            r3.setAllowGeneratedReplies(r0)
            java.lang.String r0 = "android.support.action.semanticAction"
            r6 = 0
            r5.putInt(r0, r6)
            r6 = 28
            if (r14 < r6) goto L2b1
            Q0.f.j(r3)
        L2b1:
            r6 = 29
            if (r14 < r6) goto L2b8
            Q0.g.d(r3)
        L2b8:
            r0 = 31
            if (r14 < r0) goto L2bf
            Q0.h.a(r3)
        L2bf:
            java.lang.String r0 = "android.support.action.showsUserInterface"
            boolean r6 = r13.f2696d
            r5.putBoolean(r0, r6)
            r3.addExtras(r5)
            android.app.Notification$Action r0 = r3.build()
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            r3.addAction(r0)
            r8 = r4
            r6 = r16
            r4 = r17
            r3 = r19
            r5 = 26
            r7 = 0
            r9 = 0
            goto Lda
        L2e1:
            r19 = r3
            r17 = r4
            android.os.Bundle r0 = r2.f2709j
            if (r0 == 0) goto L2f0
            java.lang.Object r3 = r1.f1270c
            android.os.Bundle r3 = (android.os.Bundle) r3
            r3.putAll(r0)
        L2f0:
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            boolean r4 = r2.f2707h
            r3.setShowWhen(r4)
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            r4 = 0
            r3.setLocalOnly(r4)
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            r4 = 0
            r3.setGroup(r4)
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            r3.setSortKey(r4)
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            r4 = 0
            r3.setGroupSummary(r4)
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            java.lang.String r5 = r2.f2708i
            r3.setCategory(r5)
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            r3.setColor(r4)
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            r3.setVisibility(r4)
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            r4 = 0
            r3.setPublicVersion(r4)
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            r4 = r19
            android.net.Uri r5 = r4.sound
            android.media.AudioAttributes r4 = r4.audioAttributes
            r3.setSound(r5, r4)
            java.util.ArrayList r3 = r2.f2713n
            java.util.ArrayList r4 = r2.f2702c
            r5 = 28
            if (r0 >= r5) goto L393
            if (r4 != 0) goto L352
            r0 = 0
            goto L365
        L352:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r5 = r4.size()
            r0.<init>(r5)
            java.util.Iterator r5 = r4.iterator()
            boolean r6 = r5.hasNext()
            if (r6 != 0) goto L386
        L365:
            if (r0 != 0) goto L368
            goto L393
        L368:
            if (r3 != 0) goto L36c
            r3 = r0
            goto L393
        L36c:
            j.g r5 = new j.g
            int r6 = r0.size()
            int r7 = r3.size()
            int r7 = r7 + r6
            r5.<init>(r7)
            r5.addAll(r0)
            r5.addAll(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r5)
            goto L393
        L386:
            java.lang.Object r0 = r5.next()
            r0.getClass()
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L393:
            if (r3 == 0) goto L3b3
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L3b3
            java.util.Iterator r0 = r3.iterator()
        L39f:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L3b3
            java.lang.Object r3 = r0.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r5 = r1.f1269b
            android.app.Notification$Builder r5 = (android.app.Notification.Builder) r5
            r5.addPerson(r3)
            goto L39f
        L3b3:
            java.util.ArrayList r0 = r2.f2703d
            int r3 = r0.size()
            if (r3 <= 0) goto L471
            android.os.Bundle r3 = r2.f2709j
            if (r3 != 0) goto L3c6
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            r2.f2709j = r3
        L3c6:
            android.os.Bundle r3 = r2.f2709j
            java.lang.String r5 = "android.car.EXTENSIONS"
            android.os.Bundle r3 = r3.getBundle(r5)
            if (r3 != 0) goto L3d5
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
        L3d5:
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>(r3)
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            r8 = 0
        L3e0:
            int r9 = r0.size()
            if (r8 >= r9) goto L452
            java.lang.String r9 = java.lang.Integer.toString(r8)
            java.lang.Object r10 = r0.get(r8)
            Q0.c r10 = (Q0.c) r10
            android.os.Bundle r12 = new android.os.Bundle
            r12.<init>()
            androidx.core.graphics.drawable.IconCompat r13 = r10.f2694b
            if (r13 != 0) goto L403
            int r13 = r10.f2697e
            if (r13 == 0) goto L403
            androidx.core.graphics.drawable.IconCompat r13 = androidx.core.graphics.drawable.IconCompat.a(r13)
            r10.f2694b = r13
        L403:
            androidx.core.graphics.drawable.IconCompat r13 = r10.f2694b
            if (r13 == 0) goto L40c
            int r13 = r13.b()
            goto L40d
        L40c:
            r13 = 0
        L40d:
            java.lang.String r14 = "icon"
            r12.putInt(r14, r13)
            java.lang.String r13 = "title"
            java.lang.CharSequence r14 = r10.f2698f
            r12.putCharSequence(r13, r14)
            java.lang.String r13 = "actionIntent"
            android.app.PendingIntent r14 = r10.f2699g
            r12.putParcelable(r13, r14)
            android.os.Bundle r13 = r10.f2693a
            if (r13 == 0) goto L42a
            android.os.Bundle r14 = new android.os.Bundle
            r14.<init>(r13)
            goto L42f
        L42a:
            android.os.Bundle r14 = new android.os.Bundle
            r14.<init>()
        L42f:
            boolean r13 = r10.f2695c
            r14.putBoolean(r11, r13)
            java.lang.String r13 = "extras"
            r12.putBundle(r13, r14)
            java.lang.String r13 = "remoteInputs"
            r14 = 0
            r12.putParcelableArray(r13, r14)
            java.lang.String r13 = "showsUserInterface"
            boolean r10 = r10.f2696d
            r12.putBoolean(r13, r10)
            java.lang.String r10 = "semanticAction"
            r13 = 0
            r12.putInt(r10, r13)
            r7.putBundle(r9, r12)
            int r8 = r8 + 1
            goto L3e0
        L452:
            java.lang.String r0 = "invisible_actions"
            r3.putBundle(r0, r7)
            r6.putBundle(r0, r7)
            android.os.Bundle r0 = r2.f2709j
            if (r0 != 0) goto L465
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r2.f2709j = r0
        L465:
            android.os.Bundle r0 = r2.f2709j
            r0.putBundle(r5, r3)
            java.lang.Object r0 = r1.f1270c
            android.os.Bundle r0 = (android.os.Bundle) r0
            r0.putBundle(r5, r6)
        L471:
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            android.os.Bundle r5 = r2.f2709j
            r3.setExtras(r5)
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            r5 = 0
            r3.setRemoteInputHistory(r5)
            r3 = 26
            if (r0 < r3) goto L4c6
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            Q0.e.e(r3)
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            Q0.e.g(r3)
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            Q0.e.h(r3)
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            Q0.e.i(r3)
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            Q0.e.f(r3)
            boolean r3 = android.text.TextUtils.isEmpty(r17)
            if (r3 != 0) goto L4c6
            java.lang.Object r3 = r1.f1269b
            android.app.Notification$Builder r3 = (android.app.Notification.Builder) r3
            r5 = 0
            android.app.Notification$Builder r3 = r3.setSound(r5)
            r6 = 0
            android.app.Notification$Builder r3 = r3.setDefaults(r6)
            android.app.Notification$Builder r3 = r3.setLights(r6, r6, r6)
            r3.setVibrate(r5)
        L4c6:
            r3 = 28
            if (r0 < r3) goto L4d4
            java.util.Iterator r3 = r4.iterator()
            boolean r4 = r3.hasNext()
            if (r4 != 0) goto L4d7
        L4d4:
            r3 = 29
            goto L4e4
        L4d7:
            java.lang.Object r0 = r3.next()
            r0.getClass()
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L4e4:
            if (r0 < r3) goto L4f6
            java.lang.Object r0 = r1.f1269b
            android.app.Notification$Builder r0 = (android.app.Notification.Builder) r0
            boolean r2 = r2.f2711l
            Q0.g.b(r0, r2)
            java.lang.Object r0 = r1.f1269b
            android.app.Notification$Builder r0 = (android.app.Notification.Builder) r0
            Q0.g.c(r0)
        L4f6:
            return
    }

    public n(androidx.lifecycle.T r2, androidx.lifecycle.Q r3, g1.AbstractC0353b r4) {
            r1 = this;
            java.lang.String r0 = "store"
            D1.i.e(r2, r0)
            java.lang.String r0 = "extras"
            D1.i.e(r4, r0)
            r1.<init>()
            r1.f1269b = r2
            r1.f1268a = r3
            r1.f1270c = r4
            return
    }

    public /* synthetic */ n(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            r0.f1269b = r1
            r0.f1268a = r2
            r0.f1270c = r3
            r0.<init>()
            return
    }

    public n(java.util.regex.Matcher r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "input"
            D1.i.e(r3, r0)
            r1.<init>()
            r1.f1269b = r2
            r1.f1268a = r3
            return
    }

    public n(q0.C0743D r2) {
            r1 = this;
            r1.<init>()
            r1.f1269b = r2
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f1270c = r0
            r1.f1268a = r2
            return
    }

    public void A(long r2) {
            r1 = this;
            java.lang.Object r0 = r1.f1270c
            b0.b r0 = (b0.C0273b) r0
            b0.a r0 = r0.f3753d
            r0.f3752d = r2
            return
    }

    public void B() {
            r4 = this;
            java.lang.Object r0 = r4.f1269b
            P.l r0 = (P.l) r0
            java.util.LinkedHashMap r1 = r0.f2463c
            java.lang.Object r2 = r4.f1268a
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.remove(r2)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L19
            java.lang.Object r3 = r4.f1270c
            A.K r3 = (A.K) r3
            r1.remove(r3)
        L19:
            if (r1 == 0) goto L26
            boolean r3 = r1.isEmpty()
            if (r3 != 0) goto L26
            java.util.LinkedHashMap r0 = r0.f2463c
            r0.put(r2, r1)
        L26:
            return
    }

    public void C() {
            r2 = this;
            java.lang.Object r0 = r2.f1270c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L17
            int r1 = r0.size()
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.remove(r1)
            r2.f1268a = r0
            return
        L17:
            java.lang.String r0 = "empty stack"
            G.C0089d.S(r0)
            r0 = 0
            throw r0
    }

    public void a(long r21, java.util.List r23, boolean r24) {
            r20 = this;
            r0 = r20
            r1 = r21
            java.lang.Object r3 = r0.f1268a
            k0.h r3 = (k0.C0400h) r3
            java.lang.Object r4 = r0.f1270c
            j.t r4 = (j.t) r4
            r5 = 0
            r4.f4310e = r5
            long[] r6 = r4.f4306a
            long[] r7 = j.F.f4243a
            r8 = 255(0xff, double:1.26E-321)
            r10 = 7
            if (r6 == r7) goto L2e
            s1.k.y0(r6)
            long[] r6 = r4.f4306a
            int r7 = r4.f4309d
            int r11 = r7 >> 3
            r7 = r7 & r10
            int r7 = r7 << 3
            r12 = r6[r11]
            long r14 = r8 << r7
            long r8 = ~r14
            long r7 = r12 & r8
            long r7 = r7 | r14
            r6[r11] = r7
        L2e:
            java.lang.Object[] r6 = r4.f4308c
            int r7 = r4.f4309d
            s1.k.x0(r6, r5, r7)
            int r6 = r4.f4309d
            int r6 = j.F.c(r6)
            int r7 = r4.f4310e
            int r6 = r6 - r7
            r4.f4311f = r6
            int r6 = r23.size()
            r7 = 1
            r11 = r3
            r8 = r5
            r9 = r7
        L48:
            if (r8 >= r6) goto Lc2
            r12 = r23
            java.lang.Object r13 = r12.get(r8)
            S.p r13 = (S.p) r13
            if (r9 == 0) goto L9b
            I.d r14 = r11.f4442a
            int r15 = r14.f1755f
            if (r15 <= 0) goto L76
            java.lang.Object[] r14 = r14.f1753d
            r18 = r5
        L5e:
            r19 = r14[r18]
            r5 = r19
            k0.g r5 = (k0.C0399g) r5
            S.p r5 = r5.f4434b
            boolean r5 = D1.i.a(r5, r13)
            if (r5 == 0) goto L6d
            goto L78
        L6d:
            int r5 = r18 + 1
            if (r5 < r15) goto L72
            goto L76
        L72:
            r18 = r5
            r5 = 0
            goto L5e
        L76:
            r19 = 0
        L78:
            r5 = r19
            k0.g r5 = (k0.C0399g) r5
            if (r5 == 0) goto L9a
            r5.f4440h = r7
            L.m r11 = r5.f4435c
            r11.a(r1)
            java.lang.Object r11 = r4.b(r1)
            if (r11 != 0) goto L93
            j.x r11 = new j.x
            r11.<init>()
            r4.d(r1, r11)
        L93:
            j.x r11 = (j.x) r11
            r11.a(r5)
        L98:
            r11 = r5
            goto Lbe
        L9a:
            r9 = 0
        L9b:
            k0.g r5 = new k0.g
            r5.<init>(r13)
            L.m r13 = r5.f4435c
            r13.a(r1)
            java.lang.Object r13 = r4.b(r1)
            if (r13 != 0) goto Lb3
            j.x r13 = new j.x
            r13.<init>()
            r4.d(r1, r13)
        Lb3:
            j.x r13 = (j.x) r13
            r13.a(r5)
            I.d r11 = r11.f4442a
            r11.b(r5)
            goto L98
        Lbe:
            int r8 = r8 + 1
            r5 = 0
            goto L48
        Lc2:
            if (r24 == 0) goto L14d
            long[] r1 = r4.f4307b
            java.lang.Object[] r2 = r4.f4308c
            long[] r4 = r4.f4306a
            int r5 = r4.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L14d
            r6 = 0
        Ld0:
            r8 = r4[r6]
            long r11 = ~r8
            long r11 = r11 << r10
            long r11 = r11 & r8
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L13f
            int r11 = r6 - r5
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = 0
        Le9:
            if (r13 >= r11) goto L138
            r14 = 255(0xff, double:1.26E-321)
            long r16 = r8 & r14
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L129
            int r16 = r6 << 3
            int r16 = r16 + r13
            r14 = r1[r16]
            r16 = r2[r16]
            r10 = r16
            j.x r10 = (j.x) r10
            I.d r12 = r3.f4442a
            int r7 = r12.f1755f
            if (r7 <= 0) goto L123
            java.lang.Object[] r12 = r12.f1753d
            r18 = 0
        L10b:
            r19 = r12[r18]
            r0 = r19
            k0.g r0 = (k0.C0399g) r0
            r0.i(r14, r10)
            r16 = r1
            r0 = 1
            int r1 = r18 + 1
            if (r1 < r7) goto L11c
            goto L126
        L11c:
            r0 = r20
            r18 = r1
            r1 = r16
            goto L10b
        L123:
            r16 = r1
            r0 = 1
        L126:
            r1 = 8
            goto L12d
        L129:
            r16 = r1
            r0 = r7
            r1 = r12
        L12d:
            long r8 = r8 >> r1
            int r13 = r13 + 1
            r7 = r0
            r12 = r1
            r1 = r16
            r10 = 7
            r0 = r20
            goto Le9
        L138:
            r16 = r1
            r0 = r7
            r1 = r12
            if (r11 != r1) goto L14d
            goto L142
        L13f:
            r16 = r1
            r0 = r7
        L142:
            if (r6 == r5) goto L14d
            int r6 = r6 + 1
            r7 = r0
            r1 = r16
            r10 = 7
            r0 = r20
            goto Ld0
        L14d:
            return
    }

    public void b() {
            r1 = this;
            java.lang.Object r0 = r1.f1270c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            java.lang.Object r0 = r1.f1269b
            q0.D r0 = (q0.C0743D) r0
            r1.f1268a = r0
            java.lang.Object r0 = r1.f1269b
            q0.D r0 = (q0.C0743D) r0
            r0.L()
            return
    }

    public boolean c(y.s r10, boolean r11) {
            r9 = this;
            java.lang.Object r0 = r9.f1268a
            k0.h r0 = (k0.C0400h) r0
            java.lang.Object r1 = r10.f7949e
            j.m r1 = (j.m) r1
            java.lang.Object r2 = r9.f1269b
            o0.p r2 = (o0.InterfaceC0564p) r2
            boolean r1 = r0.a(r1, r2, r10, r11)
            r2 = 0
            if (r1 != 0) goto L14
            return r2
        L14:
            I.d r1 = r0.f4442a
            int r3 = r1.f1755f
            r4 = 1
            if (r3 <= 0) goto L34
            java.lang.Object[] r5 = r1.f1753d
            r6 = r2
            r7 = r6
        L1f:
            r8 = r5[r6]
            k0.g r8 = (k0.C0399g) r8
            boolean r8 = r8.h(r10, r11)
            if (r8 != 0) goto L2e
            if (r7 == 0) goto L2c
            goto L2e
        L2c:
            r7 = r2
            goto L2f
        L2e:
            r7 = r4
        L2f:
            int r6 = r6 + 1
            if (r6 < r3) goto L1f
            goto L35
        L34:
            r7 = r2
        L35:
            int r11 = r1.f1755f
            if (r11 <= 0) goto L52
            java.lang.Object[] r1 = r1.f1753d
            r3 = r2
            r5 = r3
        L3d:
            r6 = r1[r3]
            k0.g r6 = (k0.C0399g) r6
            boolean r6 = r6.g(r10)
            if (r6 != 0) goto L4c
            if (r5 == 0) goto L4a
            goto L4c
        L4a:
            r5 = r2
            goto L4d
        L4c:
            r5 = r4
        L4d:
            int r3 = r3 + 1
            if (r3 < r11) goto L3d
            goto L53
        L52:
            r5 = r2
        L53:
            r0.c(r10)
            if (r5 != 0) goto L5a
            if (r7 == 0) goto L5b
        L5a:
            r2 = r4
        L5b:
            return r2
    }

    public java.lang.Object d(long r8, long r10, x1.c r12) {
            r7 = this;
            boolean r0 = r12 instanceof j0.C0383a
            if (r0 == 0) goto L14
            r0 = r12
            j0.a r0 = (j0.C0383a) r0
            int r1 = r0.f4343i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f4343i = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            j0.a r0 = new j0.a
            r0.<init>(r7, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.f4341g
            w1.a r0 = w1.a.f7763d
            int r1 = r6.f4343i
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            Y.d.o0(r12)
            goto L53
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            Y.d.o0(r12)
            java.lang.Object r12 = r7.f1269b
            j0.e r12 = (j0.e) r12
            r1 = 0
            if (r12 == 0) goto L46
            boolean r3 = r12.f2873p
            if (r3 == 0) goto L46
            q0.p0 r12 = q0.AbstractC0754f.k(r12)
            r1 = r12
            j0.e r1 = (j0.e) r1
        L46:
            if (r1 == 0) goto L58
            r6.f4343i = r2
            r2 = r8
            r4 = r10
            java.lang.Object r12 = r1.x0(r2, r4, r6)
            if (r12 != r0) goto L53
            return r0
        L53:
            L0.o r12 = (L0.o) r12
            long r8 = r12.f1925a
            goto L5a
        L58:
            r8 = 0
        L5a:
            L0.o r10 = new L0.o
            r10.<init>(r8)
            return r10
    }

    public java.lang.Object e(long r6, x1.c r8) {
            r5 = this;
            boolean r0 = r8 instanceof j0.C0384b
            if (r0 == 0) goto L13
            r0 = r8
            j0.b r0 = (j0.C0384b) r0
            int r1 = r0.f4346i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4346i = r1
            goto L18
        L13:
            j0.b r0 = new j0.b
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f4344g
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f4346i
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            Y.d.o0(r8)
            goto L4f
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            Y.d.o0(r8)
            java.lang.Object r8 = r5.f1269b
            j0.e r8 = (j0.e) r8
            r2 = 0
            if (r8 == 0) goto L44
            boolean r4 = r8.f2873p
            if (r4 == 0) goto L44
            q0.p0 r8 = q0.AbstractC0754f.k(r8)
            r2 = r8
            j0.e r2 = (j0.e) r2
        L44:
            if (r2 == 0) goto L54
            r0.f4346i = r3
            java.lang.Object r8 = r2.z0(r6, r0)
            if (r8 != r1) goto L4f
            return r1
        L4f:
            L0.o r8 = (L0.o) r8
            long r6 = r8.f1925a
            goto L56
        L54:
            r6 = 0
        L56:
            L0.o r8 = new L0.o
            r8.<init>(r6)
            return r8
    }

    public void f(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f1270c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r1 = r2.f1268a
            r0.add(r1)
            r2.f1268a = r3
            return
    }

    public java.lang.Object g() {
            r4 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            long r0 = r0.getId()
            long r2 = G.AbstractC0085b.f1436a
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L11
            java.lang.Object r0 = r4.f1270c
            goto L27
        L11:
            java.lang.Object r2 = r4.f1269b
            java.util.concurrent.atomic.AtomicReference r2 = (java.util.concurrent.atomic.AtomicReference) r2
            java.lang.Object r2 = r2.get()
            O.s r2 = (O.s) r2
            int r0 = r2.a(r0)
            if (r0 < 0) goto L26
            java.lang.Object[] r1 = r2.f2272c
            r0 = r1[r0]
            goto L27
        L26:
            r0 = 0
        L27:
            return r0
    }

    public Z.InterfaceC0215p h() {
            r1 = this;
            java.lang.Object r0 = r1.f1270c
            b0.b r0 = (b0.C0273b) r0
            b0.a r0 = r0.f3753d
            Z.p r0 = r0.f3751c
            return r0
    }

    public java.lang.Object i() {
            r1 = this;
            java.lang.Object r0 = r1.f1268a
            return r0
    }

    public L0.b j() {
            r1 = this;
            java.lang.Object r0 = r1.f1270c
            b0.b r0 = (b0.C0273b) r0
            b0.a r0 = r0.f3753d
            L0.b r0 = r0.f3749a
            return r0
    }

    public c0.C0289b k() {
            r1 = this;
            java.lang.Object r0 = r1.f1268a
            c0.b r0 = (c0.C0289b) r0
            return r0
    }

    public java.util.List l() {
            r1 = this;
            java.lang.Object r0 = r1.f1270c
            L1.d r0 = (L1.d) r0
            if (r0 != 0) goto Ld
            L1.d r0 = new L1.d
            r0.<init>(r1)
            r1.f1270c = r0
        Ld:
            java.lang.Object r0 = r1.f1270c
            L1.d r0 = (L1.d) r0
            D1.i.b(r0)
            return r0
    }

    public w.O m() {
            r1 = this;
            java.lang.Object r0 = r1.f1268a
            w.O r0 = (w.O) r0
            if (r0 == 0) goto L7
            return r0
        L7:
            java.lang.String r0 = "keyboardActions"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    public L0.k n() {
            r1 = this;
            java.lang.Object r0 = r1.f1270c
            b0.b r0 = (b0.C0273b) r0
            b0.a r0 = r0.f3753d
            L0.k r0 = r0.f3750b
            return r0
    }

    public I1.d o() {
            r2 = this;
            java.lang.Object r0 = r2.f1269b
            java.util.regex.Matcher r0 = (java.util.regex.Matcher) r0
            int r1 = r0.start()
            int r0 = r0.end()
            I1.d r0 = a.AbstractC0220a.O(r1, r0)
            return r0
    }

    public long p() {
            r2 = this;
            java.lang.Object r0 = r2.f1270c
            b0.b r0 = (b0.C0273b) r0
            b0.a r0 = r0.f3753d
            long r0 = r0.f3752d
            return r0
    }

    public androidx.lifecycle.O q(D1.e r6, java.lang.String r7) {
            r5 = this;
            java.lang.String r0 = "key"
            D1.i.e(r7, r0)
            java.lang.Object r0 = r5.f1269b
            androidx.lifecycle.T r0 = (androidx.lifecycle.T) r0
            r0.getClass()
            java.util.LinkedHashMap r0 = r0.f3648a
            java.lang.Object r1 = r0.get(r7)
            androidx.lifecycle.O r1 = (androidx.lifecycle.O) r1
            java.lang.String r2 = "jClass"
            java.lang.Class r3 = r6.f932d
            D1.i.e(r3, r2)
            java.util.Map r2 = D1.e.f929e
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>"
            D1.i.c(r2, r4)
            java.lang.Object r2 = r2.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L33
            int r2 = r2.intValue()
            boolean r2 = D1.w.e(r2, r1)
            goto L45
        L33:
            boolean r2 = r3.isPrimitive()
            if (r2 == 0) goto L41
            D1.e r2 = D1.u.a(r3)
            java.lang.Class r3 = a.AbstractC0220a.D(r2)
        L41:
            boolean r2 = r3.isInstance(r1)
        L45:
            java.lang.Object r3 = r5.f1268a
            androidx.lifecycle.Q r3 = (androidx.lifecycle.Q) r3
            if (r2 == 0) goto L66
            boolean r6 = r3 instanceof androidx.lifecycle.M
            if (r6 == 0) goto L60
            androidx.lifecycle.M r3 = (androidx.lifecycle.M) r3
            D1.i.b(r1)
            androidx.lifecycle.p r6 = r3.f3639d
            if (r6 == 0) goto L60
            k1.e r7 = r3.f3640e
            D1.i.b(r7)
            androidx.lifecycle.J.a(r1, r7, r6)
        L60:
            java.lang.String r6 = "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel"
            D1.i.c(r1, r6)
            return r1
        L66:
            g1.c r1 = new g1.c
            java.lang.Object r2 = r5.f1270c
            g1.b r2 = (g1.AbstractC0353b) r2
            r1.<init>(r2)
            i1.d r2 = i1.C0371d.f4221a
            java.util.LinkedHashMap r4 = r1.f4169a
            r4.put(r2, r7)
            androidx.lifecycle.O r6 = r3.a(r6, r1)     // Catch: java.lang.AbstractMethodError -> L7b
            goto L8c
        L7b:
            java.lang.Class r2 = a.AbstractC0220a.C(r6)     // Catch: java.lang.AbstractMethodError -> L84
            androidx.lifecycle.O r6 = r3.c(r2, r1)     // Catch: java.lang.AbstractMethodError -> L84
            goto L8c
        L84:
            java.lang.Class r6 = a.AbstractC0220a.C(r6)
            androidx.lifecycle.O r6 = r3.b(r6)
        L8c:
            java.lang.String r1 = "viewModel"
            D1.i.e(r6, r1)
            java.lang.Object r7 = r0.put(r7, r6)
            androidx.lifecycle.O r7 = (androidx.lifecycle.O) r7
            if (r7 == 0) goto L9c
            r7.b()
        L9c:
            return r6
    }

    public boolean r(java.lang.CharSequence r8, int r9, int r10, c1.u r11) {
            r7 = this;
            r0 = 1
            int r1 = r11.f3951c
            r1 = r1 & 3
            r2 = 2
            r3 = 0
            if (r1 != 0) goto L61
            java.lang.Object r1 = r7.f1270c
            c1.d r1 = (c1.d) r1
            d1.a r4 = r11.c()
            r5 = 8
            int r5 = r4.a(r5)
            if (r5 == 0) goto L21
            java.nio.ByteBuffer r6 = r4.f3972b
            int r4 = r4.f3971a
            int r5 = r5 + r4
            r6.getShort(r5)
        L21:
            r1.getClass()
            java.lang.ThreadLocal r4 = c1.d.f3901b
            java.lang.Object r5 = r4.get()
            if (r5 != 0) goto L34
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r4.set(r5)
        L34:
            java.lang.Object r4 = r4.get()
            java.lang.StringBuilder r4 = (java.lang.StringBuilder) r4
            r4.setLength(r3)
        L3d:
            if (r9 >= r10) goto L48
            char r5 = r8.charAt(r9)
            r4.append(r5)
            int r9 = r9 + r0
            goto L3d
        L48:
            android.text.TextPaint r8 = r1.f3902a
            java.lang.String r9 = r4.toString()
            int r10 = T0.b.f2893a
            boolean r8 = r8.hasGlyph(r9)
            int r9 = r11.f3951c
            r9 = r9 & 4
            if (r8 == 0) goto L5d
            r8 = r9 | 2
            goto L5f
        L5d:
            r8 = r9 | 1
        L5f:
            r11.f3951c = r8
        L61:
            int r8 = r11.f3951c
            r8 = r8 & 3
            if (r8 != r2) goto L68
            goto L69
        L68:
            r0 = r3
        L69:
            return r0
    }

    public boolean s() {
            r2 = this;
            java.lang.Object r0 = r2.f1269b
            E0.t r0 = (E0.t) r0
            java.lang.Object r0 = r0.f1009d
            java.lang.Object r1 = r2.f1268a
            if (r0 != r1) goto L19
            java.lang.Object r0 = r2.f1270c
            F0.n r0 = (F0.n) r0
            if (r0 == 0) goto L17
            boolean r0 = r0.s()
            if (r0 == 0) goto L17
            goto L19
        L17:
            r0 = 0
            goto L1a
        L19:
            r0 = 1
        L1a:
            return r0
    }

    public void t() {
            r1 = this;
            java.lang.Object r0 = r1.f1269b
            q0.D r0 = (q0.C0743D) r0
            r0.w r0 = r0.f6107l
            if (r0 == 0) goto Lb
            r0.w()
        Lb:
            return
    }

    public java.lang.Object u(java.lang.CharSequence r17, int r18, int r19, int r20, boolean r21, c1.o r22) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            r3 = r20
            r4 = r22
            D0.b r5 = new D0.b
            java.lang.Object r6 = r0.f1268a
            c1.t r6 = (c1.t) r6
            java.lang.Object r6 = r6.f3946f
            c1.s r6 = (c1.s) r6
            r5.<init>(r6)
            int r6 = java.lang.Character.codePointAt(r17, r18)
            r7 = 1
            r8 = 0
            r9 = r6
            r11 = r7
            r10 = r8
            r6 = r18
        L22:
            r8 = r6
        L23:
            r12 = 2
            if (r6 >= r2) goto Ld8
            if (r10 >= r3) goto Ld8
            if (r11 == 0) goto Ld8
            java.lang.Object r13 = r5.f914f
            c1.s r13 = (c1.s) r13
            android.util.SparseArray r13 = r13.f3942a
            if (r13 != 0) goto L34
            r13 = 0
            goto L3a
        L34:
            java.lang.Object r13 = r13.get(r9)
            c1.s r13 = (c1.s) r13
        L3a:
            int r14 = r5.f910b
            r15 = 3
            if (r14 == r12) goto L4e
            if (r13 != 0) goto L46
            r5.c()
        L44:
            r13 = r7
            goto L92
        L46:
            r5.f910b = r12
            r5.f914f = r13
            r5.f912d = r7
        L4c:
            r13 = r12
            goto L92
        L4e:
            if (r13 == 0) goto L58
            r5.f914f = r13
            int r13 = r5.f912d
            int r13 = r13 + r7
            r5.f912d = r13
            goto L4c
        L58:
            r13 = 65038(0xfe0e, float:9.1138E-41)
            if (r9 != r13) goto L61
            r5.c()
            goto L44
        L61:
            r13 = 65039(0xfe0f, float:9.1139E-41)
            if (r9 != r13) goto L67
            goto L4c
        L67:
            java.lang.Object r13 = r5.f914f
            c1.s r13 = (c1.s) r13
            c1.u r14 = r13.f3943b
            if (r14 == 0) goto L8e
            int r14 = r5.f912d
            if (r14 != r7) goto L88
            boolean r13 = r5.d()
            if (r13 == 0) goto L84
            java.lang.Object r13 = r5.f914f
            c1.s r13 = (c1.s) r13
            r5.f915g = r13
            r5.c()
        L82:
            r13 = r15
            goto L92
        L84:
            r5.c()
            goto L44
        L88:
            r5.f915g = r13
            r5.c()
            goto L82
        L8e:
            r5.c()
            goto L44
        L92:
            r5.f911c = r9
            if (r13 == r7) goto Lc6
            if (r13 == r12) goto Lb7
            if (r13 == r15) goto L9b
            goto L23
        L9b:
            if (r21 != 0) goto La9
            java.lang.Object r12 = r5.f915g
            c1.s r12 = (c1.s) r12
            c1.u r12 = r12.f3943b
            boolean r12 = r0.r(r1, r8, r6, r12)
            if (r12 != 0) goto L22
        La9:
            java.lang.Object r11 = r5.f915g
            c1.s r11 = (c1.s) r11
            c1.u r11 = r11.f3943b
            boolean r11 = r4.d(r1, r8, r6, r11)
            int r10 = r10 + 1
            goto L22
        Lb7:
            int r12 = java.lang.Character.charCount(r9)
            int r12 = r12 + r6
            if (r12 >= r2) goto Lc3
            int r6 = java.lang.Character.codePointAt(r1, r12)
            r9 = r6
        Lc3:
            r6 = r12
            goto L23
        Lc6:
            int r6 = java.lang.Character.codePointAt(r1, r8)
            int r6 = java.lang.Character.charCount(r6)
            int r6 = r6 + r8
            if (r6 >= r2) goto L22
            int r8 = java.lang.Character.codePointAt(r1, r6)
            r9 = r8
            goto L22
        Ld8:
            int r2 = r5.f910b
            if (r2 != r12) goto L109
            java.lang.Object r2 = r5.f914f
            c1.s r2 = (c1.s) r2
            c1.u r2 = r2.f3943b
            if (r2 == 0) goto L109
            int r2 = r5.f912d
            if (r2 > r7) goto Lee
            boolean r2 = r5.d()
            if (r2 == 0) goto L109
        Lee:
            if (r10 >= r3) goto L109
            if (r11 == 0) goto L109
            if (r21 != 0) goto L100
            java.lang.Object r2 = r5.f914f
            c1.s r2 = (c1.s) r2
            c1.u r2 = r2.f3943b
            boolean r2 = r0.r(r1, r8, r6, r2)
            if (r2 != 0) goto L109
        L100:
            java.lang.Object r2 = r5.f914f
            c1.s r2 = (c1.s) r2
            c1.u r2 = r2.f3943b
            r4.d(r1, r8, r6, r2)
        L109:
            java.lang.Object r1 = r22.a()
            return r1
    }

    public void v(java.lang.Object r6) {
            r5 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            long r0 = r0.getId()
            long r2 = G.AbstractC0085b.f1436a
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L11
            r5.f1270c = r6
            goto L30
        L11:
            java.lang.Object r2 = r5.f1268a
            monitor-enter(r2)
            java.lang.Object r3 = r5.f1269b     // Catch: java.lang.Throwable -> L31
            java.util.concurrent.atomic.AtomicReference r3 = (java.util.concurrent.atomic.AtomicReference) r3     // Catch: java.lang.Throwable -> L31
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L31
            O.s r3 = (O.s) r3     // Catch: java.lang.Throwable -> L31
            int r4 = r3.a(r0)     // Catch: java.lang.Throwable -> L31
            if (r4 >= 0) goto L33
            java.lang.Object r4 = r5.f1269b     // Catch: java.lang.Throwable -> L31
            java.util.concurrent.atomic.AtomicReference r4 = (java.util.concurrent.atomic.AtomicReference) r4     // Catch: java.lang.Throwable -> L31
            O.s r6 = r3.b(r0, r6)     // Catch: java.lang.Throwable -> L31
            r4.set(r6)     // Catch: java.lang.Throwable -> L31
            monitor-exit(r2)
        L30:
            return
        L31:
            r6 = move-exception
            goto L39
        L33:
            java.lang.Object[] r0 = r3.f2272c     // Catch: java.lang.Throwable -> L31
            r0[r4] = r6     // Catch: java.lang.Throwable -> L31
            monitor-exit(r2)
            return
        L39:
            monitor-exit(r2)
            throw r6
    }

    public void w(Z.InterfaceC0215p r2) {
            r1 = this;
            java.lang.Object r0 = r1.f1270c
            b0.b r0 = (b0.C0273b) r0
            b0.a r0 = r0.f3753d
            r0.f3751c = r2
            return
    }

    public void x(L0.b r2) {
            r1 = this;
            java.lang.Object r0 = r1.f1270c
            b0.b r0 = (b0.C0273b) r0
            b0.a r0 = r0.f3753d
            r0.f3749a = r2
            return
    }

    public void y(c0.C0289b r1) {
            r0 = this;
            r0.f1268a = r1
            return
    }

    public void z(L0.k r2) {
            r1 = this;
            java.lang.Object r0 = r1.f1270c
            b0.b r0 = (b0.C0273b) r0
            b0.a r0 = r0.f3753d
            r0.f3750b = r2
            return
    }
}
