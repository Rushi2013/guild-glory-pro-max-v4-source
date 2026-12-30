package T0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class d extends i0.c {
    @Override // i0.c
    public android.graphics.Typeface m(android.content.Context r4, W0.d[] r5) {
            r3 = this;
            int r0 = r5.length
            r1 = 1
            r2 = 0
            if (r0 >= r1) goto L6
            return r2
        L6:
            W0.d r5 = r3.r(r5)
            android.content.ContentResolver r0 = r4.getContentResolver()
            android.net.Uri r5 = r5.f3034a     // Catch: java.io.IOException -> L81
            java.lang.String r1 = "r"
            android.os.ParcelFileDescriptor r5 = r0.openFileDescriptor(r5, r1, r2)     // Catch: java.io.IOException -> L81
            if (r5 != 0) goto L1e
            if (r5 == 0) goto L1d
            r5.close()     // Catch: java.io.IOException -> L81
        L1d:
            return r2
        L1e:
            java.lang.String r0 = "/proc/self/fd/"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: android.system.ErrnoException -> L46 java.lang.Throwable -> L58
            r1.<init>(r0)     // Catch: android.system.ErrnoException -> L46 java.lang.Throwable -> L58
            int r0 = r5.getFd()     // Catch: android.system.ErrnoException -> L46 java.lang.Throwable -> L58
            r1.append(r0)     // Catch: android.system.ErrnoException -> L46 java.lang.Throwable -> L58
            java.lang.String r0 = r1.toString()     // Catch: android.system.ErrnoException -> L46 java.lang.Throwable -> L58
            java.lang.String r0 = android.system.Os.readlink(r0)     // Catch: android.system.ErrnoException -> L46 java.lang.Throwable -> L58
            android.system.StructStat r1 = android.system.Os.stat(r0)     // Catch: android.system.ErrnoException -> L46 java.lang.Throwable -> L58
            int r1 = r1.st_mode     // Catch: android.system.ErrnoException -> L46 java.lang.Throwable -> L58
            boolean r1 = android.system.OsConstants.S_ISREG(r1)     // Catch: android.system.ErrnoException -> L46 java.lang.Throwable -> L58
            if (r1 == 0) goto L46
            java.io.File r1 = new java.io.File     // Catch: android.system.ErrnoException -> L46 java.lang.Throwable -> L58
            r1.<init>(r0)     // Catch: android.system.ErrnoException -> L46 java.lang.Throwable -> L58
            goto L47
        L46:
            r1 = r2
        L47:
            if (r1 == 0) goto L5a
            boolean r0 = r1.canRead()     // Catch: java.lang.Throwable -> L58
            if (r0 != 0) goto L50
            goto L5a
        L50:
            android.graphics.Typeface r4 = android.graphics.Typeface.createFromFile(r1)     // Catch: java.lang.Throwable -> L58
            r5.close()     // Catch: java.io.IOException -> L81
            return r4
        L58:
            r4 = move-exception
            goto L78
        L5a:
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L58
            java.io.FileDescriptor r1 = r5.getFileDescriptor()     // Catch: java.lang.Throwable -> L58
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L58
            android.graphics.Typeface r4 = r3.n(r4, r0)     // Catch: java.lang.Throwable -> L6e
            r0.close()     // Catch: java.lang.Throwable -> L58
            r5.close()     // Catch: java.io.IOException -> L81
            return r4
        L6e:
            r4 = move-exception
            r0.close()     // Catch: java.lang.Throwable -> L73
            goto L77
        L73:
            r0 = move-exception
            r4.addSuppressed(r0)     // Catch: java.lang.Throwable -> L58
        L77:
            throw r4     // Catch: java.lang.Throwable -> L58
        L78:
            r5.close()     // Catch: java.lang.Throwable -> L7c
            goto L80
        L7c:
            r5 = move-exception
            r4.addSuppressed(r5)     // Catch: java.io.IOException -> L81
        L80:
            throw r4     // Catch: java.io.IOException -> L81
        L81:
            return r2
    }
}
