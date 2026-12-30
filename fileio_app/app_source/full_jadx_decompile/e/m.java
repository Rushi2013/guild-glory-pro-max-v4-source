package e;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<e.m> CREATOR = null;

    /* renamed from: d  reason: collision with root package name */
    public final android.content.IntentSender f3997d;

    /* renamed from: e  reason: collision with root package name */
    public final android.content.Intent f3998e;

    /* renamed from: f  reason: collision with root package name */
    public final int f3999f;

    /* renamed from: g  reason: collision with root package name */
    public final int f4000g;

    static {
            e.a r0 = new e.a
            r1 = 1
            r0.<init>(r1)
            e.m.CREATOR = r0
            return
    }

    public m(android.os.Parcel r4) {
            r3 = this;
            java.lang.String r0 = "parcel"
            D1.i.e(r4, r0)
            java.lang.Class<android.content.IntentSender> r0 = android.content.IntentSender.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Parcelable r0 = r4.readParcelable(r0)
            D1.i.b(r0)
            android.content.IntentSender r0 = (android.content.IntentSender) r0
            java.lang.Class<android.content.Intent> r1 = android.content.Intent.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            android.os.Parcelable r1 = r4.readParcelable(r1)
            android.content.Intent r1 = (android.content.Intent) r1
            int r2 = r4.readInt()
            int r4 = r4.readInt()
            r3.<init>()
            r3.f3997d = r0
            r3.f3998e = r1
            r3.f3999f = r2
            r3.f4000g = r4
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            java.lang.String r0 = "dest"
            D1.i.e(r2, r0)
            android.content.IntentSender r0 = r1.f3997d
            r2.writeParcelable(r0, r3)
            android.content.Intent r0 = r1.f3998e
            r2.writeParcelable(r0, r3)
            int r3 = r1.f3999f
            r2.writeInt(r3)
            int r3 = r1.f4000g
            r2.writeInt(r3)
            return
    }
}
