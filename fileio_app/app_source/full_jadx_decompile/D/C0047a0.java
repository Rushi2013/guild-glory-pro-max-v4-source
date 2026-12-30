package D;
/* renamed from: D.a0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0047a0 extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f637e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f638f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f639g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f640h;

    public C0047a0(int r2, o0.AbstractC0537M r3, int r4) {
            r1 = this;
            r0 = 0
            r1.f637e = r0
            r1.f639g = r2
            r1.f638f = r3
            r1.f640h = r4
            r2 = 1
            r1.<init>(r2)
            return
    }

    public /* synthetic */ C0047a0(java.lang.Object r1, int r2, int r3, int r4) {
            r0 = this;
            r0.f637e = r4
            r0.f638f = r1
            r0.f639g = r2
            r0.f640h = r3
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            int r0 = r5.f637e
            switch(r0) {
                case 0: goto Lbe;
                case 1: goto Lae;
                case 2: goto L9c;
                default: goto L5;
            }
        L5:
            z0.o r6 = (z0.o) r6
            z0.a r0 = r6.f8163a
            int r1 = r5.f639g
            int r1 = r6.b(r1)
            int r2 = r5.f640h
            int r2 = r6.b(r2)
            java.lang.CharSequence r3 = r0.f8118e
            if (r1 < 0) goto L6b
            if (r1 > r2) goto L6b
            int r4 = r3.length()
            if (r2 > r4) goto L6b
            android.graphics.Path r3 = new android.graphics.Path
            r3.<init>()
            A0.H r0 = r0.f8117d
            android.text.Layout r4 = r0.f246f
            r4.getSelectionPath(r1, r2, r3)
            r1 = 0
            int r0 = r0.f248h
            if (r0 == 0) goto L3c
            boolean r2 = r3.isEmpty()
            if (r2 != 0) goto L3c
            float r0 = (float) r0
            r3.offset(r1, r0)
        L3c:
            float r6 = r6.f8168f
            long r0 = Y.d.z(r1, r6)
            android.graphics.Matrix r6 = new android.graphics.Matrix
            r6.<init>()
            float r2 = Y.c.d(r0)
            float r0 = Y.c.e(r0)
            r6.setTranslate(r2, r0)
            r3.transform(r6)
            java.lang.Object r6 = r5.f638f
            Z.i r6 = (Z.C0208i) r6
            r0 = 0
            float r2 = Y.c.d(r0)
            float r0 = Y.c.e(r0)
            android.graphics.Path r6 = r6.f3271a
            r6.addPath(r3, r2, r0)
            r1.m r6 = r1.C0871m.f7018a
            return r6
        L6b:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "start("
            r6.<init>(r0)
            r6.append(r1)
            java.lang.String r0 = ") or end("
            r6.append(r0)
            r6.append(r2)
            java.lang.String r0 = ") is out of range [0.."
            r6.append(r0)
            int r0 = r3.length()
            r6.append(r0)
            java.lang.String r0 = "], or start > end!"
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r0.<init>(r6)
            throw r0
        L9c:
            o0.L r6 = (o0.AbstractC0536L) r6
            int r0 = r5.f639g
            int r0 = -r0
            int r1 = r5.f640h
            int r1 = -r1
            java.lang.Object r2 = r5.f638f
            o0.M r2 = (o0.AbstractC0537M) r2
            o0.AbstractC0536L.d(r6, r2, r0, r1)
            r1.m r6 = r1.C0871m.f7018a
            return r6
        Lae:
            o0.L r6 = (o0.AbstractC0536L) r6
            java.lang.Object r0 = r5.f638f
            o0.M r0 = (o0.AbstractC0537M) r0
            int r1 = r5.f639g
            int r2 = r5.f640h
            o0.AbstractC0536L.d(r6, r0, r1, r2)
            r1.m r6 = r1.C0871m.f7018a
            return r6
        Lbe:
            o0.L r6 = (o0.AbstractC0536L) r6
            java.lang.Object r0 = r5.f638f
            o0.M r0 = (o0.AbstractC0537M) r0
            int r1 = r0.f5239d
            int r2 = r5.f639g
            int r2 = r2 - r1
            float r1 = (float) r2
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            int r1 = F1.a.a0(r1)
            int r3 = r0.f5240e
            int r4 = r5.f640h
            int r4 = r4 - r3
            float r3 = (float) r4
            float r3 = r3 / r2
            int r2 = F1.a.a0(r3)
            o0.AbstractC0536L.d(r6, r0, r1, r2)
            r1.m r6 = r1.C0871m.f7018a
            return r6
    }
}
