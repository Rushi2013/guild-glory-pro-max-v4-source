package androidx.compose.ui.autofill;
/* compiled from: ContentType.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0080\u0002¢\u0006\u0002\b\nR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Landroidx/compose/ui/autofill/ContentType;", "", "contentHint", "", "(Ljava/lang/String;)V", "contentHints", "", "(Ljava/util/Set;)V", "plus", "other", "plus$ui_release", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContentType {
    public static final int $stable = 0;
    private static final androidx.compose.ui.autofill.ContentType AddressAuxiliaryDetails = null;
    private static final androidx.compose.ui.autofill.ContentType AddressCountry = null;
    private static final androidx.compose.ui.autofill.ContentType AddressLocality = null;
    private static final androidx.compose.ui.autofill.ContentType AddressRegion = null;
    private static final androidx.compose.ui.autofill.ContentType AddressStreet = null;
    private static final androidx.compose.ui.autofill.ContentType BirthDateDay = null;
    private static final androidx.compose.ui.autofill.ContentType BirthDateFull = null;
    private static final androidx.compose.ui.autofill.ContentType BirthDateMonth = null;
    private static final androidx.compose.ui.autofill.ContentType BirthDateYear = null;
    public static final androidx.compose.ui.autofill.ContentType.Companion Companion = null;
    private static final androidx.compose.ui.autofill.ContentType CreditCardExpirationDate = null;
    private static final androidx.compose.ui.autofill.ContentType CreditCardExpirationDay = null;
    private static final androidx.compose.ui.autofill.ContentType CreditCardExpirationMonth = null;
    private static final androidx.compose.ui.autofill.ContentType CreditCardExpirationYear = null;
    private static final androidx.compose.ui.autofill.ContentType CreditCardNumber = null;
    private static final androidx.compose.ui.autofill.ContentType CreditCardSecurityCode = null;
    private static final androidx.compose.ui.autofill.ContentType EmailAddress = null;
    private static final androidx.compose.ui.autofill.ContentType Gender = null;
    private static final androidx.compose.ui.autofill.ContentType NewPassword = null;
    private static final androidx.compose.ui.autofill.ContentType NewUsername = null;
    private static final androidx.compose.ui.autofill.ContentType Password = null;
    private static final androidx.compose.ui.autofill.ContentType PersonFirstName = null;
    private static final androidx.compose.ui.autofill.ContentType PersonFullName = null;
    private static final androidx.compose.ui.autofill.ContentType PersonLastName = null;
    private static final androidx.compose.ui.autofill.ContentType PersonMiddleInitial = null;
    private static final androidx.compose.ui.autofill.ContentType PersonMiddleName = null;
    private static final androidx.compose.ui.autofill.ContentType PersonNamePrefix = null;
    private static final androidx.compose.ui.autofill.ContentType PersonNameSuffix = null;
    private static final androidx.compose.ui.autofill.ContentType PhoneCountryCode = null;
    private static final androidx.compose.ui.autofill.ContentType PhoneNumber = null;
    private static final androidx.compose.ui.autofill.ContentType PhoneNumberDevice = null;
    private static final androidx.compose.ui.autofill.ContentType PhoneNumberNational = null;
    private static final androidx.compose.ui.autofill.ContentType PostalAddress = null;
    private static final androidx.compose.ui.autofill.ContentType PostalCode = null;
    private static final androidx.compose.ui.autofill.ContentType PostalCodeExtended = null;
    private static final androidx.compose.ui.autofill.ContentType SmsOtpCode = null;
    private static final androidx.compose.ui.autofill.ContentType Username = null;
    private final java.util.Set<java.lang.String> contentHints;

    /* compiled from: ContentType.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bJ\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010M\u001a\u00020\u00042\u0006\u0010N\u001a\u00020OH\u0000¢\u0006\u0002\bPR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0011\u0010\u000f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0011\u0010\u0011\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u0011\u0010\u0013\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006R\u0011\u0010\u0015\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u0011\u0010\u0017\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0006R\u0011\u0010\u0019\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0006R\u0011\u0010\u001b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0006R\u0011\u0010\u001d\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0006R\u0011\u0010\u001f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0006R\u0011\u0010!\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0006R\u0011\u0010#\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0006R\u0011\u0010%\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0006R\u0011\u0010'\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0006R\u0011\u0010)\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0006R\u0011\u0010+\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0006R\u0011\u0010-\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0006R\u0011\u0010/\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0006R\u0011\u00101\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0006R\u0011\u00103\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0006R\u0011\u00105\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0006R\u0011\u00107\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0006R\u0011\u00109\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0006R\u0011\u0010;\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0006R\u0011\u0010=\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0006R\u0011\u0010?\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\u0006R\u0011\u0010A\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u0006R\u0011\u0010C\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u0006R\u0011\u0010E\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010\u0006R\u0011\u0010G\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010\u0006R\u0011\u0010I\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u0006R\u0011\u0010K\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010\u0006¨\u0006Q"}, d2 = {"Landroidx/compose/ui/autofill/ContentType$Companion;", "", "()V", "AddressAuxiliaryDetails", "Landroidx/compose/ui/autofill/ContentType;", "getAddressAuxiliaryDetails", "()Landroidx/compose/ui/autofill/ContentType;", "AddressCountry", "getAddressCountry", "AddressLocality", "getAddressLocality", "AddressRegion", "getAddressRegion", "AddressStreet", "getAddressStreet", "BirthDateDay", "getBirthDateDay", "BirthDateFull", "getBirthDateFull", "BirthDateMonth", "getBirthDateMonth", "BirthDateYear", "getBirthDateYear", "CreditCardExpirationDate", "getCreditCardExpirationDate", "CreditCardExpirationDay", "getCreditCardExpirationDay", "CreditCardExpirationMonth", "getCreditCardExpirationMonth", "CreditCardExpirationYear", "getCreditCardExpirationYear", "CreditCardNumber", "getCreditCardNumber", "CreditCardSecurityCode", "getCreditCardSecurityCode", "EmailAddress", "getEmailAddress", "Gender", "getGender", "NewPassword", "getNewPassword", "NewUsername", "getNewUsername", "Password", "getPassword", "PersonFirstName", "getPersonFirstName", "PersonFullName", "getPersonFullName", "PersonLastName", "getPersonLastName", "PersonMiddleInitial", "getPersonMiddleInitial", "PersonMiddleName", "getPersonMiddleName", "PersonNamePrefix", "getPersonNamePrefix", "PersonNameSuffix", "getPersonNameSuffix", "PhoneCountryCode", "getPhoneCountryCode", "PhoneNumber", "getPhoneNumber", "PhoneNumberDevice", "getPhoneNumberDevice", "PhoneNumberNational", "getPhoneNumberNational", "PostalAddress", "getPostalAddress", "PostalCode", "getPostalCode", "PostalCodeExtended", "getPostalCodeExtended", "SmsOtpCode", "getSmsOtpCode", "Username", "getUsername", "from", "value", "", "from$ui_release", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.ui.autofill.ContentType from$ui_release(java.lang.String r2) {
                r1 = this;
                int r0 = r2.hashCode()
                switch(r0) {
                    case -1844815832: goto L230;
                    case -1821235109: goto L222;
                    case -1757573738: goto L214;
                    case -1682373820: goto L206;
                    case -1492157798: goto L1f8;
                    case -1327425451: goto L1ea;
                    case -1249512767: goto L1dc;
                    case -1192969641: goto L1cc;
                    case -1151034798: goto L1bc;
                    case -1070931784: goto L1ac;
                    case -782964728: goto L19c;
                    case -742913724: goto L18c;
                    case -724274829: goto L17c;
                    case -613980922: goto L16c;
                    case -613352043: goto L15c;
                    case -398527665: goto L14c;
                    case -265713450: goto L13b;
                    case -50595520: goto L12b;
                    case 289393: goto L11a;
                    case 146220155: goto L10a;
                    case 530622780: goto Lfa;
                    case 531173098: goto Lea;
                    case 678483840: goto Lda;
                    case 956262285: goto Lca;
                    case 991032982: goto Lba;
                    case 1216985755: goto Laa;
                    case 1369618690: goto L9a;
                    case 1617991537: goto L8a;
                    case 1662667945: goto L7a;
                    case 1781320055: goto L6a;
                    case 1834963923: goto L5a;
                    case 1865618463: goto L49;
                    case 1917507122: goto L39;
                    case 1935279861: goto L29;
                    case 2006194929: goto L19;
                    case 2011152728: goto L9;
                    default: goto L7;
                }
            L7:
                goto L23e
            L9:
                java.lang.String r0 = "postalCode"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L13
                goto L23e
            L13:
                androidx.compose.ui.autofill.ContentType r2 = r1.getPostalCode()
                goto L244
            L19:
                java.lang.String r0 = "personNameSuffix"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L23
                goto L23e
            L23:
                androidx.compose.ui.autofill.ContentType r2 = r1.getPersonNameSuffix()
                goto L244
            L29:
                java.lang.String r0 = "personMiddleName"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L33
                goto L23e
            L33:
                androidx.compose.ui.autofill.ContentType r2 = r1.getPersonMiddleName()
                goto L244
            L39:
                java.lang.String r0 = "personNamePrefix"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L43
                goto L23e
            L43:
                androidx.compose.ui.autofill.ContentType r2 = r1.getPersonNamePrefix()
                goto L244
            L49:
                java.lang.String r0 = "smsOTPCode"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L54
                goto L23e
            L54:
                androidx.compose.ui.autofill.ContentType r2 = r1.getSmsOtpCode()
                goto L244
            L5a:
                java.lang.String r0 = "personGivenName"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L64
                goto L23e
            L64:
                androidx.compose.ui.autofill.ContentType r2 = r1.getPersonFirstName()
                goto L244
            L6a:
                java.lang.String r0 = "addressLocality"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L74
                goto L23e
            L74:
                androidx.compose.ui.autofill.ContentType r2 = r1.getAddressLocality()
                goto L244
            L7a:
                java.lang.String r0 = "postalAddress"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L84
                goto L23e
            L84:
                androidx.compose.ui.autofill.ContentType r2 = r1.getPostalAddress()
                goto L244
            L8a:
                java.lang.String r0 = "extendedPostalCode"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L94
                goto L23e
            L94:
                androidx.compose.ui.autofill.ContentType r2 = r1.getPostalCodeExtended()
                goto L244
            L9a:
                java.lang.String r0 = "addressCountry"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto La4
                goto L23e
            La4:
                androidx.compose.ui.autofill.ContentType r2 = r1.getAddressCountry()
                goto L244
            Laa:
                java.lang.String r0 = "password"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto Lb4
                goto L23e
            Lb4:
                androidx.compose.ui.autofill.ContentType r2 = r1.getPassword()
                goto L244
            Lba:
                java.lang.String r0 = "newUsername"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto Lc4
                goto L23e
            Lc4:
                androidx.compose.ui.autofill.ContentType r2 = r1.getNewUsername()
                goto L244
            Lca:
                java.lang.String r0 = "phoneNumberDevice"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto Ld4
                goto L23e
            Ld4:
                androidx.compose.ui.autofill.ContentType r2 = r1.getPhoneNumberDevice()
                goto L244
            Lda:
                java.lang.String r0 = "personName"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto Le4
                goto L23e
            Le4:
                androidx.compose.ui.autofill.ContentType r2 = r1.getPersonFullName()
                goto L244
            Lea:
                java.lang.String r0 = "birthDateYear"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto Lf4
                goto L23e
            Lf4:
                androidx.compose.ui.autofill.ContentType r2 = r1.getBirthDateYear()
                goto L244
            Lfa:
                java.lang.String r0 = "birthDateFull"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L104
                goto L23e
            L104:
                androidx.compose.ui.autofill.ContentType r2 = r1.getBirthDateFull()
                goto L244
            L10a:
                java.lang.String r0 = "extendedAddress"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L114
                goto L23e
            L114:
                androidx.compose.ui.autofill.ContentType r2 = r1.getAddressAuxiliaryDetails()
                goto L244
            L11a:
                java.lang.String r0 = "streetAddress"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L125
                goto L23e
            L125:
                androidx.compose.ui.autofill.ContentType r2 = r1.getAddressStreet()
                goto L244
            L12b:
                java.lang.String r0 = "phoneNational"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L135
                goto L23e
            L135:
                androidx.compose.ui.autofill.ContentType r2 = r1.getPhoneNumberNational()
                goto L244
            L13b:
                java.lang.String r0 = "username"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L146
                goto L23e
            L146:
                androidx.compose.ui.autofill.ContentType r2 = r1.getUsername()
                goto L244
            L14c:
                java.lang.String r0 = "birthDateDay"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L156
                goto L23e
            L156:
                androidx.compose.ui.autofill.ContentType r2 = r1.getBirthDateDay()
                goto L244
            L15c:
                java.lang.String r0 = "creditCardExpirationYear"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L166
                goto L23e
            L166:
                androidx.compose.ui.autofill.ContentType r2 = r1.getCreditCardExpirationYear()
                goto L244
            L16c:
                java.lang.String r0 = "creditCardExpirationDate"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L176
                goto L23e
            L176:
                androidx.compose.ui.autofill.ContentType r2 = r1.getCreditCardExpirationDate()
                goto L244
            L17c:
                java.lang.String r0 = "birthDateMonth"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L186
                goto L23e
            L186:
                androidx.compose.ui.autofill.ContentType r2 = r1.getBirthDateMonth()
                goto L244
            L18c:
                java.lang.String r0 = "personFamilyName"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L196
                goto L23e
            L196:
                androidx.compose.ui.autofill.ContentType r2 = r1.getPersonLastName()
                goto L244
            L19c:
                java.lang.String r0 = "addressRegion"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L1a6
                goto L23e
            L1a6:
                androidx.compose.ui.autofill.ContentType r2 = r1.getAddressRegion()
                goto L244
            L1ac:
                java.lang.String r0 = "emailAddress"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L1b6
                goto L23e
            L1b6:
                androidx.compose.ui.autofill.ContentType r2 = r1.getEmailAddress()
                goto L244
            L1bc:
                java.lang.String r0 = "creditCardNumber"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L1c6
                goto L23e
            L1c6:
                androidx.compose.ui.autofill.ContentType r2 = r1.getCreditCardNumber()
                goto L244
            L1cc:
                java.lang.String r0 = "phoneNumber"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L1d6
                goto L23e
            L1d6:
                androidx.compose.ui.autofill.ContentType r2 = r1.getPhoneNumber()
                goto L244
            L1dc:
                java.lang.String r0 = "gender"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L1e5
                goto L23e
            L1e5:
                androidx.compose.ui.autofill.ContentType r2 = r1.getGender()
                goto L244
            L1ea:
                java.lang.String r0 = "phoneCountryCode"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L1f3
                goto L23e
            L1f3:
                androidx.compose.ui.autofill.ContentType r2 = r1.getPhoneCountryCode()
                goto L244
            L1f8:
                java.lang.String r0 = "personMiddleInitial"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L201
                goto L23e
            L201:
                androidx.compose.ui.autofill.ContentType r2 = r1.getPersonMiddleInitial()
                goto L244
            L206:
                java.lang.String r0 = "creditCardExpirationDay"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L20f
                goto L23e
            L20f:
                androidx.compose.ui.autofill.ContentType r2 = r1.getCreditCardExpirationDay()
                goto L244
            L214:
                java.lang.String r0 = "creditCardSecurityCode"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L21d
                goto L23e
            L21d:
                androidx.compose.ui.autofill.ContentType r2 = r1.getCreditCardSecurityCode()
                goto L244
            L222:
                java.lang.String r0 = "newPassword"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L22b
                goto L23e
            L22b:
                androidx.compose.ui.autofill.ContentType r2 = r1.getNewPassword()
                goto L244
            L230:
                java.lang.String r0 = "creditCardExpirationMonth"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L239
                goto L23e
            L239:
                androidx.compose.ui.autofill.ContentType r2 = r1.getCreditCardExpirationMonth()
                goto L244
            L23e:
                androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
                r0.<init>(r2)
                r2 = r0
            L244:
                return r2
        }

        public final androidx.compose.ui.autofill.ContentType getAddressAuxiliaryDetails() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getAddressAuxiliaryDetails$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getAddressCountry() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getAddressCountry$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getAddressLocality() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getAddressLocality$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getAddressRegion() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getAddressRegion$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getAddressStreet() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getAddressStreet$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getBirthDateDay() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getBirthDateDay$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getBirthDateFull() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getBirthDateFull$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getBirthDateMonth() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getBirthDateMonth$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getBirthDateYear() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getBirthDateYear$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getCreditCardExpirationDate() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getCreditCardExpirationDate$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getCreditCardExpirationDay() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getCreditCardExpirationDay$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getCreditCardExpirationMonth() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getCreditCardExpirationMonth$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getCreditCardExpirationYear() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getCreditCardExpirationYear$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getCreditCardNumber() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getCreditCardNumber$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getCreditCardSecurityCode() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getCreditCardSecurityCode$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getEmailAddress() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getEmailAddress$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getGender() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getGender$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getNewPassword() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getNewPassword$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getNewUsername() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getNewUsername$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getPassword() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getPassword$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getPersonFirstName() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getPersonFirstName$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getPersonFullName() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getPersonFullName$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getPersonLastName() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getPersonLastName$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getPersonMiddleInitial() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getPersonMiddleInitial$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getPersonMiddleName() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getPersonMiddleName$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getPersonNamePrefix() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getPersonNamePrefix$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getPersonNameSuffix() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getPersonNameSuffix$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getPhoneCountryCode() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getPhoneCountryCode$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getPhoneNumber() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getPhoneNumber$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getPhoneNumberDevice() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getPhoneNumberDevice$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getPhoneNumberNational() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getPhoneNumberNational$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getPostalAddress() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getPostalAddress$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getPostalCode() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getPostalCode$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getPostalCodeExtended() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getPostalCodeExtended$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getSmsOtpCode() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getSmsOtpCode$cp()
                return r0
        }

        public final androidx.compose.ui.autofill.ContentType getUsername() {
                r1 = this;
                androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.access$getUsername$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.autofill.ContentType$Companion r0 = new androidx.compose.ui.autofill.ContentType$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.Companion = r0
            r0 = 8
            androidx.compose.ui.autofill.ContentType.$stable = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "username"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.Username = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "password"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.Password = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "emailAddress"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.EmailAddress = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "newUsername"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.NewUsername = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "newPassword"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.NewPassword = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "postalAddress"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.PostalAddress = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "postalCode"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.PostalCode = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "creditCardNumber"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.CreditCardNumber = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "creditCardSecurityCode"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.CreditCardSecurityCode = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "creditCardExpirationDate"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.CreditCardExpirationDate = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "creditCardExpirationMonth"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.CreditCardExpirationMonth = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "creditCardExpirationYear"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.CreditCardExpirationYear = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "creditCardExpirationDay"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.CreditCardExpirationDay = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "addressCountry"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.AddressCountry = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "addressRegion"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.AddressRegion = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "addressLocality"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.AddressLocality = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "streetAddress"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.AddressStreet = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "extendedAddress"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.AddressAuxiliaryDetails = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "extendedPostalCode"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.PostalCodeExtended = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "personName"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.PersonFullName = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "personGivenName"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.PersonFirstName = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "personFamilyName"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.PersonLastName = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "personMiddleName"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.PersonMiddleName = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "personMiddleInitial"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.PersonMiddleInitial = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "personNamePrefix"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.PersonNamePrefix = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "personNameSuffix"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.PersonNameSuffix = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "phoneNumber"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.PhoneNumber = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "phoneNumberDevice"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.PhoneNumberDevice = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "phoneCountryCode"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.PhoneCountryCode = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "phoneNational"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.PhoneNumberNational = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "gender"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.Gender = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "birthDateFull"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.BirthDateFull = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "birthDateDay"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.BirthDateDay = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "birthDateMonth"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.BirthDateMonth = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "birthDateYear"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.BirthDateYear = r0
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            java.lang.String r1 = "smsOTPCode"
            r0.<init>(r1)
            androidx.compose.ui.autofill.ContentType.SmsOtpCode = r0
            return
    }

    public ContentType(java.lang.String r1) {
            r0 = this;
            java.util.Set r1 = kotlin.collections.SetsKt.setOf(r1)
            r0.<init>(r1)
            return
    }

    private ContentType(java.util.Set<java.lang.String> r1) {
            r0 = this;
            r0.<init>()
            r0.contentHints = r1
            return
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getAddressAuxiliaryDetails$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.AddressAuxiliaryDetails
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getAddressCountry$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.AddressCountry
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getAddressLocality$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.AddressLocality
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getAddressRegion$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.AddressRegion
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getAddressStreet$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.AddressStreet
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getBirthDateDay$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.BirthDateDay
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getBirthDateFull$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.BirthDateFull
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getBirthDateMonth$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.BirthDateMonth
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getBirthDateYear$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.BirthDateYear
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getCreditCardExpirationDate$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.CreditCardExpirationDate
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getCreditCardExpirationDay$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.CreditCardExpirationDay
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getCreditCardExpirationMonth$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.CreditCardExpirationMonth
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getCreditCardExpirationYear$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.CreditCardExpirationYear
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getCreditCardNumber$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.CreditCardNumber
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getCreditCardSecurityCode$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.CreditCardSecurityCode
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getEmailAddress$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.EmailAddress
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getGender$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.Gender
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getNewPassword$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.NewPassword
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getNewUsername$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.NewUsername
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getPassword$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.Password
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getPersonFirstName$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.PersonFirstName
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getPersonFullName$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.PersonFullName
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getPersonLastName$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.PersonLastName
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getPersonMiddleInitial$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.PersonMiddleInitial
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getPersonMiddleName$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.PersonMiddleName
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getPersonNamePrefix$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.PersonNamePrefix
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getPersonNameSuffix$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.PersonNameSuffix
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getPhoneCountryCode$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.PhoneCountryCode
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getPhoneNumber$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.PhoneNumber
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getPhoneNumberDevice$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.PhoneNumberDevice
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getPhoneNumberNational$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.PhoneNumberNational
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getPostalAddress$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.PostalAddress
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getPostalCode$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.PostalCode
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getPostalCodeExtended$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.PostalCodeExtended
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getSmsOtpCode$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.SmsOtpCode
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.autofill.ContentType access$getUsername$cp() {
            androidx.compose.ui.autofill.ContentType r0 = androidx.compose.ui.autofill.ContentType.Username
            return r0
    }

    public final androidx.compose.ui.autofill.ContentType plus$ui_release(androidx.compose.ui.autofill.ContentType r2) {
            r1 = this;
            java.util.Set<java.lang.String> r0 = r1.contentHints
            java.util.Set<java.lang.String> r2 = r2.contentHints
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Set r2 = kotlin.collections.SetsKt.plus(r0, r2)
            androidx.compose.ui.autofill.ContentType r0 = new androidx.compose.ui.autofill.ContentType
            r0.<init>(r2)
            return r0
    }
}
