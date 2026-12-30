package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class O {

    /* renamed from: g  reason: collision with root package name */
    public static final w.O f7391g = null;

    /* renamed from: a  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f7392a;

    /* renamed from: b  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f7393b;

    /* renamed from: c  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f7394c;

    /* renamed from: d  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f7395d;

    /* renamed from: e  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f7396e;

    /* renamed from: f  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f7397f;

    static {
            w.O r0 = new w.O
            r0.<init>()
            w.O.f7391g = r0
            return
    }

    public O() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f7392a = r0
            r1.f7393b = r0
            r1.f7394c = r0
            r1.f7395d = r0
            r1.f7396e = r0
            r1.f7397f = r0
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof w.O
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            w.O r5 = (w.O) r5
            kotlin.jvm.functions.Function1 r1 = r5.f7392a
            kotlin.jvm.functions.Function1 r3 = r4.f7392a
            if (r3 != r1) goto L31
            kotlin.jvm.functions.Function1 r1 = r4.f7393b
            kotlin.jvm.functions.Function1 r3 = r5.f7393b
            if (r1 != r3) goto L31
            kotlin.jvm.functions.Function1 r1 = r4.f7394c
            kotlin.jvm.functions.Function1 r3 = r5.f7394c
            if (r1 != r3) goto L31
            kotlin.jvm.functions.Function1 r1 = r4.f7395d
            kotlin.jvm.functions.Function1 r3 = r5.f7395d
            if (r1 != r3) goto L31
            kotlin.jvm.functions.Function1 r1 = r4.f7396e
            kotlin.jvm.functions.Function1 r3 = r5.f7396e
            if (r1 != r3) goto L31
            kotlin.jvm.functions.Function1 r1 = r4.f7397f
            kotlin.jvm.functions.Function1 r5 = r5.f7397f
            if (r1 != r5) goto L31
            goto L32
        L31:
            r0 = r2
        L32:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            kotlin.jvm.functions.Function1 r1 = r3.f7392a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            kotlin.jvm.functions.Function1 r2 = r3.f7393b
            if (r2 == 0) goto L16
            int r2 = r2.hashCode()
            goto L17
        L16:
            r2 = r0
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            kotlin.jvm.functions.Function1 r2 = r3.f7394c
            if (r2 == 0) goto L23
            int r2 = r2.hashCode()
            goto L24
        L23:
            r2 = r0
        L24:
            int r1 = r1 + r2
            int r1 = r1 * 31
            kotlin.jvm.functions.Function1 r2 = r3.f7395d
            if (r2 == 0) goto L30
            int r2 = r2.hashCode()
            goto L31
        L30:
            r2 = r0
        L31:
            int r1 = r1 + r2
            int r1 = r1 * 31
            kotlin.jvm.functions.Function1 r2 = r3.f7396e
            if (r2 == 0) goto L3d
            int r2 = r2.hashCode()
            goto L3e
        L3d:
            r2 = r0
        L3e:
            int r1 = r1 + r2
            int r1 = r1 * 31
            kotlin.jvm.functions.Function1 r2 = r3.f7397f
            if (r2 == 0) goto L49
            int r0 = r2.hashCode()
        L49:
            int r1 = r1 + r0
            return r1
    }
}
