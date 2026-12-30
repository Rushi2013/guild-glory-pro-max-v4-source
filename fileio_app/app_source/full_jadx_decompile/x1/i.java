package x1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class i extends x1.c implements kotlin.jvm.internal.FunctionBase {

    /* renamed from: g  reason: collision with root package name */
    public final int f7897g;

    public i(int r1, v1.d r2) {
            r0 = this;
            r0.<init>(r2)
            r0.f7897g = r1
            return
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public final int getArity() {
            r1 = this;
            int r0 = r1.f7897g
            return r0
    }

    @Override // x1.a
    public final java.lang.String toString() {
            r2 = this;
            v1.d r0 = r2.f7890d
            if (r0 != 0) goto L13
            D1.v r0 = D1.u.f944a
            r0.getClass()
            java.lang.String r0 = D1.v.a(r2)
            java.lang.String r1 = "renderLambdaToString(...)"
            D1.i.d(r0, r1)
            goto L17
        L13:
            java.lang.String r0 = super.toString()
        L17:
            return r0
    }
}
