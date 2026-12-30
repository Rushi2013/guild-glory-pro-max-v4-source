package G;
/* renamed from: G.e0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0092e0 implements android.os.Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1449a;

    public /* synthetic */ C0092e0(int r1) {
            r0 = this;
            r0.f1449a = r1
            r0.<init>()
            return
    }

    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r4) {
            r3 = this;
            int r0 = r3.f1449a
            switch(r0) {
                case 0: goto L19;
                case 1: goto Lf;
                default: goto L5;
            }
        L5:
            G.h0 r0 = new G.h0
            long r1 = r4.readLong()
            r0.<init>(r1)
            return r0
        Lf:
            G.g0 r0 = new G.g0
            int r4 = r4.readInt()
            r0.<init>(r4)
            return r0
        L19:
            G.f0 r0 = new G.f0
            float r4 = r4.readFloat()
            r0.<init>(r4)
            return r0
    }

    @Override // android.os.Parcelable.Creator
    public final java.lang.Object[] newArray(int r2) {
            r1 = this;
            int r0 = r1.f1449a
            switch(r0) {
                case 0: goto Lb;
                case 1: goto L8;
                default: goto L5;
            }
        L5:
            G.h0[] r2 = new G.C0098h0[r2]
            return r2
        L8:
            G.g0[] r2 = new G.C0096g0[r2]
            return r2
        Lb:
            G.f0[] r2 = new G.C0094f0[r2]
            return r2
    }
}
