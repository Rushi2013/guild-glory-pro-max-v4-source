package i1;
/* renamed from: i1.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0370c {

    /* renamed from: a  reason: collision with root package name */
    public final i1.C0371d f4217a;

    /* renamed from: b  reason: collision with root package name */
    public final java.util.LinkedHashMap f4218b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.LinkedHashSet f4219c;

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f4220d;

    public C0370c() {
            r1 = this;
            r1.<init>()
            i1.d r0 = new i1.d
            r0.<init>()
            r1.f4217a = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f4218b = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.f4219c = r0
            return
    }

    public static void a(java.lang.AutoCloseable r1) {
            if (r1 == 0) goto Ld
            r1.close()     // Catch: java.lang.Exception -> L6
            goto Ld
        L6:
            r1 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r1)
            throw r0
        Ld:
            return
    }
}
