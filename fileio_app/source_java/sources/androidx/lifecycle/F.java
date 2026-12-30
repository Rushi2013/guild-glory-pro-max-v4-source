package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class F implements k1.InterfaceC0410d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3616a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3617b;

    public /* synthetic */ F(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f3616a = r1
            r0.f3617b = r2
            r0.<init>()
            return
    }

    @Override // k1.InterfaceC0410d
    public final android.os.Bundle a() {
            r5 = this;
            int r0 = r5.f3616a
            switch(r0) {
                case 0: goto L4f;
                case 1: goto L46;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f3617b
            P.l r0 = (P.l) r0
            java.util.Map r0 = r0.a()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L1c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L45
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            boolean r4 = r2 instanceof java.util.ArrayList
            if (r4 == 0) goto L3b
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            goto L41
        L3b:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r2)
            r2 = r4
        L41:
            r1.putParcelableArrayList(r3, r2)
            goto L1c
        L45:
            return r1
        L46:
            java.lang.Object r0 = r5.f3617b
            com.guild.glory.updated.dbs3.MainActivity r0 = (com.guild.glory.updated.dbs3.MainActivity) r0
            android.os.Bundle r0 = b.p.c(r0)
            return r0
        L4f:
            java.lang.Object r0 = r5.f3617b
            androidx.lifecycle.G r0 = (androidx.lifecycle.G) r0
            android.os.Bundle r0 = androidx.lifecycle.G.a(r0)
            return r0
    }
}
