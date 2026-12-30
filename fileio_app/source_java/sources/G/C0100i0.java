package G;
/* renamed from: G.i0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0100i0 implements android.os.Parcelable.ClassLoaderCreator {
    public static G.C0102j0 a(android.os.Parcel r2, java.lang.ClassLoader r3) {
            if (r3 != 0) goto L8
            java.lang.Class<G.i0> r3 = G.C0100i0.class
            java.lang.ClassLoader r3 = r3.getClassLoader()
        L8:
            java.lang.Object r3 = r2.readValue(r3)
            int r2 = r2.readInt()
            G.j0 r0 = new G.j0
            if (r2 == 0) goto L39
            r1 = 1
            if (r2 == r1) goto L36
            r1 = 2
            if (r2 != r1) goto L1d
            G.W r2 = G.W.f1427g
            goto L3b
        L1d:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported MutableState policy "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = " was restored"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r3.<init>(r2)
            throw r3
        L36:
            G.W r2 = G.W.f1429i
            goto L3b
        L39:
            G.W r2 = G.W.f1426f
        L3b:
            r0.<init>(r3, r2)
            return r0
    }

    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r2) {
            r1 = this;
            r0 = 0
            G.j0 r2 = a(r2, r0)
            return r2
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
            r0 = this;
            G.j0 r1 = a(r1, r2)
            return r1
    }

    @Override // android.os.Parcelable.Creator
    public final java.lang.Object[] newArray(int r1) {
            r0 = this;
            G.j0[] r1 = new G.C0102j0[r1]
            return r1
    }
}
