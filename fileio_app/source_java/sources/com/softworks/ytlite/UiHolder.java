package com.softworks.ytlite;
/* compiled from: UiHolder.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\tR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/softworks/ytlite/UiHolder;", "", "()V", "<set-?>", "Landroid/widget/FrameLayout;", "root", "getRoot", "()Landroid/widget/FrameLayout;", "attach", "", "activity", "Landroid/app/Activity;", "detach", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class UiHolder {
    public static final com.softworks.ytlite.UiHolder INSTANCE = null;
    private static android.widget.FrameLayout root;

    static {
            com.softworks.ytlite.UiHolder r0 = new com.softworks.ytlite.UiHolder
            r0.<init>()
            com.softworks.ytlite.UiHolder.INSTANCE = r0
            return
    }

    private UiHolder() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void attach(android.app.Activity r4) {
            r3 = this;
            r0 = 8
            byte[] r1 = new byte[r0]
            r1 = {x0050: FILL_ARRAY_DATA  , data: [-114, -33, -105, -74, -104, -33, 35, 57} // fill-array
            byte[] r0 = new byte[r0]
            r0 = {x0058: FILL_ARRAY_DATA  , data: [-17, -68, -29, -33, -18, -74, 87, 64} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.widget.FrameLayout r0 = com.softworks.ytlite.UiHolder.root
            if (r0 == 0) goto L18
            return
        L18:
            android.widget.FrameLayout r0 = new android.widget.FrameLayout
            r1 = r4
            android.content.Context r1 = (android.content.Context) r1
            r0.<init>(r1)
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r2 = -1
            r1.<init>(r2, r2)
            android.view.ViewGroup$LayoutParams r1 = (android.view.ViewGroup.LayoutParams) r1
            r0.setLayoutParams(r1)
            r1 = 0
            r0.setClickable(r1)
            r0.setVisibility(r1)
            android.view.Window r1 = r4.getWindow()
            android.view.View r1 = r1.getDecorView()
            boolean r2 = r1 instanceof android.view.ViewGroup
            if (r2 == 0) goto L43
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            goto L44
        L43:
            r1 = 0
        L44:
            if (r1 != 0) goto L47
            return
        L47:
            r2 = r0
            android.view.View r2 = (android.view.View) r2
            r1.addView(r2)
            com.softworks.ytlite.UiHolder.root = r0
            return
    }

    public final void detach() {
            r5 = this;
            android.widget.FrameLayout r0 = com.softworks.ytlite.UiHolder.root
            r1 = 0
            if (r0 == 0) goto L23
            r2 = 0
            android.view.ViewParent r3 = r0.getParent()     // Catch: java.lang.Throwable -> L1e
            boolean r4 = r3 instanceof android.view.ViewGroup     // Catch: java.lang.Throwable -> L1e
            if (r4 == 0) goto L12
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3     // Catch: java.lang.Throwable -> L1e
            goto L13
        L12:
            r3 = r1
        L13:
            if (r3 == 0) goto L21
            r4 = r0
            android.view.View r4 = (android.view.View) r4     // Catch: java.lang.Throwable -> L1e
            r3.removeView(r4)     // Catch: java.lang.Throwable -> L1e
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1e
            goto L21
        L1e:
            r3 = move-exception
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L21:
        L23:
            com.softworks.ytlite.UiHolder.root = r1
            return
    }

    public final android.widget.FrameLayout getRoot() {
            r1 = this;
            android.widget.FrameLayout r0 = com.softworks.ytlite.UiHolder.root
            return r0
    }
}
