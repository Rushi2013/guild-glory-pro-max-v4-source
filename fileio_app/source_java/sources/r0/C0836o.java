package r0;
/* renamed from: r0.o  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0836o extends D1.g implements kotlin.jvm.functions.Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
            r4 = this;
            if (r5 != 0) goto L36
            Y.i r6 = (Y.i) r6
            long r5 = r6.f3111a
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r0 = r4.f924e
            r0.w r0 = (r0.C0851w) r0
            android.content.Context r1 = r0.getContext()
            android.content.res.Resources r1 = r1.getResources()
            android.util.DisplayMetrics r2 = r1.getDisplayMetrics()
            float r2 = r2.density
            android.content.res.Configuration r1 = r1.getConfiguration()
            float r1 = r1.fontScale
            L0.c r3 = new L0.c
            r3.<init>(r2, r1)
            V.a r1 = new V.a
            r1.<init>(r3, r5, r7)
            r0.L r5 = r0.L.f6648a
            r6 = 0
            boolean r5 = r5.a(r0, r6, r1)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        L36:
            java.lang.ClassCastException r5 = new java.lang.ClassCastException
            r5.<init>()
            throw r5
    }
}
