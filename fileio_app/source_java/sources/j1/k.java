package j1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class k {

    /* renamed from: a  reason: collision with root package name */
    public static final P0.h f4394a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final java.lang.Object f4395b = null;

    /* renamed from: c  reason: collision with root package name */
    public static E0.a f4396c;

    static {
            P0.h r0 = new P0.h
            r0.<init>()
            j1.k.f4394a = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            j1.k.f4395b = r0
            r0 = 0
            j1.k.f4396c = r0
            return
    }

    public static long a(android.content.Context r3) {
            android.content.Context r0 = r3.getApplicationContext()
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r1 < r2) goto L15
            android.content.pm.PackageInfo r3 = j1.i.a(r0, r3)
            long r0 = r3.lastUpdateTime
            return r0
        L15:
            java.lang.String r3 = r3.getPackageName()
            r1 = 0
            android.content.pm.PackageInfo r3 = r0.getPackageInfo(r3, r1)
            long r0 = r3.lastUpdateTime
            return r0
    }

    public static E0.a b() {
            E0.a r0 = new E0.a
            r1 = 23
            r0.<init>(r1)
            j1.k.f4396c = r0
            P0.h r1 = j1.k.f4394a
            r1.getClass()
            F1.a r2 = P0.g.f2481f
            r3 = 0
            boolean r0 = r2.q(r1, r3, r0)
            if (r0 == 0) goto L1a
            P0.g.b(r1)
        L1a:
            E0.a r0 = j1.k.f4396c
            return r0
    }

    public static void c(android.content.Context r18, boolean r19) {
            if (r19 != 0) goto L7
            E0.a r0 = j1.k.f4396c
            if (r0 == 0) goto L7
            return
        L7:
            java.lang.Object r1 = j1.k.f4395b
            monitor-enter(r1)
            if (r19 != 0) goto L15
            E0.a r0 = j1.k.f4396c     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L15
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            return
        L12:
            r0 = move-exception
            goto Ldc
        L15:
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L12
            r2 = 28
            if (r0 < r2) goto Ld7
            r2 = 30
            if (r0 != r2) goto L21
            goto Ld7
        L21:
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L12
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L12
            java.lang.String r3 = "/data/misc/profiles/ref/"
            java.lang.String r4 = r18.getPackageName()     // Catch: java.lang.Throwable -> L12
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L12
            java.lang.String r3 = "primary.prof"
            r0.<init>(r2, r3)     // Catch: java.lang.Throwable -> L12
            long r2 = r0.length()     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L12
            r4 = 0
            r5 = 0
            r7 = 1
            if (r0 == 0) goto L47
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 <= 0) goto L47
            r0 = r7
            goto L48
        L47:
            r0 = r4
        L48:
            java.io.File r8 = new java.io.File     // Catch: java.lang.Throwable -> L12
            java.io.File r9 = new java.io.File     // Catch: java.lang.Throwable -> L12
            java.lang.String r10 = "/data/misc/profiles/cur/0/"
            java.lang.String r11 = r18.getPackageName()     // Catch: java.lang.Throwable -> L12
            r9.<init>(r10, r11)     // Catch: java.lang.Throwable -> L12
            java.lang.String r10 = "primary.prof"
            r8.<init>(r9, r10)     // Catch: java.lang.Throwable -> L12
            long r16 = r8.length()     // Catch: java.lang.Throwable -> L12
            boolean r8 = r8.exists()     // Catch: java.lang.Throwable -> L12
            if (r8 == 0) goto L6a
            int r5 = (r16 > r5 ? 1 : (r16 == r5 ? 0 : -1))
            if (r5 <= 0) goto L6a
            r5 = r7
            goto L6b
        L6a:
            r5 = r4
        L6b:
            long r14 = a(r18)     // Catch: java.lang.Throwable -> L12 android.content.pm.PackageManager.NameNotFoundException -> Ld2
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> L12
            java.io.File r8 = r18.getFilesDir()     // Catch: java.lang.Throwable -> L12
            java.lang.String r9 = "profileInstalled"
            r6.<init>(r8, r9)     // Catch: java.lang.Throwable -> L12
            boolean r8 = r6.exists()     // Catch: java.lang.Throwable -> L12
            if (r8 == 0) goto L8a
            j1.j r8 = j1.j.a(r6)     // Catch: java.lang.Throwable -> L12 java.io.IOException -> L85
            goto L8b
        L85:
            b()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            return
        L8a:
            r8 = 0
        L8b:
            r9 = 2
            if (r8 == 0) goto L9b
            long r10 = r8.f4392c     // Catch: java.lang.Throwable -> L12
            int r10 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r10 != 0) goto L9b
            int r10 = r8.f4391b     // Catch: java.lang.Throwable -> L12
            if (r10 != r9) goto L99
            goto L9b
        L99:
            r4 = r10
            goto La2
        L9b:
            if (r0 == 0) goto L9f
            r4 = r7
            goto La2
        L9f:
            if (r5 == 0) goto La2
            r4 = r9
        La2:
            if (r19 == 0) goto La9
            if (r5 == 0) goto La9
            if (r4 == r7) goto La9
            r4 = r9
        La9:
            if (r8 == 0) goto Lba
            int r0 = r8.f4391b     // Catch: java.lang.Throwable -> L12
            if (r0 != r9) goto Lba
            if (r4 != r7) goto Lba
            long r9 = r8.f4393d     // Catch: java.lang.Throwable -> L12
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 >= 0) goto Lba
            r0 = 3
            r13 = r0
            goto Lbb
        Lba:
            r13 = r4
        Lbb:
            j1.j r0 = new j1.j     // Catch: java.lang.Throwable -> L12
            r12 = 1
            r11 = r0
            r11.<init>(r12, r13, r14, r16)     // Catch: java.lang.Throwable -> L12
            if (r8 == 0) goto Lca
            boolean r2 = r8.equals(r0)     // Catch: java.lang.Throwable -> L12
            if (r2 != 0) goto Lcd
        Lca:
            r0.b(r6)     // Catch: java.lang.Throwable -> L12 java.io.IOException -> Lcd
        Lcd:
            b()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            return
        Ld2:
            b()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            return
        Ld7:
            b()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            return
        Ldc:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r0
    }
}
