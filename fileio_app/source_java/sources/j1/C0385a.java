package j1;
/* renamed from: j1.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0385a {

    /* renamed from: a  reason: collision with root package name */
    public final java.util.concurrent.Executor f4361a;

    /* renamed from: b  reason: collision with root package name */
    public final j1.InterfaceC0388d f4362b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f4363c;

    /* renamed from: d  reason: collision with root package name */
    public final java.io.File f4364d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.String f4365e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4366f;

    /* renamed from: g  reason: collision with root package name */
    public j1.C0386b[] f4367g;

    /* renamed from: h  reason: collision with root package name */
    public byte[] f4368h;

    public C0385a(android.content.res.AssetManager r1, java.util.concurrent.Executor r2, j1.InterfaceC0388d r3, java.lang.String r4, java.io.File r5) {
            r0 = this;
            r0.<init>()
            r1 = 0
            r0.f4366f = r1
            r0.f4361a = r2
            r0.f4362b = r3
            r0.f4365e = r4
            r0.f4364d = r5
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 34
            r3 = 0
            if (r1 <= r2) goto L16
            goto L28
        L16:
            switch(r1) {
                case 24: goto L26;
                case 25: goto L26;
                case 26: goto L23;
                case 27: goto L20;
                case 28: goto L1d;
                case 29: goto L1d;
                case 30: goto L1d;
                case 31: goto L1a;
                case 32: goto L1a;
                case 33: goto L1a;
                case 34: goto L1a;
                default: goto L19;
            }
        L19:
            goto L28
        L1a:
            byte[] r3 = j1.e.f4381d
            goto L28
        L1d:
            byte[] r3 = j1.e.f4382e
            goto L28
        L20:
            byte[] r3 = j1.e.f4383f
            goto L28
        L23:
            byte[] r3 = j1.e.f4384g
            goto L28
        L26:
            byte[] r3 = j1.e.f4385h
        L28:
            r0.f4363c = r3
            return
    }

    public final java.io.FileInputStream a(android.content.res.AssetManager r1, java.lang.String r2) {
            r0 = this;
            android.content.res.AssetFileDescriptor r1 = r1.openFd(r2)     // Catch: java.io.FileNotFoundException -> L9
            java.io.FileInputStream r1 = r1.createInputStream()     // Catch: java.io.FileNotFoundException -> L9
            goto L1e
        L9:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            if (r1 == 0) goto L1d
            java.lang.String r2 = "compressed"
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L1d
            j1.d r1 = r0.f4362b
            r1.e()
        L1d:
            r1 = 0
        L1e:
            return r1
    }

    public final void b(int r3, java.io.Serializable r4) {
            r2 = this;
            b.m r0 = new b.m
            r1 = 1
            r0.<init>(r2, r3, r4, r1)
            java.util.concurrent.Executor r3 = r2.f4361a
            r3.execute(r0)
            return
    }
}
