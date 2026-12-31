package androidx.core.app;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
class NotificationCompatBuilder implements androidx.core.app.NotificationBuilderWithBuilderAccessor {
    private final java.util.List<android.os.Bundle> mActionExtrasList;
    private android.widget.RemoteViews mBigContentView;
    private final android.app.Notification.Builder mBuilder;
    private final androidx.core.app.NotificationCompat.Builder mBuilderCompat;
    private android.widget.RemoteViews mContentView;
    private final android.content.Context mContext;
    private final android.os.Bundle mExtras;
    private int mGroupAlertBehavior;
    private android.widget.RemoteViews mHeadsUpContentView;

    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static class Api20Impl {
        private Api20Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        static android.app.Notification.Builder addAction(android.app.Notification.Builder r0, android.app.Notification.Action r1) {
                android.app.Notification$Builder r0 = r0.addAction(r1)
                return r0
        }

        static android.app.Notification.Action.Builder addExtras(android.app.Notification.Action.Builder r0, android.os.Bundle r1) {
                android.app.Notification$Action$Builder r0 = r0.addExtras(r1)
                return r0
        }

        static android.app.Notification.Action.Builder addRemoteInput(android.app.Notification.Action.Builder r0, android.app.RemoteInput r1) {
                android.app.Notification$Action$Builder r0 = r0.addRemoteInput(r1)
                return r0
        }

        static android.app.Notification.Action build(android.app.Notification.Action.Builder r0) {
                android.app.Notification$Action r0 = r0.build()
                return r0
        }

        static android.app.Notification.Action.Builder createBuilder(int r1, java.lang.CharSequence r2, android.app.PendingIntent r3) {
                android.app.Notification$Action$Builder r0 = new android.app.Notification$Action$Builder
                r0.<init>(r1, r2, r3)
                return r0
        }

        static java.lang.String getGroup(android.app.Notification r0) {
                java.lang.String r0 = r0.getGroup()
                return r0
        }

        static android.app.Notification.Builder setGroup(android.app.Notification.Builder r0, java.lang.String r1) {
                android.app.Notification$Builder r0 = r0.setGroup(r1)
                return r0
        }

        static android.app.Notification.Builder setGroupSummary(android.app.Notification.Builder r0, boolean r1) {
                android.app.Notification$Builder r0 = r0.setGroupSummary(r1)
                return r0
        }

        static android.app.Notification.Builder setLocalOnly(android.app.Notification.Builder r0, boolean r1) {
                android.app.Notification$Builder r0 = r0.setLocalOnly(r1)
                return r0
        }

        static android.app.Notification.Builder setSortKey(android.app.Notification.Builder r0, java.lang.String r1) {
                android.app.Notification$Builder r0 = r0.setSortKey(r1)
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static class Api21Impl {
        private Api21Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        static android.app.Notification.Builder addPerson(android.app.Notification.Builder r0, java.lang.String r1) {
                android.app.Notification$Builder r0 = r0.addPerson(r1)
                return r0
        }

        static android.app.Notification.Builder setCategory(android.app.Notification.Builder r0, java.lang.String r1) {
                android.app.Notification$Builder r0 = r0.setCategory(r1)
                return r0
        }

        static android.app.Notification.Builder setColor(android.app.Notification.Builder r0, int r1) {
                android.app.Notification$Builder r0 = r0.setColor(r1)
                return r0
        }

        static android.app.Notification.Builder setPublicVersion(android.app.Notification.Builder r0, android.app.Notification r1) {
                android.app.Notification$Builder r0 = r0.setPublicVersion(r1)
                return r0
        }

        static android.app.Notification.Builder setSound(android.app.Notification.Builder r0, android.net.Uri r1, java.lang.Object r2) {
                android.media.AudioAttributes r2 = (android.media.AudioAttributes) r2
                android.app.Notification$Builder r0 = r0.setSound(r1, r2)
                return r0
        }

        static android.app.Notification.Builder setVisibility(android.app.Notification.Builder r0, int r1) {
                android.app.Notification$Builder r0 = r0.setVisibility(r1)
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static class Api23Impl {
        private Api23Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        static android.app.Notification.Action.Builder createBuilder(android.graphics.drawable.Icon r1, java.lang.CharSequence r2, android.app.PendingIntent r3) {
                android.app.Notification$Action$Builder r0 = new android.app.Notification$Action$Builder
                r0.<init>(r1, r2, r3)
                return r0
        }

        static android.app.Notification.Builder setLargeIcon(android.app.Notification.Builder r0, android.graphics.drawable.Icon r1) {
                android.app.Notification$Builder r0 = r0.setLargeIcon(r1)
                return r0
        }

        static android.app.Notification.Builder setSmallIcon(android.app.Notification.Builder r0, java.lang.Object r1) {
                android.graphics.drawable.Icon r1 = (android.graphics.drawable.Icon) r1
                android.app.Notification$Builder r0 = r0.setSmallIcon(r1)
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static class Api24Impl {
        private Api24Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        static android.app.Notification.Action.Builder setAllowGeneratedReplies(android.app.Notification.Action.Builder r0, boolean r1) {
                android.app.Notification$Action$Builder r0 = r0.setAllowGeneratedReplies(r1)
                return r0
        }

        static android.app.Notification.Builder setCustomBigContentView(android.app.Notification.Builder r0, android.widget.RemoteViews r1) {
                android.app.Notification$Builder r0 = r0.setCustomBigContentView(r1)
                return r0
        }

        static android.app.Notification.Builder setCustomContentView(android.app.Notification.Builder r0, android.widget.RemoteViews r1) {
                android.app.Notification$Builder r0 = r0.setCustomContentView(r1)
                return r0
        }

        static android.app.Notification.Builder setCustomHeadsUpContentView(android.app.Notification.Builder r0, android.widget.RemoteViews r1) {
                android.app.Notification$Builder r0 = r0.setCustomHeadsUpContentView(r1)
                return r0
        }

        static android.app.Notification.Builder setRemoteInputHistory(android.app.Notification.Builder r0, java.lang.CharSequence[] r1) {
                android.app.Notification$Builder r0 = r0.setRemoteInputHistory(r1)
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static class Api26Impl {
        private Api26Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        static android.app.Notification.Builder createBuilder(android.content.Context r1, java.lang.String r2) {
                android.app.Notification$Builder r0 = new android.app.Notification$Builder
                r0.<init>(r1, r2)
                return r0
        }

        static android.app.Notification.Builder setBadgeIconType(android.app.Notification.Builder r0, int r1) {
                android.app.Notification$Builder r0 = r0.setBadgeIconType(r1)
                return r0
        }

        static android.app.Notification.Builder setColorized(android.app.Notification.Builder r0, boolean r1) {
                android.app.Notification$Builder r0 = r0.setColorized(r1)
                return r0
        }

        static android.app.Notification.Builder setGroupAlertBehavior(android.app.Notification.Builder r0, int r1) {
                android.app.Notification$Builder r0 = r0.setGroupAlertBehavior(r1)
                return r0
        }

        static android.app.Notification.Builder setSettingsText(android.app.Notification.Builder r0, java.lang.CharSequence r1) {
                android.app.Notification$Builder r0 = r0.setSettingsText(r1)
                return r0
        }

        static android.app.Notification.Builder setShortcutId(android.app.Notification.Builder r0, java.lang.String r1) {
                android.app.Notification$Builder r0 = r0.setShortcutId(r1)
                return r0
        }

        static android.app.Notification.Builder setTimeoutAfter(android.app.Notification.Builder r0, long r1) {
                android.app.Notification$Builder r0 = r0.setTimeoutAfter(r1)
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static class Api28Impl {
        private Api28Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        static android.app.Notification.Builder addPerson(android.app.Notification.Builder r0, android.app.Person r1) {
                android.app.Notification$Builder r0 = r0.addPerson(r1)
                return r0
        }

        static android.app.Notification.Action.Builder setSemanticAction(android.app.Notification.Action.Builder r0, int r1) {
                android.app.Notification$Action$Builder r0 = r0.setSemanticAction(r1)
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static class Api29Impl {
        private Api29Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        static android.app.Notification.Builder setAllowSystemGeneratedContextualActions(android.app.Notification.Builder r0, boolean r1) {
                android.app.Notification$Builder r0 = r0.setAllowSystemGeneratedContextualActions(r1)
                return r0
        }

        static android.app.Notification.Builder setBubbleMetadata(android.app.Notification.Builder r0, android.app.Notification.BubbleMetadata r1) {
                android.app.Notification$Builder r0 = r0.setBubbleMetadata(r1)
                return r0
        }

        static android.app.Notification.Action.Builder setContextual(android.app.Notification.Action.Builder r0, boolean r1) {
                android.app.Notification$Action$Builder r0 = r0.setContextual(r1)
                return r0
        }

        static android.app.Notification.Builder setLocusId(android.app.Notification.Builder r0, java.lang.Object r1) {
                android.content.LocusId r1 = (android.content.LocusId) r1
                android.app.Notification$Builder r0 = r0.setLocusId(r1)
                return r0
        }
    }

    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static class Api31Impl {
        private Api31Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        static android.app.Notification.Action.Builder setAuthenticationRequired(android.app.Notification.Action.Builder r0, boolean r1) {
                android.app.Notification$Action$Builder r0 = r0.setAuthenticationRequired(r1)
                return r0
        }

        static android.app.Notification.Builder setForegroundServiceBehavior(android.app.Notification.Builder r0, int r1) {
                android.app.Notification$Builder r0 = r0.setForegroundServiceBehavior(r1)
                return r0
        }
    }

    NotificationCompatBuilder(androidx.core.app.NotificationCompat.Builder r15) {
            r14 = this;
            r14.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r14.mActionExtrasList = r0
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r14.mExtras = r0
            r14.mBuilderCompat = r15
            android.content.Context r0 = r15.mContext
            r14.mContext = r0
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r1 < r2) goto L28
            android.content.Context r1 = r15.mContext
            java.lang.String r3 = r15.mChannelId
            android.app.Notification$Builder r1 = androidx.core.app.NotificationCompatBuilder.Api26Impl.createBuilder(r1, r3)
            r14.mBuilder = r1
            goto L31
        L28:
            android.app.Notification$Builder r1 = new android.app.Notification$Builder
            android.content.Context r3 = r15.mContext
            r1.<init>(r3)
            r14.mBuilder = r1
        L31:
            android.app.Notification r1 = r15.mNotification
            android.app.Notification$Builder r3 = r14.mBuilder
            long r4 = r1.when
            android.app.Notification$Builder r3 = r3.setWhen(r4)
            int r4 = r1.icon
            int r5 = r1.iconLevel
            android.app.Notification$Builder r3 = r3.setSmallIcon(r4, r5)
            android.widget.RemoteViews r4 = r1.contentView
            android.app.Notification$Builder r3 = r3.setContent(r4)
            java.lang.CharSequence r4 = r1.tickerText
            android.widget.RemoteViews r5 = r15.mTickerView
            android.app.Notification$Builder r3 = r3.setTicker(r4, r5)
            long[] r4 = r1.vibrate
            android.app.Notification$Builder r3 = r3.setVibrate(r4)
            int r4 = r1.ledARGB
            int r5 = r1.ledOnMS
            int r6 = r1.ledOffMS
            android.app.Notification$Builder r3 = r3.setLights(r4, r5, r6)
            int r4 = r1.flags
            r5 = 2
            r4 = r4 & r5
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L6b
            r4 = r6
            goto L6c
        L6b:
            r4 = r7
        L6c:
            android.app.Notification$Builder r3 = r3.setOngoing(r4)
            int r4 = r1.flags
            r4 = r4 & 8
            if (r4 == 0) goto L78
            r4 = r6
            goto L79
        L78:
            r4 = r7
        L79:
            android.app.Notification$Builder r3 = r3.setOnlyAlertOnce(r4)
            int r4 = r1.flags
            r4 = r4 & 16
            if (r4 == 0) goto L85
            r4 = r6
            goto L86
        L85:
            r4 = r7
        L86:
            android.app.Notification$Builder r3 = r3.setAutoCancel(r4)
            int r4 = r1.defaults
            android.app.Notification$Builder r3 = r3.setDefaults(r4)
            java.lang.CharSequence r4 = r15.mContentTitle
            android.app.Notification$Builder r3 = r3.setContentTitle(r4)
            java.lang.CharSequence r4 = r15.mContentText
            android.app.Notification$Builder r3 = r3.setContentText(r4)
            java.lang.CharSequence r4 = r15.mContentInfo
            android.app.Notification$Builder r3 = r3.setContentInfo(r4)
            android.app.PendingIntent r4 = r15.mContentIntent
            android.app.Notification$Builder r3 = r3.setContentIntent(r4)
            android.app.PendingIntent r4 = r1.deleteIntent
            android.app.Notification$Builder r3 = r3.setDeleteIntent(r4)
            android.app.PendingIntent r4 = r15.mFullScreenIntent
            int r8 = r1.flags
            r8 = r8 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto Lb8
            r8 = r6
            goto Lb9
        Lb8:
            r8 = r7
        Lb9:
            android.app.Notification$Builder r3 = r3.setFullScreenIntent(r4, r8)
            int r4 = r15.mNumber
            android.app.Notification$Builder r3 = r3.setNumber(r4)
            int r4 = r15.mProgressMax
            int r8 = r15.mProgress
            boolean r9 = r15.mProgressIndeterminate
            r3.setProgress(r4, r8, r9)
            android.app.Notification$Builder r3 = r14.mBuilder
            androidx.core.graphics.drawable.IconCompat r4 = r15.mLargeIcon
            r8 = 0
            if (r4 != 0) goto Ld5
            r0 = r8
            goto Ldb
        Ld5:
            androidx.core.graphics.drawable.IconCompat r4 = r15.mLargeIcon
            android.graphics.drawable.Icon r0 = r4.toIcon(r0)
        Ldb:
            androidx.core.app.NotificationCompatBuilder.Api23Impl.setLargeIcon(r3, r0)
            android.app.Notification$Builder r0 = r14.mBuilder
            java.lang.CharSequence r3 = r15.mSubText
            android.app.Notification$Builder r0 = r0.setSubText(r3)
            boolean r3 = r15.mUseChronometer
            android.app.Notification$Builder r0 = r0.setUsesChronometer(r3)
            int r3 = r15.mPriority
            r0.setPriority(r3)
            androidx.core.app.NotificationCompat$Style r0 = r15.mStyle
            boolean r0 = r0 instanceof androidx.core.app.NotificationCompat.CallStyle
            if (r0 == 0) goto L113
            androidx.core.app.NotificationCompat$Style r0 = r15.mStyle
            androidx.core.app.NotificationCompat$CallStyle r0 = (androidx.core.app.NotificationCompat.CallStyle) r0
            java.util.ArrayList r0 = r0.getActionsListWithSystemActions()
            java.util.Iterator r0 = r0.iterator()
        L103:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L129
            java.lang.Object r3 = r0.next()
            androidx.core.app.NotificationCompat$Action r3 = (androidx.core.app.NotificationCompat.Action) r3
            r14.addAction(r3)
            goto L103
        L113:
            java.util.ArrayList<androidx.core.app.NotificationCompat$Action> r0 = r15.mActions
            java.util.Iterator r0 = r0.iterator()
        L119:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L129
            java.lang.Object r3 = r0.next()
            androidx.core.app.NotificationCompat$Action r3 = (androidx.core.app.NotificationCompat.Action) r3
            r14.addAction(r3)
            goto L119
        L129:
            android.os.Bundle r0 = r15.mExtras
            if (r0 == 0) goto L134
            android.os.Bundle r0 = r14.mExtras
            android.os.Bundle r3 = r15.mExtras
            r0.putAll(r3)
        L134:
            android.widget.RemoteViews r0 = r15.mContentView
            r14.mContentView = r0
            android.widget.RemoteViews r0 = r15.mBigContentView
            r14.mBigContentView = r0
            android.app.Notification$Builder r0 = r14.mBuilder
            boolean r3 = r15.mShowWhen
            r0.setShowWhen(r3)
            android.app.Notification$Builder r0 = r14.mBuilder
            boolean r3 = r15.mLocalOnly
            androidx.core.app.NotificationCompatBuilder.Api20Impl.setLocalOnly(r0, r3)
            android.app.Notification$Builder r0 = r14.mBuilder
            java.lang.String r3 = r15.mGroupKey
            androidx.core.app.NotificationCompatBuilder.Api20Impl.setGroup(r0, r3)
            android.app.Notification$Builder r0 = r14.mBuilder
            java.lang.String r3 = r15.mSortKey
            androidx.core.app.NotificationCompatBuilder.Api20Impl.setSortKey(r0, r3)
            android.app.Notification$Builder r0 = r14.mBuilder
            boolean r3 = r15.mGroupSummary
            androidx.core.app.NotificationCompatBuilder.Api20Impl.setGroupSummary(r0, r3)
            int r0 = r15.mGroupAlertBehavior
            r14.mGroupAlertBehavior = r0
            android.app.Notification$Builder r0 = r14.mBuilder
            java.lang.String r3 = r15.mCategory
            androidx.core.app.NotificationCompatBuilder.Api21Impl.setCategory(r0, r3)
            android.app.Notification$Builder r0 = r14.mBuilder
            int r3 = r15.mColor
            androidx.core.app.NotificationCompatBuilder.Api21Impl.setColor(r0, r3)
            android.app.Notification$Builder r0 = r14.mBuilder
            int r3 = r15.mVisibility
            androidx.core.app.NotificationCompatBuilder.Api21Impl.setVisibility(r0, r3)
            android.app.Notification$Builder r0 = r14.mBuilder
            android.app.Notification r3 = r15.mPublicVersion
            androidx.core.app.NotificationCompatBuilder.Api21Impl.setPublicVersion(r0, r3)
            android.app.Notification$Builder r0 = r14.mBuilder
            android.net.Uri r3 = r1.sound
            android.media.AudioAttributes r4 = r1.audioAttributes
            androidx.core.app.NotificationCompatBuilder.Api21Impl.setSound(r0, r3, r4)
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 28
            if (r0 >= r3) goto L19b
            java.util.ArrayList<androidx.core.app.Person> r0 = r15.mPersonList
            java.util.List r0 = getPeople(r0)
            java.util.ArrayList<java.lang.String> r4 = r15.mPeople
            java.util.List r0 = combineLists(r0, r4)
            goto L19d
        L19b:
            java.util.ArrayList<java.lang.String> r0 = r15.mPeople
        L19d:
            if (r0 == 0) goto L1bb
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto L1bb
            java.util.Iterator r0 = r0.iterator()
        L1a9:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L1bb
            java.lang.Object r4 = r0.next()
            java.lang.String r4 = (java.lang.String) r4
            android.app.Notification$Builder r9 = r14.mBuilder
            androidx.core.app.NotificationCompatBuilder.Api21Impl.addPerson(r9, r4)
            goto L1a9
        L1bb:
            android.widget.RemoteViews r0 = r15.mHeadsUpContentView
            r14.mHeadsUpContentView = r0
            java.util.ArrayList<androidx.core.app.NotificationCompat$Action> r0 = r15.mInvisibleActions
            int r0 = r0.size()
            if (r0 <= 0) goto L215
            android.os.Bundle r0 = r15.getExtras()
            java.lang.String r4 = "android.car.EXTENSIONS"
            android.os.Bundle r0 = r0.getBundle(r4)
            if (r0 != 0) goto L1d8
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
        L1d8:
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>(r0)
            android.os.Bundle r10 = new android.os.Bundle
            r10.<init>()
            r11 = r7
        L1e3:
            java.util.ArrayList<androidx.core.app.NotificationCompat$Action> r12 = r15.mInvisibleActions
            int r12 = r12.size()
            if (r11 >= r12) goto L201
            java.lang.String r12 = java.lang.Integer.toString(r11)
            java.util.ArrayList<androidx.core.app.NotificationCompat$Action> r13 = r15.mInvisibleActions
            java.lang.Object r13 = r13.get(r11)
            androidx.core.app.NotificationCompat$Action r13 = (androidx.core.app.NotificationCompat.Action) r13
            android.os.Bundle r13 = androidx.core.app.NotificationCompatJellybean.getBundleForAction(r13)
            r10.putBundle(r12, r13)
            int r11 = r11 + 1
            goto L1e3
        L201:
            java.lang.String r11 = "invisible_actions"
            r0.putBundle(r11, r10)
            r9.putBundle(r11, r10)
            android.os.Bundle r10 = r15.getExtras()
            r10.putBundle(r4, r0)
            android.os.Bundle r0 = r14.mExtras
            r0.putBundle(r4, r9)
        L215:
            java.lang.Object r0 = r15.mSmallIcon
            if (r0 == 0) goto L220
            android.app.Notification$Builder r0 = r14.mBuilder
            java.lang.Object r4 = r15.mSmallIcon
            androidx.core.app.NotificationCompatBuilder.Api23Impl.setSmallIcon(r0, r4)
        L220:
            android.app.Notification$Builder r0 = r14.mBuilder
            android.os.Bundle r4 = r15.mExtras
            r0.setExtras(r4)
            android.app.Notification$Builder r0 = r14.mBuilder
            java.lang.CharSequence[] r4 = r15.mRemoteInputHistory
            androidx.core.app.NotificationCompatBuilder.Api24Impl.setRemoteInputHistory(r0, r4)
            android.widget.RemoteViews r0 = r15.mContentView
            if (r0 == 0) goto L239
            android.app.Notification$Builder r0 = r14.mBuilder
            android.widget.RemoteViews r4 = r15.mContentView
            androidx.core.app.NotificationCompatBuilder.Api24Impl.setCustomContentView(r0, r4)
        L239:
            android.widget.RemoteViews r0 = r15.mBigContentView
            if (r0 == 0) goto L244
            android.app.Notification$Builder r0 = r14.mBuilder
            android.widget.RemoteViews r4 = r15.mBigContentView
            androidx.core.app.NotificationCompatBuilder.Api24Impl.setCustomBigContentView(r0, r4)
        L244:
            android.widget.RemoteViews r0 = r15.mHeadsUpContentView
            if (r0 == 0) goto L24f
            android.app.Notification$Builder r0 = r14.mBuilder
            android.widget.RemoteViews r4 = r15.mHeadsUpContentView
            androidx.core.app.NotificationCompatBuilder.Api24Impl.setCustomHeadsUpContentView(r0, r4)
        L24f:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r2) goto L29a
            android.app.Notification$Builder r0 = r14.mBuilder
            int r4 = r15.mBadgeIcon
            androidx.core.app.NotificationCompatBuilder.Api26Impl.setBadgeIconType(r0, r4)
            android.app.Notification$Builder r0 = r14.mBuilder
            java.lang.CharSequence r4 = r15.mSettingsText
            androidx.core.app.NotificationCompatBuilder.Api26Impl.setSettingsText(r0, r4)
            android.app.Notification$Builder r0 = r14.mBuilder
            java.lang.String r4 = r15.mShortcutId
            androidx.core.app.NotificationCompatBuilder.Api26Impl.setShortcutId(r0, r4)
            android.app.Notification$Builder r0 = r14.mBuilder
            long r9 = r15.mTimeout
            androidx.core.app.NotificationCompatBuilder.Api26Impl.setTimeoutAfter(r0, r9)
            android.app.Notification$Builder r0 = r14.mBuilder
            int r4 = r15.mGroupAlertBehavior
            androidx.core.app.NotificationCompatBuilder.Api26Impl.setGroupAlertBehavior(r0, r4)
            boolean r0 = r15.mColorizedSet
            if (r0 == 0) goto L281
            android.app.Notification$Builder r0 = r14.mBuilder
            boolean r4 = r15.mColorized
            androidx.core.app.NotificationCompatBuilder.Api26Impl.setColorized(r0, r4)
        L281:
            java.lang.String r0 = r15.mChannelId
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L29a
            android.app.Notification$Builder r0 = r14.mBuilder
            android.app.Notification$Builder r0 = r0.setSound(r8)
            android.app.Notification$Builder r0 = r0.setDefaults(r7)
            android.app.Notification$Builder r0 = r0.setLights(r7, r7, r7)
            r0.setVibrate(r8)
        L29a:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r3) goto L2ba
            java.util.ArrayList<androidx.core.app.Person> r0 = r15.mPersonList
            java.util.Iterator r0 = r0.iterator()
        L2a4:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L2ba
            java.lang.Object r3 = r0.next()
            androidx.core.app.Person r3 = (androidx.core.app.Person) r3
            android.app.Notification$Builder r4 = r14.mBuilder
            android.app.Person r3 = r3.toAndroidPerson()
            androidx.core.app.NotificationCompatBuilder.Api28Impl.addPerson(r4, r3)
            goto L2a4
        L2ba:
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            if (r0 < r3) goto L2e1
            android.app.Notification$Builder r0 = r14.mBuilder
            boolean r3 = r15.mAllowSystemGeneratedContextualActions
            androidx.core.app.NotificationCompatBuilder.Api29Impl.setAllowSystemGeneratedContextualActions(r0, r3)
            android.app.Notification$Builder r0 = r14.mBuilder
            androidx.core.app.NotificationCompat$BubbleMetadata r3 = r15.mBubbleMetadata
            android.app.Notification$BubbleMetadata r3 = androidx.core.app.NotificationCompat.BubbleMetadata.toPlatform(r3)
            androidx.core.app.NotificationCompatBuilder.Api29Impl.setBubbleMetadata(r0, r3)
            androidx.core.content.LocusIdCompat r0 = r15.mLocusId
            if (r0 == 0) goto L2e1
            android.app.Notification$Builder r0 = r14.mBuilder
            androidx.core.content.LocusIdCompat r3 = r15.mLocusId
            android.content.LocusId r3 = r3.toLocusId()
            androidx.core.app.NotificationCompatBuilder.Api29Impl.setLocusId(r0, r3)
        L2e1:
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            if (r0 < r3) goto L2f2
            int r0 = r15.mFgsDeferBehavior
            if (r0 == 0) goto L2f2
            android.app.Notification$Builder r0 = r14.mBuilder
            int r3 = r15.mFgsDeferBehavior
            androidx.core.app.NotificationCompatBuilder.Api31Impl.setForegroundServiceBehavior(r0, r3)
        L2f2:
            boolean r15 = r15.mSilent
            if (r15 == 0) goto L33b
            androidx.core.app.NotificationCompat$Builder r15 = r14.mBuilderCompat
            boolean r15 = r15.mGroupSummary
            if (r15 == 0) goto L2ff
            r14.mGroupAlertBehavior = r5
            goto L301
        L2ff:
            r14.mGroupAlertBehavior = r6
        L301:
            android.app.Notification$Builder r15 = r14.mBuilder
            r15.setVibrate(r8)
            android.app.Notification$Builder r15 = r14.mBuilder
            r15.setSound(r8)
            int r15 = r1.defaults
            r15 = r15 & (-2)
            r1.defaults = r15
            int r15 = r1.defaults
            r15 = r15 & (-3)
            r1.defaults = r15
            android.app.Notification$Builder r15 = r14.mBuilder
            int r0 = r1.defaults
            r15.setDefaults(r0)
            int r15 = android.os.Build.VERSION.SDK_INT
            if (r15 < r2) goto L33b
            androidx.core.app.NotificationCompat$Builder r15 = r14.mBuilderCompat
            java.lang.String r15 = r15.mGroupKey
            boolean r15 = android.text.TextUtils.isEmpty(r15)
            if (r15 == 0) goto L334
            android.app.Notification$Builder r15 = r14.mBuilder
            java.lang.String r0 = "silent"
            androidx.core.app.NotificationCompatBuilder.Api20Impl.setGroup(r15, r0)
        L334:
            android.app.Notification$Builder r15 = r14.mBuilder
            int r0 = r14.mGroupAlertBehavior
            androidx.core.app.NotificationCompatBuilder.Api26Impl.setGroupAlertBehavior(r15, r0)
        L33b:
            return
    }

    private void addAction(androidx.core.app.NotificationCompat.Action r6) {
            r5 = this;
            androidx.core.graphics.drawable.IconCompat r0 = r6.getIconCompat()
            if (r0 == 0) goto Lb
            android.graphics.drawable.Icon r0 = r0.toIcon()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            java.lang.CharSequence r1 = r6.getTitle()
            android.app.PendingIntent r2 = r6.getActionIntent()
            android.app.Notification$Action$Builder r0 = androidx.core.app.NotificationCompatBuilder.Api23Impl.createBuilder(r0, r1, r2)
            androidx.core.app.RemoteInput[] r1 = r6.getRemoteInputs()
            if (r1 == 0) goto L32
            androidx.core.app.RemoteInput[] r1 = r6.getRemoteInputs()
            android.app.RemoteInput[] r1 = androidx.core.app.RemoteInput.fromCompat(r1)
            int r2 = r1.length
            r3 = 0
        L28:
            if (r3 >= r2) goto L32
            r4 = r1[r3]
            androidx.core.app.NotificationCompatBuilder.Api20Impl.addRemoteInput(r0, r4)
            int r3 = r3 + 1
            goto L28
        L32:
            android.os.Bundle r1 = r6.getExtras()
            if (r1 == 0) goto L42
            android.os.Bundle r1 = new android.os.Bundle
            android.os.Bundle r2 = r6.getExtras()
            r1.<init>(r2)
            goto L47
        L42:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
        L47:
            java.lang.String r2 = "android.support.allowGeneratedReplies"
            boolean r3 = r6.getAllowGeneratedReplies()
            r1.putBoolean(r2, r3)
            boolean r2 = r6.getAllowGeneratedReplies()
            androidx.core.app.NotificationCompatBuilder.Api24Impl.setAllowGeneratedReplies(r0, r2)
            java.lang.String r2 = "android.support.action.semanticAction"
            int r3 = r6.getSemanticAction()
            r1.putInt(r2, r3)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 28
            if (r2 < r3) goto L6d
            int r2 = r6.getSemanticAction()
            androidx.core.app.NotificationCompatBuilder.Api28Impl.setSemanticAction(r0, r2)
        L6d:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            if (r2 < r3) goto L7a
            boolean r2 = r6.isContextual()
            androidx.core.app.NotificationCompatBuilder.Api29Impl.setContextual(r0, r2)
        L7a:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            if (r2 < r3) goto L87
            boolean r2 = r6.isAuthenticationRequired()
            androidx.core.app.NotificationCompatBuilder.Api31Impl.setAuthenticationRequired(r0, r2)
        L87:
            java.lang.String r2 = "android.support.action.showsUserInterface"
            boolean r6 = r6.getShowsUserInterface()
            r1.putBoolean(r2, r6)
            androidx.core.app.NotificationCompatBuilder.Api20Impl.addExtras(r0, r1)
            android.app.Notification$Builder r6 = r5.mBuilder
            android.app.Notification$Action r0 = androidx.core.app.NotificationCompatBuilder.Api20Impl.build(r0)
            androidx.core.app.NotificationCompatBuilder.Api20Impl.addAction(r6, r0)
            return
    }

    private static java.util.List<java.lang.String> combineLists(java.util.List<java.lang.String> r3, java.util.List<java.lang.String> r4) {
            if (r3 != 0) goto L3
            return r4
        L3:
            if (r4 != 0) goto L6
            return r3
        L6:
            androidx.collection.ArraySet r0 = new androidx.collection.ArraySet
            int r1 = r3.size()
            int r2 = r4.size()
            int r1 = r1 + r2
            r0.<init>(r1)
            r0.addAll(r3)
            r0.addAll(r4)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r0)
            return r3
    }

    private static java.util.List<java.lang.String> getPeople(java.util.List<androidx.core.app.Person> r2) {
            if (r2 != 0) goto L4
            r2 = 0
            return r2
        L4:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r2.size()
            r0.<init>(r1)
            java.util.Iterator r2 = r2.iterator()
        L11:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r2.next()
            androidx.core.app.Person r1 = (androidx.core.app.Person) r1
            java.lang.String r1 = r1.resolveToLegacyUri()
            r0.add(r1)
            goto L11
        L25:
            return r0
    }

    private void removeSoundAndVibration(android.app.Notification r2) {
            r1 = this;
            r0 = 0
            r2.sound = r0
            r2.vibrate = r0
            int r0 = r2.defaults
            r0 = r0 & (-2)
            r2.defaults = r0
            int r0 = r2.defaults
            r0 = r0 & (-3)
            r2.defaults = r0
            return
    }

    public android.app.Notification build() {
            r3 = this;
            androidx.core.app.NotificationCompat$Builder r0 = r3.mBuilderCompat
            androidx.core.app.NotificationCompat$Style r0 = r0.mStyle
            if (r0 == 0) goto L9
            r0.apply(r3)
        L9:
            if (r0 == 0) goto L10
            android.widget.RemoteViews r1 = r0.makeContentView(r3)
            goto L11
        L10:
            r1 = 0
        L11:
            android.app.Notification r2 = r3.buildInternal()
            if (r1 == 0) goto L1a
            r2.contentView = r1
            goto L26
        L1a:
            androidx.core.app.NotificationCompat$Builder r1 = r3.mBuilderCompat
            android.widget.RemoteViews r1 = r1.mContentView
            if (r1 == 0) goto L26
            androidx.core.app.NotificationCompat$Builder r1 = r3.mBuilderCompat
            android.widget.RemoteViews r1 = r1.mContentView
            r2.contentView = r1
        L26:
            if (r0 == 0) goto L30
            android.widget.RemoteViews r1 = r0.makeBigContentView(r3)
            if (r1 == 0) goto L30
            r2.bigContentView = r1
        L30:
            if (r0 == 0) goto L3e
            androidx.core.app.NotificationCompat$Builder r1 = r3.mBuilderCompat
            androidx.core.app.NotificationCompat$Style r1 = r1.mStyle
            android.widget.RemoteViews r1 = r1.makeHeadsUpContentView(r3)
            if (r1 == 0) goto L3e
            r2.headsUpContentView = r1
        L3e:
            if (r0 == 0) goto L49
            android.os.Bundle r1 = androidx.core.app.NotificationCompat.getExtras(r2)
            if (r1 == 0) goto L49
            r0.addCompatExtras(r1)
        L49:
            return r2
    }

    protected android.app.Notification buildInternal() {
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto Ld
            android.app.Notification$Builder r0 = r3.mBuilder
            android.app.Notification r0 = r0.build()
            return r0
        Ld:
            android.app.Notification$Builder r0 = r3.mBuilder
            android.app.Notification r0 = r0.build()
            int r1 = r3.mGroupAlertBehavior
            if (r1 == 0) goto L3f
            java.lang.String r1 = androidx.core.app.NotificationCompatBuilder.Api20Impl.getGroup(r0)
            if (r1 == 0) goto L2b
            int r1 = r0.flags
            r1 = r1 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L2b
            int r1 = r3.mGroupAlertBehavior
            r2 = 2
            if (r1 != r2) goto L2b
            r3.removeSoundAndVibration(r0)
        L2b:
            java.lang.String r1 = androidx.core.app.NotificationCompatBuilder.Api20Impl.getGroup(r0)
            if (r1 == 0) goto L3f
            int r1 = r0.flags
            r1 = r1 & 512(0x200, float:7.17E-43)
            if (r1 != 0) goto L3f
            int r1 = r3.mGroupAlertBehavior
            r2 = 1
            if (r1 != r2) goto L3f
            r3.removeSoundAndVibration(r0)
        L3f:
            return r0
    }

    @Override // androidx.core.app.NotificationBuilderWithBuilderAccessor
    public android.app.Notification.Builder getBuilder() {
            r1 = this;
            android.app.Notification$Builder r0 = r1.mBuilder
            return r0
    }

    android.content.Context getContext() {
            r1 = this;
            android.content.Context r0 = r1.mContext
            return r0
    }
}
