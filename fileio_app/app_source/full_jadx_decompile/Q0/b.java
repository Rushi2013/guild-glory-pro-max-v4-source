package Q0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class b extends android.app.Activity implements androidx.lifecycle.InterfaceC0260u, Y0.InterfaceC0181d {
    private final j.H extraDataMap;
    private final androidx.lifecycle.w lifecycleRegistry;

    public b() {
            r2 = this;
            r2.<init>()
            j.H r0 = new j.H
            r1 = 0
            r0.<init>(r1)
            r2.extraDataMap = r0
            androidx.lifecycle.w r0 = new androidx.lifecycle.w
            r0.<init>(r2)
            r2.lifecycleRegistry = r0
            return
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(android.view.KeyEvent r12) {
            r11 = this;
            java.lang.String r0 = "event"
            D1.i.e(r12, r0)
            android.view.Window r0 = r11.getWindow()
            android.view.View r0 = r0.getDecorView()
            java.lang.String r1 = "window.decorView"
            D1.i.d(r0, r1)
            boolean r0 = Y.f.q(r0, r12)
            r1 = 1
            if (r0 == 0) goto L1b
            goto L148
        L1b:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            if (r0 < r2) goto L28
            boolean r12 = r11.superDispatchKeyEvent(r12)
            r1 = r12
            goto L148
        L28:
            r11.onUserInteraction()
            android.view.Window r0 = r11.getWindow()
            r3 = 8
            boolean r3 = r0.hasFeature(r3)
            r4 = 0
            if (r3 == 0) goto L78
            android.app.ActionBar r3 = r11.getActionBar()
            int r5 = r12.getKeyCode()
            r6 = 82
            if (r5 != r6) goto L78
            if (r3 == 0) goto L78
            boolean r5 = Y.f.f3101a
            if (r5 != 0) goto L5e
            java.lang.Class r5 = r3.getClass()     // Catch: java.lang.NoSuchMethodException -> L5c
            java.lang.String r6 = "onMenuKeyEvent"
            java.lang.Class<android.view.KeyEvent> r7 = android.view.KeyEvent.class
            java.lang.Class[] r7 = new java.lang.Class[]{r7}     // Catch: java.lang.NoSuchMethodException -> L5c
            java.lang.reflect.Method r5 = r5.getMethod(r6, r7)     // Catch: java.lang.NoSuchMethodException -> L5c
            Y.f.f3102b = r5     // Catch: java.lang.NoSuchMethodException -> L5c
        L5c:
            Y.f.f3101a = r1
        L5e:
            java.lang.reflect.Method r5 = Y.f.f3102b
            if (r5 == 0) goto L6c
            java.lang.Object[] r6 = new java.lang.Object[]{r12}     // Catch: java.lang.Throwable -> L6c
            java.lang.Object r3 = r5.invoke(r3, r6)     // Catch: java.lang.Throwable -> L6c
            if (r3 != 0) goto L6e
        L6c:
            r3 = r4
            goto L74
        L6e:
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Throwable -> L6c
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Throwable -> L6c
        L74:
            if (r3 == 0) goto L78
            goto L148
        L78:
            boolean r3 = r0.superDispatchKeyEvent(r12)
            if (r3 == 0) goto L80
            goto L148
        L80:
            android.view.View r0 = r0.getDecorView()
            int r3 = Y0.AbstractC0197u.f3180a
            int r3 = android.os.Build.VERSION.SDK_INT
            r5 = 0
            if (r3 < r2) goto L8d
            goto L13b
        L8d:
            java.util.ArrayList r2 = Y0.C0196t.f3176d
            r2 = 2131034188(0x7f05004c, float:1.7678886E38)
            java.lang.Object r3 = r0.getTag(r2)
            Y0.t r3 = (Y0.C0196t) r3
            if (r3 != 0) goto La8
            Y0.t r3 = new Y0.t
            r3.<init>()
            r3.f3177a = r5
            r3.f3178b = r5
            r3.f3179c = r5
            r0.setTag(r2, r3)
        La8:
            int r2 = r12.getAction()
            if (r2 != 0) goto L10d
            java.util.WeakHashMap r2 = r3.f3177a
            if (r2 == 0) goto Lb5
            r2.clear()
        Lb5:
            java.util.ArrayList r2 = Y0.C0196t.f3176d
            boolean r6 = r2.isEmpty()
            if (r6 == 0) goto Lbe
            goto L10d
        Lbe:
            monitor-enter(r2)
            java.util.WeakHashMap r6 = r3.f3177a     // Catch: java.lang.Throwable -> Lcb
            if (r6 != 0) goto Lcd
            java.util.WeakHashMap r6 = new java.util.WeakHashMap     // Catch: java.lang.Throwable -> Lcb
            r6.<init>()     // Catch: java.lang.Throwable -> Lcb
            r3.f3177a = r6     // Catch: java.lang.Throwable -> Lcb
            goto Lcd
        Lcb:
            r12 = move-exception
            goto L10b
        Lcd:
            int r6 = r2.size()     // Catch: java.lang.Throwable -> Lcb
            int r6 = r6 - r1
        Ld2:
            if (r6 < 0) goto L109
            java.util.ArrayList r7 = Y0.C0196t.f3176d     // Catch: java.lang.Throwable -> Lcb
            java.lang.Object r8 = r7.get(r6)     // Catch: java.lang.Throwable -> Lcb
            java.lang.ref.WeakReference r8 = (java.lang.ref.WeakReference) r8     // Catch: java.lang.Throwable -> Lcb
            java.lang.Object r8 = r8.get()     // Catch: java.lang.Throwable -> Lcb
            android.view.View r8 = (android.view.View) r8     // Catch: java.lang.Throwable -> Lcb
            if (r8 != 0) goto Le8
            r7.remove(r6)     // Catch: java.lang.Throwable -> Lcb
            goto L106
        Le8:
            java.util.WeakHashMap r7 = r3.f3177a     // Catch: java.lang.Throwable -> Lcb
            java.lang.Boolean r9 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> Lcb
            r7.put(r8, r9)     // Catch: java.lang.Throwable -> Lcb
            android.view.ViewParent r7 = r8.getParent()     // Catch: java.lang.Throwable -> Lcb
        Lf3:
            boolean r8 = r7 instanceof android.view.View     // Catch: java.lang.Throwable -> Lcb
            if (r8 == 0) goto L106
            java.util.WeakHashMap r8 = r3.f3177a     // Catch: java.lang.Throwable -> Lcb
            r9 = r7
            android.view.View r9 = (android.view.View) r9     // Catch: java.lang.Throwable -> Lcb
            java.lang.Boolean r10 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> Lcb
            r8.put(r9, r10)     // Catch: java.lang.Throwable -> Lcb
            android.view.ViewParent r7 = r7.getParent()     // Catch: java.lang.Throwable -> Lcb
            goto Lf3
        L106:
            int r6 = r6 + (-1)
            goto Ld2
        L109:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lcb
            goto L10d
        L10b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lcb
            throw r12
        L10d:
            android.view.View r2 = r3.a(r0)
            int r6 = r12.getAction()
            if (r6 != 0) goto L138
            int r6 = r12.getKeyCode()
            if (r2 == 0) goto L138
            boolean r7 = android.view.KeyEvent.isModifierKey(r6)
            if (r7 != 0) goto L138
            android.util.SparseArray r7 = r3.f3178b
            if (r7 != 0) goto L12e
            android.util.SparseArray r7 = new android.util.SparseArray
            r7.<init>()
            r3.f3178b = r7
        L12e:
            android.util.SparseArray r3 = r3.f3178b
            java.lang.ref.WeakReference r7 = new java.lang.ref.WeakReference
            r7.<init>(r2)
            r3.put(r6, r7)
        L138:
            if (r2 == 0) goto L13b
            r4 = r1
        L13b:
            if (r4 == 0) goto L13e
            goto L148
        L13e:
            if (r0 == 0) goto L144
            android.view.KeyEvent$DispatcherState r5 = r0.getKeyDispatcherState()
        L144:
            boolean r1 = r12.dispatch(r11, r5, r11)
        L148:
            return r1
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(android.view.KeyEvent r3) {
            r2 = this;
            java.lang.String r0 = "event"
            D1.i.e(r3, r0)
            android.view.Window r0 = r2.getWindow()
            android.view.View r0 = r0.getDecorView()
            java.lang.String r1 = "window.decorView"
            D1.i.d(r0, r1)
            boolean r0 = Y.f.q(r0, r3)
            if (r0 == 0) goto L1a
            r3 = 1
            goto L1e
        L1a:
            boolean r3 = super.dispatchKeyShortcutEvent(r3)
        L1e:
            return r3
    }

    @r1.InterfaceC0859a
    public <T extends Q0.a> T getExtraData(java.lang.Class<T> r2) {
            r1 = this;
            java.lang.String r0 = "extraDataClass"
            D1.i.e(r2, r0)
            j.H r0 = r1.extraDataMap
            java.lang.Object r2 = r0.get(r2)
            if (r2 != 0) goto Lf
            r2 = 0
            return r2
        Lf:
            java.lang.ClassCastException r2 = new java.lang.ClassCastException
            r2.<init>()
            throw r2
    }

    @Override // androidx.lifecycle.InterfaceC0260u
    public androidx.lifecycle.AbstractC0256p getLifecycle() {
            r1 = this;
            androidx.lifecycle.w r0 = r1.lifecycleRegistry
            return r0
    }

    @Override // android.app.Activity
    public void onCreate(android.os.Bundle r1) {
            r0 = this;
            super.onCreate(r1)
            int r1 = androidx.lifecycle.E.f3614e
            androidx.lifecycle.C.b(r0)
            return
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(android.os.Bundle r4) {
            r3 = this;
            java.lang.String r0 = "outState"
            D1.i.e(r4, r0)
            androidx.lifecycle.w r0 = r3.lifecycleRegistry
            androidx.lifecycle.o r1 = androidx.lifecycle.EnumC0255o.f3669f
            java.lang.String r2 = "setCurrentState"
            r0.d(r2)
            r0.f(r1)
            super.onSaveInstanceState(r4)
            return
    }

    @r1.InterfaceC0859a
    public void putExtraData(Q0.a r2) {
            r1 = this;
            java.lang.String r0 = "extraData"
            D1.i.e(r2, r0)
            r2 = 0
            throw r2
    }

    public final boolean shouldDumpInternalState(java.lang.String[] r4) {
            r3 = this;
            r0 = 1
            r1 = 0
            if (r4 == 0) goto L5c
            int r2 = r4.length
            if (r2 != 0) goto L8
            goto L5c
        L8:
            r4 = r4[r1]
            int r2 = r4.hashCode()
            switch(r2) {
                case -645125871: goto L4c;
                case 100470631: goto L3c;
                case 472614934: goto L33;
                case 1159329357: goto L23;
                case 1455016274: goto L12;
                default: goto L11;
            }
        L11:
            goto L5c
        L12:
            java.lang.String r2 = "--autofill"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L1b
            goto L5c
        L1b:
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r4 < r2) goto L5c
        L21:
            r1 = r0
            goto L5c
        L23:
            java.lang.String r2 = "--contentcapture"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L2c
            goto L5c
        L2c:
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 29
            if (r4 < r2) goto L5c
            goto L21
        L33:
            java.lang.String r2 = "--list-dumpables"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L45
            goto L5c
        L3c:
            java.lang.String r2 = "--dump-dumpable"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L45
            goto L5c
        L45:
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r4 < r2) goto L5c
            goto L21
        L4c:
            java.lang.String r2 = "--translation"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L55
            goto L5c
        L55:
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r4 < r2) goto L5c
            goto L21
        L5c:
            r4 = r1 ^ 1
            return r4
    }

    @Override // Y0.InterfaceC0181d
    public boolean superDispatchKeyEvent(android.view.KeyEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            D1.i.e(r2, r0)
            boolean r2 = super.dispatchKeyEvent(r2)
            return r2
    }
}
