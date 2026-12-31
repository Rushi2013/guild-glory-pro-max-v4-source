package androidx.compose.ui.autofill;
/* compiled from: AndroidAutofillType.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\"2\u0010\u0000\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u00048\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0006\"\u001e\u0010\u0007\u001a\u00020\u0003*\u00020\u00028@X\u0081\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"androidAutofillTypes", "Ljava/util/HashMap;", "Landroidx/compose/ui/autofill/AutofillType;", "", "Lkotlin/collections/HashMap;", "getAndroidAutofillTypes$annotations", "()V", "androidType", "getAndroidType$annotations", "(Landroidx/compose/ui/autofill/AutofillType;)V", "getAndroidType", "(Landroidx/compose/ui/autofill/AutofillType;)Ljava/lang/String;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidAutofillType_androidKt {
    private static final java.util.HashMap<androidx.compose.ui.autofill.AutofillType, java.lang.String> androidAutofillTypes = null;

    static {
            r0 = 36
            kotlin.Pair[] r0 = new kotlin.Pair[r0]
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.EmailAddress
            java.lang.String r2 = "emailAddress"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 0
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.Username
            java.lang.String r2 = "username"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 1
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.Password
            java.lang.String r2 = "password"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 2
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.NewUsername
            java.lang.String r2 = "newUsername"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 3
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.NewPassword
            java.lang.String r2 = "newPassword"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 4
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.PostalAddress
            java.lang.String r2 = "postalAddress"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 5
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.PostalCode
            java.lang.String r2 = "postalCode"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 6
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.CreditCardNumber
            java.lang.String r2 = "creditCardNumber"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 7
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.CreditCardSecurityCode
            java.lang.String r2 = "creditCardSecurityCode"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 8
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.CreditCardExpirationDate
            java.lang.String r2 = "creditCardExpirationDate"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 9
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.CreditCardExpirationMonth
            java.lang.String r2 = "creditCardExpirationMonth"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 10
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.CreditCardExpirationYear
            java.lang.String r2 = "creditCardExpirationYear"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 11
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.CreditCardExpirationDay
            java.lang.String r2 = "creditCardExpirationDay"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 12
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.AddressCountry
            java.lang.String r2 = "addressCountry"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 13
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.AddressRegion
            java.lang.String r2 = "addressRegion"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 14
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.AddressLocality
            java.lang.String r2 = "addressLocality"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 15
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.AddressStreet
            java.lang.String r2 = "streetAddress"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 16
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.AddressAuxiliaryDetails
            java.lang.String r2 = "extendedAddress"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 17
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.PostalCodeExtended
            java.lang.String r2 = "extendedPostalCode"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 18
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.PersonFullName
            java.lang.String r2 = "personName"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 19
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.PersonFirstName
            java.lang.String r2 = "personGivenName"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 20
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.PersonLastName
            java.lang.String r2 = "personFamilyName"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 21
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.PersonMiddleName
            java.lang.String r2 = "personMiddleName"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 22
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.PersonMiddleInitial
            java.lang.String r2 = "personMiddleInitial"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 23
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.PersonNamePrefix
            java.lang.String r2 = "personNamePrefix"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 24
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.PersonNameSuffix
            java.lang.String r2 = "personNameSuffix"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 25
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.PhoneNumber
            java.lang.String r2 = "phoneNumber"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 26
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.PhoneNumberDevice
            java.lang.String r2 = "phoneNumberDevice"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 27
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.PhoneCountryCode
            java.lang.String r2 = "phoneCountryCode"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 28
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.PhoneNumberNational
            java.lang.String r2 = "phoneNational"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 29
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.Gender
            java.lang.String r2 = "gender"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 30
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.BirthDateFull
            java.lang.String r2 = "birthDateFull"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 31
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.BirthDateDay
            java.lang.String r2 = "birthDateDay"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 32
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.BirthDateMonth
            java.lang.String r2 = "birthDateMonth"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 33
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.BirthDateYear
            java.lang.String r2 = "birthDateYear"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 34
            r0[r2] = r1
            androidx.compose.ui.autofill.AutofillType r1 = androidx.compose.ui.autofill.AutofillType.SmsOtpCode
            java.lang.String r2 = "smsOTPCode"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 35
            r0[r2] = r1
            java.util.HashMap r0 = kotlin.collections.MapsKt.hashMapOf(r0)
            androidx.compose.ui.autofill.AndroidAutofillType_androidKt.androidAutofillTypes = r0
            return
    }

    private static /* synthetic */ void getAndroidAutofillTypes$annotations() {
            return
    }

    public static final java.lang.String getAndroidType(androidx.compose.ui.autofill.AutofillType r1) {
            java.util.HashMap<androidx.compose.ui.autofill.AutofillType, java.lang.String> r0 = androidx.compose.ui.autofill.AndroidAutofillType_androidKt.androidAutofillTypes
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto Lb
            return r1
        Lb:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unsupported autofill type"
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public static /* synthetic */ void getAndroidType$annotations(androidx.compose.ui.autofill.AutofillType r0) {
            return
    }
}
