package w1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c extends x1.c {

    /* renamed from: g  reason: collision with root package name */
    public int f7770g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function2 f7771h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ v1.d f7772i;

    public c(v1.d r1, v1.i r2, kotlin.jvm.functions.Function2 r3, v1.d r4) {
            r0 = this;
            r0.f7771h = r3
            r0.f7772i = r4
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f7770g
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L16
            if (r0 != r2) goto Le
            r3.f7770g = r1
            Y.d.o0(r4)
            goto L2b
        Le:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "This coroutine had already completed"
            r4.<init>(r0)
            throw r4
        L16:
            r3.f7770g = r2
            Y.d.o0(r4)
            kotlin.jvm.functions.Function2 r4 = r3.f7771h
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>"
            D1.i.c(r4, r0)
            D1.w.d(r1, r4)
            v1.d r0 = r3.f7772i
            java.lang.Object r4 = r4.invoke(r0, r3)
        L2b:
            return r4
    }
}
