package t0;
/* renamed from: t0.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0913a extends android.view.ActionMode.Callback2 {

    /* renamed from: a  reason: collision with root package name */
    public final t0.C0914b f7290a;

    public C0913a(t0.C0914b r1) {
            r0 = this;
            r0.<init>()
            r0.f7290a = r1
            return
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(android.view.ActionMode r4, android.view.MenuItem r5) {
            r3 = this;
            t0.b r0 = r3.f7290a
            r0.getClass()
            D1.i.b(r5)
            int r5 = r5.getItemId()
            r1 = 1
            if (r5 != 0) goto L17
            kotlin.jvm.functions.Function0 r5 = r0.f7293c
            if (r5 == 0) goto L36
            r5.invoke()
            goto L36
        L17:
            if (r5 != r1) goto L21
            kotlin.jvm.functions.Function0 r5 = r0.f7294d
            if (r5 == 0) goto L36
            r5.invoke()
            goto L36
        L21:
            r2 = 2
            if (r5 != r2) goto L2c
            kotlin.jvm.functions.Function0 r5 = r0.f7295e
            if (r5 == 0) goto L36
            r5.invoke()
            goto L36
        L2c:
            r2 = 3
            if (r5 != r2) goto L3c
            kotlin.jvm.functions.Function0 r5 = r0.f7296f
            if (r5 == 0) goto L36
            r5.invoke()
        L36:
            if (r4 == 0) goto L3d
            r4.finish()
            goto L3d
        L3c:
            r1 = 0
        L3d:
            return r1
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(android.view.ActionMode r3, android.view.Menu r4) {
            r2 = this;
            t0.b r0 = r2.f7290a
            r0.getClass()
            if (r4 == 0) goto L32
            if (r3 == 0) goto L2a
            kotlin.jvm.functions.Function0 r3 = r0.f7293c
            r1 = 1
            if (r3 == 0) goto L11
            t0.C0914b.a(r1, r4)
        L11:
            kotlin.jvm.functions.Function0 r3 = r0.f7294d
            if (r3 == 0) goto L19
            r3 = 2
            t0.C0914b.a(r3, r4)
        L19:
            kotlin.jvm.functions.Function0 r3 = r0.f7295e
            if (r3 == 0) goto L21
            r3 = 3
            t0.C0914b.a(r3, r4)
        L21:
            kotlin.jvm.functions.Function0 r3 = r0.f7296f
            if (r3 == 0) goto L29
            r3 = 4
            t0.C0914b.a(r3, r4)
        L29:
            return r1
        L2a:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "onCreateActionMode requires a non-null mode"
            r3.<init>(r4)
            throw r3
        L32:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "onCreateActionMode requires a non-null menu"
            r3.<init>(r4)
            throw r3
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(android.view.ActionMode r1) {
            r0 = this;
            t0.b r1 = r0.f7290a
            kotlin.jvm.functions.Function0 r1 = r1.f7291a
            if (r1 == 0) goto L9
            r1.invoke()
        L9:
            return
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(android.view.ActionMode r3, android.view.View r4, android.graphics.Rect r5) {
            r2 = this;
            t0.b r3 = r2.f7290a
            Y.e r3 = r3.f7292b
            if (r5 == 0) goto L15
            float r4 = r3.f3097a
            int r4 = (int) r4
            float r0 = r3.f3098b
            int r0 = (int) r0
            float r1 = r3.f3099c
            int r1 = (int) r1
            float r3 = r3.f3100d
            int r3 = (int) r3
            r5.set(r4, r0, r1, r3)
        L15:
            return
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(android.view.ActionMode r4, android.view.Menu r5) {
            r3 = this;
            t0.b r0 = r3.f7290a
            r0.getClass()
            if (r4 == 0) goto L23
            if (r5 != 0) goto La
            goto L23
        La:
            kotlin.jvm.functions.Function0 r4 = r0.f7293c
            r1 = 1
            t0.C0914b.b(r5, r1, r4)
            r4 = 2
            kotlin.jvm.functions.Function0 r2 = r0.f7294d
            t0.C0914b.b(r5, r4, r2)
            r4 = 3
            kotlin.jvm.functions.Function0 r2 = r0.f7295e
            t0.C0914b.b(r5, r4, r2)
            r4 = 4
            kotlin.jvm.functions.Function0 r0 = r0.f7296f
            t0.C0914b.b(r5, r4, r0)
            goto L24
        L23:
            r1 = 0
        L24:
            return r1
    }
}
