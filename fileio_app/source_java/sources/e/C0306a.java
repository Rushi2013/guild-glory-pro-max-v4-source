package e;
/* renamed from: e.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0306a implements android.os.Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3975a;

    public /* synthetic */ C0306a(int r1) {
            r0 = this;
            r0.f3975a = r1
            r0.<init>()
            return
    }

    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r4) {
            r3 = this;
            int r0 = r3.f3975a
            switch(r0) {
                case 0: goto L16;
                case 1: goto Lb;
                default: goto L5;
            }
        L5:
            androidx.versionedparcelable.ParcelImpl r0 = new androidx.versionedparcelable.ParcelImpl
            r0.<init>(r4)
            return r0
        Lb:
            java.lang.String r0 = "inParcel"
            D1.i.e(r4, r0)
            e.m r0 = new e.m
            r0.<init>(r4)
            return r0
        L16:
            java.lang.String r0 = "parcel"
            D1.i.e(r4, r0)
            e.b r0 = new e.b
            int r1 = r4.readInt()
            int r2 = r4.readInt()
            if (r2 != 0) goto L29
            r4 = 0
            goto L31
        L29:
            android.os.Parcelable$Creator r2 = android.content.Intent.CREATOR
            java.lang.Object r4 = r2.createFromParcel(r4)
            android.content.Intent r4 = (android.content.Intent) r4
        L31:
            r0.<init>(r4, r1)
            return r0
    }

    @Override // android.os.Parcelable.Creator
    public final java.lang.Object[] newArray(int r2) {
            r1 = this;
            int r0 = r1.f3975a
            switch(r0) {
                case 0: goto Lb;
                case 1: goto L8;
                default: goto L5;
            }
        L5:
            androidx.versionedparcelable.ParcelImpl[] r2 = new androidx.versionedparcelable.ParcelImpl[r2]
            return r2
        L8:
            e.m[] r2 = new e.m[r2]
            return r2
        Lb:
            e.b[] r2 = new e.C0307b[r2]
            return r2
    }
}
