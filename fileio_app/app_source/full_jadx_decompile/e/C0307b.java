package e;
/* renamed from: e.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0307b implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<e.C0307b> CREATOR = null;

    /* renamed from: d  reason: collision with root package name */
    public final int f3976d;

    /* renamed from: e  reason: collision with root package name */
    public final android.content.Intent f3977e;

    static {
            e.a r0 = new e.a
            r1 = 0
            r0.<init>(r1)
            e.C0307b.CREATOR = r0
            return
    }

    public C0307b(android.content.Intent r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f3976d = r2
            r0.f3977e = r1
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ActivityResult{resultCode="
            r0.<init>(r1)
            r1 = -1
            int r2 = r3.f3976d
            if (r2 == r1) goto L16
            if (r2 == 0) goto L13
            java.lang.String r1 = java.lang.String.valueOf(r2)
            goto L18
        L13:
            java.lang.String r1 = "RESULT_CANCELED"
            goto L18
        L16:
            java.lang.String r1 = "RESULT_OK"
        L18:
            r0.append(r1)
            java.lang.String r1 = ", data="
            r0.append(r1)
            android.content.Intent r1 = r3.f3977e
            r0.append(r1)
            r1 = 125(0x7d, float:1.75E-43)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            java.lang.String r0 = "dest"
            D1.i.e(r3, r0)
            int r0 = r2.f3976d
            r3.writeInt(r0)
            android.content.Intent r0 = r2.f3977e
            if (r0 != 0) goto L10
            r1 = 0
            goto L11
        L10:
            r1 = 1
        L11:
            r3.writeInt(r1)
            if (r0 == 0) goto L19
            r0.writeToParcel(r3, r4)
        L19:
            return
    }
}
