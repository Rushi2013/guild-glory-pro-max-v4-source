package c;
/* renamed from: c.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0287i extends e.AbstractC0309d {

    /* renamed from: a  reason: collision with root package name */
    public final c.C0279a f3780a;

    public C0287i(c.C0279a r1) {
            r0 = this;
            r0.<init>()
            r0.f3780a = r1
            return
    }

    public final void a(java.lang.Object r6) {
            r5 = this;
            c.a r0 = r5.f3780a
            e.j r0 = r0.f3764a
            if (r0 == 0) goto L4f
            e.k r1 = r0.f3987a
            java.util.LinkedHashMap r2 = r1.f3991b
            java.lang.String r3 = r0.f3988b
            java.lang.Object r2 = r2.get(r3)
            f.a r0 = r0.f3989c
            if (r2 == 0) goto L2a
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.util.ArrayList r4 = r1.f3993d
            r4.add(r3)
            r1.b(r2, r0, r6)     // Catch: java.lang.Exception -> L25
            r1.m r6 = r1.C0871m.f7018a
            goto L50
        L25:
            r6 = move-exception
            r4.remove(r3)
            throw r6
        L2a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Attempting to launch an unregistered ActivityResultLauncher with contract "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = " and input "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r6 = ". You must ensure the ActivityResultLauncher is registered before calling launch()."
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r6 = r6.toString()
            r0.<init>(r6)
            throw r0
        L4f:
            r6 = 0
        L50:
            if (r6 == 0) goto L53
            return
        L53:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Launcher has not been initialized"
            r6.<init>(r0)
            throw r6
    }
}
