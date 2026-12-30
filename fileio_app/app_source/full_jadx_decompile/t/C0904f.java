package t;
/* renamed from: t.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0904f implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<t.C0904f> CREATOR = null;

    /* renamed from: d  reason: collision with root package name */
    public final int f7239d;

    static {
            t.e r0 = new t.e
            r0.<init>()
            t.C0904f.CREATOR = r0
            return
    }

    public C0904f(int r1) {
            r0 = this;
            r0.<init>()
            r0.f7239d = r1
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof t.C0904f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            t.f r4 = (t.C0904f) r4
            int r1 = r3.f7239d
            int r4 = r4.f7239d
            if (r1 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f7239d
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DefaultLazyKey(index="
            r0.<init>(r1)
            int r1 = r3.f7239d
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            int r2 = r0.f7239d
            r1.writeInt(r2)
            return
    }
}
