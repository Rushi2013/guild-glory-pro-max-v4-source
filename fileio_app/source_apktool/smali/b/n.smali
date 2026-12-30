.class public final Lb/n;
.super Le/k;
.source "SourceFile"


# instance fields
.field public final synthetic h:Lcom/guild/glory/updated/dbs3/MainActivity;


# direct methods
.method public constructor <init>(Lcom/guild/glory/updated/dbs3/MainActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb/n;->h:Lcom/guild/glory/updated/dbs3/MainActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Le/k;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(ILf/a;Ljava/lang/Object;)V
    .locals 9

    .line 1
    const-string v0, "contract"

    .line 2
    .line 3
    invoke-static {p2, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lb/n;->h:Lcom/guild/glory/updated/dbs3/MainActivity;

    .line 7
    .line 8
    invoke-virtual {p2, v1, p3}, Lf/a;->b(Lcom/guild/glory/updated/dbs3/MainActivity;Ljava/lang/Object;)LE0/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    new-instance p2, Landroid/os/Handler;

    .line 15
    .line 16
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-direct {p2, p3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 21
    .line 22
    .line 23
    new-instance p3, Lb/l;

    .line 24
    .line 25
    invoke-direct {p3, p0, p1, v0}, Lb/l;-><init>(Lb/n;ILE0/a;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, p3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    invoke-virtual {p2, v1, p3}, Lf/a;->a(Lcom/guild/glory/updated/dbs3/MainActivity;Ljava/lang/Object;)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 37
    .line 38
    .line 39
    move-result-object p3

    .line 40
    if-eqz p3, :cond_1

    .line 41
    .line 42
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    invoke-static {p3}, LD1/i;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p3}, Landroid/os/Bundle;->getClassLoader()Ljava/lang/ClassLoader;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    if-nez p3, :cond_1

    .line 54
    .line 55
    invoke-virtual {v1}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    invoke-virtual {p2, p3}, Landroid/content/Intent;->setExtrasClassLoader(Ljava/lang/ClassLoader;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    const-string p3, "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE"

    .line 63
    .line 64
    invoke-virtual {p2, p3}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    invoke-virtual {p2, p3}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {p2, p3}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    move-object v8, v0

    .line 78
    goto :goto_0

    .line 79
    :cond_2
    const/4 p3, 0x0

    .line 80
    move-object v8, p3

    .line 81
    :goto_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    const-string v0, "androidx.activity.result.contract.action.REQUEST_PERMISSIONS"

    .line 86
    .line 87
    invoke-virtual {v0, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result p3

    .line 91
    if-eqz p3, :cond_b

    .line 92
    .line 93
    const-string p3, "androidx.activity.result.contract.extra.PERMISSIONS"

    .line 94
    .line 95
    invoke-virtual {p2, p3}, Landroid/content/Intent;->getStringArrayExtra(Ljava/lang/String;)[Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    const/4 p3, 0x0

    .line 100
    if-nez p2, :cond_3

    .line 101
    .line 102
    new-array p2, p3, [Ljava/lang/String;

    .line 103
    .line 104
    :cond_3
    new-instance v0, Ljava/util/HashSet;

    .line 105
    .line 106
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 107
    .line 108
    .line 109
    move v2, p3

    .line 110
    :goto_1
    array-length v3, p2

    .line 111
    if-ge v2, v3, :cond_6

    .line 112
    .line 113
    aget-object v3, p2, v2

    .line 114
    .line 115
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    if-nez v3, :cond_5

    .line 120
    .line 121
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 122
    .line 123
    const/16 v4, 0x21

    .line 124
    .line 125
    if-ge v3, v4, :cond_4

    .line 126
    .line 127
    aget-object v3, p2, v2

    .line 128
    .line 129
    const-string v4, "android.permission.POST_NOTIFICATIONS"

    .line 130
    .line 131
    invoke-static {v3, v4}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    if-eqz v3, :cond_4

    .line 136
    .line 137
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 148
    .line 149
    new-instance p3, Ljava/lang/StringBuilder;

    .line 150
    .line 151
    const-string v0, "Permission request for permissions "

    .line 152
    .line 153
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-static {p2}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p2

    .line 160
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    const-string p2, " must not contain null or empty values"

    .line 164
    .line 165
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    throw p1

    .line 176
    :cond_6
    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    if-lez v2, :cond_7

    .line 181
    .line 182
    array-length v3, p2

    .line 183
    sub-int/2addr v3, v2

    .line 184
    new-array v3, v3, [Ljava/lang/String;

    .line 185
    .line 186
    goto :goto_2

    .line 187
    :cond_7
    move-object v3, p2

    .line 188
    :goto_2
    if-lez v2, :cond_a

    .line 189
    .line 190
    array-length v4, p2

    .line 191
    if-ne v2, v4, :cond_8

    .line 192
    .line 193
    goto :goto_4

    .line 194
    :cond_8
    move v2, p3

    .line 195
    :goto_3
    array-length v4, p2

    .line 196
    if-ge p3, v4, :cond_a

    .line 197
    .line 198
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 199
    .line 200
    .line 201
    move-result-object v4

    .line 202
    invoke-virtual {v0, v4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v4

    .line 206
    if-nez v4, :cond_9

    .line 207
    .line 208
    add-int/lit8 v4, v2, 0x1

    .line 209
    .line 210
    aget-object v5, p2, p3

    .line 211
    .line 212
    aput-object v5, v3, v2

    .line 213
    .line 214
    move v2, v4

    .line 215
    :cond_9
    add-int/lit8 p3, p3, 0x1

    .line 216
    .line 217
    goto :goto_3

    .line 218
    :cond_a
    invoke-virtual {v1, p2, p1}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    .line 219
    .line 220
    .line 221
    goto :goto_4

    .line 222
    :cond_b
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object p3

    .line 226
    const-string v0, "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST"

    .line 227
    .line 228
    invoke-virtual {v0, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result p3

    .line 232
    if-eqz p3, :cond_c

    .line 233
    .line 234
    const-string p3, "androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST"

    .line 235
    .line 236
    invoke-virtual {p2, p3}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 237
    .line 238
    .line 239
    move-result-object p2

    .line 240
    check-cast p2, Le/m;

    .line 241
    .line 242
    :try_start_0
    invoke-static {p2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    iget-object v2, p2, Le/m;->d:Landroid/content/IntentSender;

    .line 246
    .line 247
    iget-object v4, p2, Le/m;->e:Landroid/content/Intent;

    .line 248
    .line 249
    iget v5, p2, Le/m;->f:I

    .line 250
    .line 251
    iget v6, p2, Le/m;->g:I

    .line 252
    .line 253
    const/4 v7, 0x0

    .line 254
    move v3, p1

    .line 255
    invoke-virtual/range {v1 .. v8}, Lb/p;->startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/content/IntentSender$SendIntentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 256
    .line 257
    .line 258
    goto :goto_4

    .line 259
    :catch_0
    move-exception p2

    .line 260
    new-instance p3, Landroid/os/Handler;

    .line 261
    .line 262
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    invoke-direct {p3, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 267
    .line 268
    .line 269
    new-instance v0, Lb/m;

    .line 270
    .line 271
    const/4 v1, 0x0

    .line 272
    invoke-direct {v0, p0, p1, p2, v1}, Lb/m;-><init>(Ljava/lang/Object;ILjava/io/Serializable;I)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {p3, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 276
    .line 277
    .line 278
    goto :goto_4

    .line 279
    :cond_c
    invoke-virtual {v1, p2, p1, v8}, Lb/p;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V

    .line 280
    .line 281
    .line 282
    :goto_4
    return-void
.end method
