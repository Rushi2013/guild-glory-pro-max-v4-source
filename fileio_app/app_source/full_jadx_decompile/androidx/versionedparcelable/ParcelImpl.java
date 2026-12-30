package androidx.versionedparcelable;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class ParcelImpl implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<androidx.versionedparcelable.ParcelImpl> CREATOR = null;

    /* renamed from: d  reason: collision with root package name */
    public final n1.InterfaceC0508c f3687d;

    static {
            e.a r0 = new e.a
            r1 = 2
            r0.<init>(r1)
            androidx.versionedparcelable.ParcelImpl.CREATOR = r0
            return
    }

    public ParcelImpl(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            n1.b r0 = new n1.b
            r0.<init>(r2)
            n1.c r2 = r0.g()
            r1.f3687d = r2
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            n1.b r2 = new n1.b
            r2.<init>(r1)
            n1.c r1 = r0.f3687d
            r2.i(r1)
            return
    }
}
