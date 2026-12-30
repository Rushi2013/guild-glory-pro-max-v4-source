package com.android.apksig.internal.asn1.ber;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public abstract class BerEncoding {
    public static final int ID_FLAG_CONSTRUCTED_ENCODING = 32;
    public static final int TAG_CLASS_APPLICATION = 1;
    public static final int TAG_CLASS_CONTEXT_SPECIFIC = 2;
    public static final int TAG_CLASS_PRIVATE = 3;
    public static final int TAG_CLASS_UNIVERSAL = 0;
    public static final int TAG_NUMBER_BIT_STRING = 3;
    public static final int TAG_NUMBER_BOOLEAN = 1;
    public static final int TAG_NUMBER_GENERALIZED_TIME = 24;
    public static final int TAG_NUMBER_INTEGER = 2;
    public static final int TAG_NUMBER_NULL = 5;
    public static final int TAG_NUMBER_OBJECT_IDENTIFIER = 6;
    public static final int TAG_NUMBER_OCTET_STRING = 4;
    public static final int TAG_NUMBER_SEQUENCE = 16;
    public static final int TAG_NUMBER_SET = 17;
    public static final int TAG_NUMBER_UTC_TIME = 23;

    /* renamed from: com.android.apksig.internal.asn1.ber.BerEncoding$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$android$apksig$internal$asn1$Asn1TagClass = null;
        static final /* synthetic */ int[] $SwitchMap$com$android$apksig$internal$asn1$Asn1Type = null;

        static {
                com.android.apksig.internal.asn1.Asn1TagClass[] r0 = com.android.apksig.internal.asn1.Asn1TagClass.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1TagClass = r0
                r0 = 1
                int[] r1 = com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1TagClass     // Catch: java.lang.NoSuchFieldError -> L15
                com.android.apksig.internal.asn1.Asn1TagClass r2 = com.android.apksig.internal.asn1.Asn1TagClass.APPLICATION     // Catch: java.lang.NoSuchFieldError -> L15
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L15
                r1[r2] = r0     // Catch: java.lang.NoSuchFieldError -> L15
                goto L16
            L15:
                r1 = move-exception
            L16:
                r1 = 2
                int[] r2 = com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1TagClass     // Catch: java.lang.NoSuchFieldError -> L22
                com.android.apksig.internal.asn1.Asn1TagClass r3 = com.android.apksig.internal.asn1.Asn1TagClass.CONTEXT_SPECIFIC     // Catch: java.lang.NoSuchFieldError -> L22
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L22
                goto L23
            L22:
                r2 = move-exception
            L23:
                r2 = 3
                int[] r3 = com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1TagClass     // Catch: java.lang.NoSuchFieldError -> L2f
                com.android.apksig.internal.asn1.Asn1TagClass r4 = com.android.apksig.internal.asn1.Asn1TagClass.PRIVATE     // Catch: java.lang.NoSuchFieldError -> L2f
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2f
                r3[r4] = r2     // Catch: java.lang.NoSuchFieldError -> L2f
                goto L30
            L2f:
                r3 = move-exception
            L30:
                r3 = 4
                int[] r4 = com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1TagClass     // Catch: java.lang.NoSuchFieldError -> L3c
                com.android.apksig.internal.asn1.Asn1TagClass r5 = com.android.apksig.internal.asn1.Asn1TagClass.UNIVERSAL     // Catch: java.lang.NoSuchFieldError -> L3c
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3c
                r4[r5] = r3     // Catch: java.lang.NoSuchFieldError -> L3c
                goto L3d
            L3c:
                r4 = move-exception
            L3d:
                com.android.apksig.internal.asn1.Asn1Type[] r4 = com.android.apksig.internal.asn1.Asn1Type.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type = r4
                int[] r4 = com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L51
                com.android.apksig.internal.asn1.Asn1Type r5 = com.android.apksig.internal.asn1.Asn1Type.INTEGER     // Catch: java.lang.NoSuchFieldError -> L51
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L51
                r4[r5] = r0     // Catch: java.lang.NoSuchFieldError -> L51
                goto L52
            L51:
                r0 = move-exception
            L52:
                int[] r0 = com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L5d
                com.android.apksig.internal.asn1.Asn1Type r4 = com.android.apksig.internal.asn1.Asn1Type.OBJECT_IDENTIFIER     // Catch: java.lang.NoSuchFieldError -> L5d
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5d
                r0[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L5d
                goto L5e
            L5d:
                r0 = move-exception
            L5e:
                int[] r0 = com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L69
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.OCTET_STRING     // Catch: java.lang.NoSuchFieldError -> L69
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L69
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L69
                goto L6a
            L69:
                r0 = move-exception
            L6a:
                int[] r0 = com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L75
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.BIT_STRING     // Catch: java.lang.NoSuchFieldError -> L75
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L75
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L75
                goto L76
            L75:
                r0 = move-exception
            L76:
                int[] r0 = com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L82
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.SET_OF     // Catch: java.lang.NoSuchFieldError -> L82
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L82
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L82
                goto L83
            L82:
                r0 = move-exception
            L83:
                int[] r0 = com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L8f
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE     // Catch: java.lang.NoSuchFieldError -> L8f
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8f
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L8f
                goto L90
            L8f:
                r0 = move-exception
            L90:
                int[] r0 = com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L9c
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE_OF     // Catch: java.lang.NoSuchFieldError -> L9c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L9c
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L9c
                goto L9d
            L9c:
                r0 = move-exception
            L9d:
                int[] r0 = com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> Laa
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.UTC_TIME     // Catch: java.lang.NoSuchFieldError -> Laa
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Laa
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Laa
                goto Lab
            Laa:
                r0 = move-exception
            Lab:
                int[] r0 = com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> Lb8
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.GENERALIZED_TIME     // Catch: java.lang.NoSuchFieldError -> Lb8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lb8
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lb8
                goto Lb9
            Lb8:
                r0 = move-exception
            Lb9:
                int[] r0 = com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> Lc6
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.BOOLEAN     // Catch: java.lang.NoSuchFieldError -> Lc6
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lc6
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lc6
                goto Lc7
            Lc6:
                r0 = move-exception
            Lc7:
                return
        }
    }

    private BerEncoding() {
            r0 = this;
            r0.<init>()
            return
    }

    public static int getTagClass(byte r1) {
            r0 = r1 & 255(0xff, float:3.57E-43)
            int r0 = r0 >> 6
            return r0
    }

    public static int getTagClass(com.android.apksig.internal.asn1.Asn1TagClass r3) {
            int[] r0 = com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1TagClass
            int r1 = r3.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L2a;
                case 2: goto L28;
                case 3: goto L26;
                case 4: goto L24;
                default: goto Lb;
            }
        Lb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unsupported tag class: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L24:
            r0 = 0
            return r0
        L26:
            r0 = 3
            return r0
        L28:
            r0 = 2
            return r0
        L2a:
            r0 = 1
            return r0
    }

    public static int getTagNumber(byte r1) {
            r0 = r1 & 31
            return r0
    }

    public static int getTagNumber(com.android.apksig.internal.asn1.Asn1Type r3) {
            int[] r0 = com.android.apksig.internal.asn1.ber.BerEncoding.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type
            int r1 = r3.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L38;
                case 2: goto L36;
                case 3: goto L34;
                case 4: goto L32;
                case 5: goto L2f;
                case 6: goto L2c;
                case 7: goto L2c;
                case 8: goto L29;
                case 9: goto L26;
                case 10: goto L24;
                default: goto Lb;
            }
        Lb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unsupported data type: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L24:
            r0 = 1
            return r0
        L26:
            r0 = 24
            return r0
        L29:
            r0 = 23
            return r0
        L2c:
            r0 = 16
            return r0
        L2f:
            r0 = 17
            return r0
        L32:
            r0 = 3
            return r0
        L34:
            r0 = 4
            return r0
        L36:
            r0 = 6
            return r0
        L38:
            r0 = 2
            return r0
    }

    public static boolean isConstructed(byte r1) {
            r0 = r1 & 32
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public static byte setTagClass(byte r2, int r3) {
            r0 = r2 & 63
            int r1 = r3 << 6
            r0 = r0 | r1
            byte r0 = (byte) r0
            return r0
    }

    public static byte setTagNumber(byte r1, int r2) {
            r0 = r1 & (-32)
            r0 = r0 | r2
            byte r0 = (byte) r0
            return r0
    }

    public static java.lang.String tagClassAndNumberToString(int r4, int r5) {
            java.lang.String r0 = tagClassToString(r4)
            java.lang.String r1 = tagNumberToString(r5)
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L10
            r2 = r1
            goto L27
        L10:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r3 = " "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r1)
            java.lang.String r2 = r2.toString()
        L27:
            return r2
    }

    public static java.lang.String tagClassToString(int r3) {
            switch(r3) {
                case 0: goto L25;
                case 1: goto L22;
                case 2: goto L1f;
                case 3: goto L1c;
                default: goto L3;
            }
        L3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unsupported type class: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L1c:
            java.lang.String r0 = "PRIVATE"
            return r0
        L1f:
            java.lang.String r0 = ""
            return r0
        L22:
            java.lang.String r0 = "APPLICATION"
            return r0
        L25:
            java.lang.String r0 = "UNIVERSAL"
            return r0
    }

    public static java.lang.String tagNumberToString(int r2) {
            switch(r2) {
                case 1: goto L36;
                case 2: goto L33;
                case 3: goto L30;
                case 4: goto L2d;
                case 5: goto L2a;
                case 6: goto L27;
                case 16: goto L24;
                case 17: goto L21;
                case 23: goto L1e;
                case 24: goto L1b;
                default: goto L3;
            }
        L3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "0x"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = java.lang.Integer.toHexString(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        L1b:
            java.lang.String r0 = "GENERALIZED TIME"
            return r0
        L1e:
            java.lang.String r0 = "UTC TIME"
            return r0
        L21:
            java.lang.String r0 = "SET"
            return r0
        L24:
            java.lang.String r0 = "SEQUENCE"
            return r0
        L27:
            java.lang.String r0 = "OBJECT IDENTIFIER"
            return r0
        L2a:
            java.lang.String r0 = "NULL"
            return r0
        L2d:
            java.lang.String r0 = "OCTET STRING"
            return r0
        L30:
            java.lang.String r0 = "BIT STRING"
            return r0
        L33:
            java.lang.String r0 = "INTEGER"
            return r0
        L36:
            java.lang.String r0 = "BOOLEAN"
            return r0
    }
}
