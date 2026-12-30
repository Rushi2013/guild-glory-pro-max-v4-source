package x0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final D1.j f7795a;

    /* renamed from: b  reason: collision with root package name */
    public final D1.j f7796b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f7797c;

    public g(kotlin.jvm.functions.Function0 r1, kotlin.jvm.functions.Function0 r2, boolean r3) {
            r0 = this;
            r0.<init>()
            D1.j r1 = (D1.j) r1
            r0.f7795a = r1
            D1.j r2 = (D1.j) r2
            r0.f7796b = r2
            r0.f7797c = r3
            return
    }

    public final kotlin.jvm.functions.Function0 a() {
            r1 = this;
            D1.j r0 = r1.f7796b
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ScrollAxisRange(value="
            r0.<init>(r1)
            D1.j r1 = r2.f7795a
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r0.append(r1)
            java.lang.String r1 = ", maxValue="
            r0.append(r1)
            D1.j r1 = r2.f7796b
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r0.append(r1)
            java.lang.String r1 = ", reverseScrolling="
            r0.append(r1)
            boolean r1 = r2.f7797c
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
