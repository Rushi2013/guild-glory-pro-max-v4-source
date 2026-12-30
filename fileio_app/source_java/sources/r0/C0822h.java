package r0;
/* renamed from: r0.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0822h implements r0.InterfaceC0827j0 {

    /* renamed from: a  reason: collision with root package name */
    public final android.content.ClipboardManager f6795a;

    public C0822h(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "clipboard"
            java.lang.Object r2 = r2.getSystemService(r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.content.ClipboardManager"
            D1.i.c(r2, r0)
            android.content.ClipboardManager r2 = (android.content.ClipboardManager) r2
            r1.<init>()
            r1.f6795a = r2
            return
    }

    public final void a(z0.C1011f r18) {
            r17 = this;
            java.util.List r0 = r18.a()
            boolean r0 = r0.isEmpty()
            r1 = r18
            java.lang.String r2 = r1.f8132a
            if (r0 == 0) goto L10
            goto L17d
        L10:
            android.text.SpannableString r0 = new android.text.SpannableString
            r0.<init>(r2)
            A.Z r2 = new A.Z
            r3 = 29
            r4 = 0
            r2.<init>(r3, r4)
            android.os.Parcel r3 = android.os.Parcel.obtain()
            r2.f81e = r3
            java.util.List r1 = r18.a()
            int r3 = r1.size()
            r4 = 0
            r5 = r4
        L2d:
            if (r5 >= r3) goto L17c
            java.lang.Object r6 = r1.get(r5)
            z0.d r6 = (z0.C1009d) r6
            java.lang.Object r7 = r6.f8128a
            z0.z r7 = (z0.z) r7
            java.lang.Object r8 = r2.f81e
            android.os.Parcel r8 = (android.os.Parcel) r8
            r8.recycle()
            android.os.Parcel r8 = android.os.Parcel.obtain()
            r2.f81e = r8
            K0.k r8 = r7.f8253a
            long r8 = r8.b()
            long r10 = Z.C0218t.f3288g
            boolean r8 = Z.C0218t.c(r8, r10)
            r9 = 1
            if (r8 != 0) goto L65
            r2.o(r9)
            K0.k r8 = r7.f8253a
            long r12 = r8.b()
            java.lang.Object r8 = r2.f81e
            android.os.Parcel r8 = (android.os.Parcel) r8
            r8.writeLong(r12)
        L65:
            long r12 = L0.m.f1922c
            long r14 = r7.f8254b
            boolean r8 = L0.m.a(r14, r12)
            r9 = 2
            if (r8 != 0) goto L76
            r2.o(r9)
            r2.q(r14)
        L76:
            r8 = 3
            E0.l r14 = r7.f8255c
            if (r14 == 0) goto L87
            r2.o(r8)
            java.lang.Object r15 = r2.f81e
            android.os.Parcel r15 = (android.os.Parcel) r15
            int r14 = r14.f996d
            r15.writeInt(r14)
        L87:
            E0.j r14 = r7.f8256d
            if (r14 == 0) goto La4
            r15 = 4
            r2.o(r15)
            int r14 = r14.f987a
            boolean r15 = E0.j.a(r14, r4)
            if (r15 == 0) goto L99
        L97:
            r15 = r4
            goto La1
        L99:
            r15 = 1
            boolean r14 = E0.j.a(r14, r15)
            if (r14 == 0) goto L97
            r15 = 1
        La1:
            r2.o(r15)
        La4:
            E0.k r14 = r7.f8257e
            if (r14 == 0) goto Ld0
            r15 = 5
            r2.o(r15)
            int r14 = r14.f988a
            boolean r15 = E0.k.a(r14, r4)
            if (r15 == 0) goto Lb6
        Lb4:
            r9 = r4
            goto Lcd
        Lb6:
            r15 = 1
            boolean r16 = E0.k.a(r14, r15)
            if (r16 == 0) goto Lbf
            r9 = r15
            goto Lcd
        Lbf:
            boolean r15 = E0.k.a(r14, r9)
            if (r15 == 0) goto Lc6
            goto Lcd
        Lc6:
            boolean r9 = E0.k.a(r14, r8)
            if (r9 == 0) goto Lb4
            r9 = r8
        Lcd:
            r2.o(r9)
        Ld0:
            java.lang.String r8 = r7.f8259g
            if (r8 == 0) goto Ldf
            r9 = 6
            r2.o(r9)
            java.lang.Object r9 = r2.f81e
            android.os.Parcel r9 = (android.os.Parcel) r9
            r9.writeString(r8)
        Ldf:
            long r8 = r7.f8260h
            boolean r12 = L0.m.a(r8, r12)
            if (r12 != 0) goto Lee
            r12 = 7
            r2.o(r12)
            r2.q(r8)
        Lee:
            K0.a r8 = r7.f8261i
            if (r8 == 0) goto Lfc
            r9 = 8
            r2.o(r9)
            float r8 = r8.f1816a
            r2.p(r8)
        Lfc:
            K0.l r8 = r7.f8262j
            if (r8 == 0) goto L10f
            r9 = 9
            r2.o(r9)
            float r9 = r8.f1837a
            r2.p(r9)
            float r8 = r8.f1838b
            r2.p(r8)
        L10f:
            long r8 = r7.f8264l
            boolean r10 = Z.C0218t.c(r8, r10)
            if (r10 != 0) goto L123
            r10 = 10
            r2.o(r10)
            java.lang.Object r10 = r2.f81e
            android.os.Parcel r10 = (android.os.Parcel) r10
            r10.writeLong(r8)
        L123:
            K0.h r8 = r7.f8265m
            if (r8 == 0) goto L135
            r9 = 11
            r2.o(r9)
            java.lang.Object r9 = r2.f81e
            android.os.Parcel r9 = (android.os.Parcel) r9
            int r8 = r8.f1833a
            r9.writeInt(r8)
        L135:
            Z.N r7 = r7.f8266n
            if (r7 == 0) goto L15c
            r8 = 12
            r2.o(r8)
            java.lang.Object r8 = r2.f81e
            android.os.Parcel r8 = (android.os.Parcel) r8
            long r9 = r7.f3231a
            r8.writeLong(r9)
            long r8 = r7.f3232b
            float r10 = Y.c.d(r8)
            r2.p(r10)
            float r8 = Y.c.e(r8)
            r2.p(r8)
            float r7 = r7.f3233c
            r2.p(r7)
        L15c:
            android.text.Annotation r7 = new android.text.Annotation
            java.lang.Object r8 = r2.f81e
            android.os.Parcel r8 = (android.os.Parcel) r8
            byte[] r8 = r8.marshall()
            java.lang.String r8 = android.util.Base64.encodeToString(r8, r4)
            java.lang.String r9 = "androidx.compose.text.SpanStyle"
            r7.<init>(r9, r8)
            int r8 = r6.f8130c
            r9 = 33
            int r6 = r6.f8129b
            r0.setSpan(r7, r6, r8, r9)
            int r5 = r5 + 1
            goto L2d
        L17c:
            r2 = r0
        L17d:
            java.lang.String r0 = "plain text"
            android.content.ClipData r0 = android.content.ClipData.newPlainText(r0, r2)
            r1 = r17
            android.content.ClipboardManager r2 = r1.f6795a
            r2.setPrimaryClip(r0)
            return
    }
}
