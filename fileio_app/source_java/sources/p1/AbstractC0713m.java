package p1;
/* renamed from: p1.m  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0713m {

    /* renamed from: a  reason: collision with root package name */
    public static final java.util.concurrent.ExecutorService f6003a = null;

    static {
            p1.l r0 = new p1.l
            r0.<init>()
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor(r0)
            p1.AbstractC0713m.f6003a = r0
            return
    }

    public static void a(java.lang.String r3, java.lang.String r4) {
            java.lang.String r0 = "presence returned HTTP "
            java.net.URL r1 = new java.net.URL
            r1.<init>(r3)
            java.net.URLConnection r3 = r1.openConnection()
            java.lang.String r1 = "null cannot be cast to non-null type java.net.HttpURLConnection"
            D1.i.c(r3, r1)
            java.net.HttpURLConnection r3 = (java.net.HttpURLConnection) r3
            java.lang.String r1 = "PUT"
            r3.setRequestMethod(r1)
            r1 = 8000(0x1f40, float:1.121E-41)
            r3.setConnectTimeout(r1)
            r3.setReadTimeout(r1)
            r1 = 1
            r3.setDoOutput(r1)
            r1 = 0
            r3.setUseCaches(r1)
            java.lang.String r1 = "Content-Type"
            java.lang.String r2 = "application/json"
            r3.setRequestProperty(r1, r2)
            java.lang.String r1 = "Accept"
            r3.setRequestProperty(r1, r2)
            java.io.OutputStream r1 = r3.getOutputStream()     // Catch: java.lang.Throwable -> L6b
            java.nio.charset.Charset r2 = L1.a.f1926a     // Catch: java.lang.Throwable -> L6d
            byte[] r4 = r4.getBytes(r2)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r2 = "getBytes(...)"
            D1.i.d(r4, r2)     // Catch: java.lang.Throwable -> L6d
            r1.write(r4)     // Catch: java.lang.Throwable -> L6d
            r4 = 0
            F1.a.t(r1, r4)     // Catch: java.lang.Throwable -> L6b
            int r4 = r3.getResponseCode()     // Catch: java.lang.Throwable -> L6b
            r1 = 200(0xc8, float:2.8E-43)
            if (r1 > r4) goto L56
            r1 = 300(0x12c, float:4.2E-43)
            if (r4 >= r1) goto L56
            goto L67
        L56:
            java.lang.String r1 = "InstallPing"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6b
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L6b
            r2.append(r4)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r4 = r2.toString()     // Catch: java.lang.Throwable -> L6b
            android.util.Log.w(r1, r4)     // Catch: java.lang.Throwable -> L6b
        L67:
            r3.disconnect()
            return
        L6b:
            r4 = move-exception
            goto L74
        L6d:
            r4 = move-exception
            throw r4     // Catch: java.lang.Throwable -> L6f
        L6f:
            r0 = move-exception
            F1.a.t(r1, r4)     // Catch: java.lang.Throwable -> L6b
            throw r0     // Catch: java.lang.Throwable -> L6b
        L74:
            r3.disconnect()
            throw r4
    }
}
