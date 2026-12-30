package n1;
/* renamed from: n1.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0507b extends n1.AbstractC0506a {

    /* renamed from: d  reason: collision with root package name */
    public final android.util.SparseIntArray f5149d;

    /* renamed from: e  reason: collision with root package name */
    public final android.os.Parcel f5150e;

    /* renamed from: f  reason: collision with root package name */
    public final int f5151f;

    /* renamed from: g  reason: collision with root package name */
    public final int f5152g;

    /* renamed from: h  reason: collision with root package name */
    public final java.lang.String f5153h;

    /* renamed from: i  reason: collision with root package name */
    public int f5154i;

    /* renamed from: j  reason: collision with root package name */
    public int f5155j;

    /* renamed from: k  reason: collision with root package name */
    public int f5156k;

    public C0507b(android.os.Parcel r9) {
            r8 = this;
            int r2 = r9.dataPosition()
            int r3 = r9.dataSize()
            j.f r5 = new j.f
            r0 = 0
            r5.<init>(r0)
            j.f r6 = new j.f
            r6.<init>(r0)
            j.f r7 = new j.f
            r7.<init>(r0)
            java.lang.String r4 = ""
            r0 = r8
            r1 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public C0507b(android.os.Parcel r1, int r2, int r3, java.lang.String r4, j.C0379f r5, j.C0379f r6, j.C0379f r7) {
            r0 = this;
            r0.<init>(r5, r6, r7)
            android.util.SparseIntArray r5 = new android.util.SparseIntArray
            r5.<init>()
            r0.f5149d = r5
            r5 = -1
            r0.f5154i = r5
            r0.f5156k = r5
            r0.f5150e = r1
            r0.f5151f = r2
            r0.f5152g = r3
            r0.f5155j = r2
            r0.f5153h = r4
            return
    }

    @Override // n1.AbstractC0506a
    public final n1.C0507b a() {
            r9 = this;
            n1.b r8 = new n1.b
            android.os.Parcel r1 = r9.f5150e
            int r2 = r1.dataPosition()
            int r0 = r9.f5155j
            int r3 = r9.f5151f
            if (r0 != r3) goto L10
            int r0 = r9.f5152g
        L10:
            r3 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = r9.f5153h
            r0.append(r4)
            java.lang.String r4 = "  "
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            j.f r6 = r9.f5147b
            j.f r7 = r9.f5148c
            j.f r5 = r9.f5146a
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    @Override // n1.AbstractC0506a
    public final boolean e(int r5) {
            r4 = this;
        L0:
            int r0 = r4.f5155j
            int r1 = r4.f5152g
            r2 = 0
            r3 = 1
            if (r0 >= r1) goto L33
            int r0 = r4.f5156k
            if (r0 != r5) goto Ld
            return r3
        Ld:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = java.lang.String.valueOf(r5)
            int r0 = r0.compareTo(r1)
            if (r0 <= 0) goto L1c
            return r2
        L1c:
            int r0 = r4.f5155j
            android.os.Parcel r1 = r4.f5150e
            r1.setDataPosition(r0)
            int r0 = r1.readInt()
            int r1 = r1.readInt()
            r4.f5156k = r1
            int r1 = r4.f5155j
            int r1 = r1 + r0
            r4.f5155j = r1
            goto L0
        L33:
            int r0 = r4.f5156k
            if (r0 != r5) goto L38
            r2 = r3
        L38:
            return r2
    }

    @Override // n1.AbstractC0506a
    public final void h(int r6) {
            r5 = this;
            int r0 = r5.f5154i
            android.util.SparseIntArray r1 = r5.f5149d
            android.os.Parcel r2 = r5.f5150e
            if (r0 < 0) goto L1b
            int r0 = r1.get(r0)
            int r3 = r2.dataPosition()
            int r4 = r3 - r0
            r2.setDataPosition(r0)
            r2.writeInt(r4)
            r2.setDataPosition(r3)
        L1b:
            r5.f5154i = r6
            int r0 = r2.dataPosition()
            r1.put(r6, r0)
            r0 = 0
            r2.writeInt(r0)
            r2.writeInt(r6)
            return
    }
}
