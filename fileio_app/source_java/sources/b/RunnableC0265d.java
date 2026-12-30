package b;
/* renamed from: b.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class RunnableC0265d implements java.lang.Runnable {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f3716d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ com.guild.glory.updated.dbs3.MainActivity f3717e;

    public /* synthetic */ RunnableC0265d(com.guild.glory.updated.dbs3.MainActivity r1, int r2) {
            r0 = this;
            r0.f3716d = r2
            r0.f3717e = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            int r0 = r3.f3716d
            switch(r0) {
                case 0: goto L29;
                default: goto L5;
            }
        L5:
            com.guild.glory.updated.dbs3.MainActivity r0 = r3.f3717e
            b.p.access$onBackPressed$s1027565324(r0)     // Catch: java.lang.NullPointerException -> Lb java.lang.IllegalStateException -> L1a
            goto L27
        Lb:
            r0 = move-exception
            java.lang.String r1 = r0.getMessage()
            java.lang.String r2 = "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference"
            boolean r1 = D1.i.a(r1, r2)
            if (r1 == 0) goto L19
            goto L27
        L19:
            throw r0
        L1a:
            r0 = move-exception
            java.lang.String r1 = r0.getMessage()
            java.lang.String r2 = "Can not perform this action after onSaveInstanceState"
            boolean r1 = D1.i.a(r1, r2)
            if (r1 == 0) goto L28
        L27:
            return
        L28:
            throw r0
        L29:
            com.guild.glory.updated.dbs3.MainActivity r0 = r3.f3717e
            r0.invalidateMenu()
            return
    }
}
