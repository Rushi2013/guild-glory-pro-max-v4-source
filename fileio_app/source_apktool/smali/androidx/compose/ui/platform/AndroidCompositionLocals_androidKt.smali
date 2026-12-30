.class public final Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LG/z;

.field public static final b:LG/T0;

.field public static final c:LG/T0;

.field public static final d:LG/T0;

.field public static final e:LG/T0;

.field public static final f:LG/T0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, Lr0/S;->f:Lr0/S;

    .line 2
    .line 3
    sget-object v1, LG/W;->i:LG/W;

    .line 4
    .line 5
    new-instance v2, LG/z;

    .line 6
    .line 7
    invoke-direct {v2, v1, v0}, LG/z;-><init>(LG/M0;Lkotlin/jvm/functions/Function0;)V

    .line 8
    .line 9
    .line 10
    sput-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LG/z;

    .line 11
    .line 12
    sget-object v0, Lr0/S;->g:Lr0/S;

    .line 13
    .line 14
    new-instance v1, LG/T0;

    .line 15
    .line 16
    invoke-direct {v1, v0}, LG/p0;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LG/T0;

    .line 20
    .line 21
    sget-object v0, Lr0/S;->h:Lr0/S;

    .line 22
    .line 23
    new-instance v1, LG/T0;

    .line 24
    .line 25
    invoke-direct {v1, v0}, LG/p0;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 26
    .line 27
    .line 28
    sput-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:LG/T0;

    .line 29
    .line 30
    sget-object v0, Lr0/S;->i:Lr0/S;

    .line 31
    .line 32
    new-instance v1, LG/T0;

    .line 33
    .line 34
    invoke-direct {v1, v0}, LG/p0;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 35
    .line 36
    .line 37
    sput-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->d:LG/T0;

    .line 38
    .line 39
    sget-object v0, Lr0/S;->j:Lr0/S;

    .line 40
    .line 41
    new-instance v1, LG/T0;

    .line 42
    .line 43
    invoke-direct {v1, v0}, LG/p0;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 44
    .line 45
    .line 46
    sput-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->e:LG/T0;

    .line 47
    .line 48
    sget-object v0, Lr0/S;->k:Lr0/S;

    .line 49
    .line 50
    new-instance v1, LG/T0;

    .line 51
    .line 52
    invoke-direct {v1, v0}, LG/p0;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 53
    .line 54
    .line 55
    sput-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:LG/T0;

    .line 56
    .line 57
    return-void
.end method

.method public static final a(Lr0/w;LO/o;LG/p;I)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    const/4 v5, 0x1

    .line 10
    const v8, 0x5342453c

    .line 11
    .line 12
    .line 13
    invoke-virtual {v2, v8}, LG/p;->W(I)LG/p;

    .line 14
    .line 15
    .line 16
    and-int/lit8 v8, v3, 0x6

    .line 17
    .line 18
    if-nez v8, :cond_1

    .line 19
    .line 20
    invoke-virtual {v2, v0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v8

    .line 24
    if-eqz v8, :cond_0

    .line 25
    .line 26
    const/4 v8, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v8, 0x2

    .line 29
    :goto_0
    or-int/2addr v8, v3

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v8, v3

    .line 32
    :goto_1
    and-int/lit8 v9, v3, 0x30

    .line 33
    .line 34
    if-nez v9, :cond_3

    .line 35
    .line 36
    invoke-virtual {v2, v1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v9

    .line 40
    if-eqz v9, :cond_2

    .line 41
    .line 42
    const/16 v9, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v9, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v8, v9

    .line 48
    :cond_3
    and-int/lit8 v8, v8, 0x13

    .line 49
    .line 50
    const/16 v9, 0x12

    .line 51
    .line 52
    if-ne v8, v9, :cond_5

    .line 53
    .line 54
    invoke-virtual/range {p2 .. p2}, LG/p;->B()Z

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    if-nez v8, :cond_4

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_4
    invoke-virtual/range {p2 .. p2}, LG/p;->P()V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_7

    .line 65
    .line 66
    :cond_5
    :goto_3
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object v8

    .line 70
    invoke-virtual/range {p2 .. p2}, LG/p;->K()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v9

    .line 74
    sget-object v10, LG/l;->a:LG/W;

    .line 75
    .line 76
    if-ne v9, v10, :cond_6

    .line 77
    .line 78
    new-instance v9, Landroid/content/res/Configuration;

    .line 79
    .line 80
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 81
    .line 82
    .line 83
    move-result-object v11

    .line 84
    invoke-virtual {v11}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 85
    .line 86
    .line 87
    move-result-object v11

    .line 88
    invoke-direct {v9, v11}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    .line 89
    .line 90
    .line 91
    sget-object v11, LG/W;->i:LG/W;

    .line 92
    .line 93
    invoke-static {v9, v11}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 94
    .line 95
    .line 96
    move-result-object v9

    .line 97
    invoke-virtual {v2, v9}, LG/p;->e0(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    :cond_6
    check-cast v9, LG/c0;

    .line 101
    .line 102
    invoke-virtual/range {p2 .. p2}, LG/p;->K()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v11

    .line 106
    if-ne v11, v10, :cond_7

    .line 107
    .line 108
    new-instance v11, Lp/n0;

    .line 109
    .line 110
    invoke-direct {v11, v9, v5}, Lp/n0;-><init>(LG/c0;I)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v2, v11}, LG/p;->e0(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    :cond_7
    check-cast v11, Lkotlin/jvm/functions/Function1;

    .line 117
    .line 118
    invoke-virtual {v0, v11}, Lr0/w;->setConfigurationChangeObserver(Lkotlin/jvm/functions/Function1;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual/range {p2 .. p2}, LG/p;->K()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v11

    .line 125
    if-ne v11, v10, :cond_8

    .line 126
    .line 127
    new-instance v11, Lr0/d0;

    .line 128
    .line 129
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, v11}, LG/p;->e0(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :cond_8
    check-cast v11, Lr0/d0;

    .line 136
    .line 137
    invoke-virtual/range {p0 .. p0}, Lr0/w;->getViewTreeOwners()Lr0/l;

    .line 138
    .line 139
    .line 140
    move-result-object v12

    .line 141
    if-eqz v12, :cond_1b

    .line 142
    .line 143
    invoke-virtual/range {p2 .. p2}, LG/p;->K()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v13

    .line 147
    iget-object v14, v12, Lr0/l;->b:Lk1/g;

    .line 148
    .line 149
    if-ne v13, v10, :cond_d

    .line 150
    .line 151
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 152
    .line 153
    .line 154
    move-result-object v13

    .line 155
    const-string v15, "null cannot be cast to non-null type android.view.View"

    .line 156
    .line 157
    invoke-static {v13, v15}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    check-cast v13, Landroid/view/View;

    .line 161
    .line 162
    const v15, 0x7f05002a

    .line 163
    .line 164
    .line 165
    invoke-virtual {v13, v15}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v15

    .line 169
    instance-of v5, v15, Ljava/lang/String;

    .line 170
    .line 171
    const/16 v16, 0x0

    .line 172
    .line 173
    if-eqz v5, :cond_9

    .line 174
    .line 175
    check-cast v15, Ljava/lang/String;

    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_9
    move-object/from16 v15, v16

    .line 179
    .line 180
    :goto_4
    if-nez v15, :cond_a

    .line 181
    .line 182
    invoke-virtual {v13}, Landroid/view/View;->getId()I

    .line 183
    .line 184
    .line 185
    move-result v5

    .line 186
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v15

    .line 190
    :cond_a
    new-instance v5, Ljava/lang/StringBuilder;

    .line 191
    .line 192
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 193
    .line 194
    .line 195
    const-class v13, LP/k;

    .line 196
    .line 197
    invoke-virtual {v13}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v13

    .line 201
    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    const/16 v13, 0x3a

    .line 205
    .line 206
    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v5, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    invoke-interface {v14}, Lk1/g;->getSavedStateRegistry()Lk1/e;

    .line 217
    .line 218
    .line 219
    move-result-object v13

    .line 220
    invoke-virtual {v13, v5}, Lk1/e;->a(Ljava/lang/String;)Landroid/os/Bundle;

    .line 221
    .line 222
    .line 223
    move-result-object v15

    .line 224
    if-eqz v15, :cond_b

    .line 225
    .line 226
    new-instance v7, Ljava/util/LinkedHashMap;

    .line 227
    .line 228
    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v15}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 232
    .line 233
    .line 234
    move-result-object v16

    .line 235
    check-cast v16, Ljava/lang/Iterable;

    .line 236
    .line 237
    invoke-interface/range {v16 .. v16}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 238
    .line 239
    .line 240
    move-result-object v16

    .line 241
    :goto_5
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 242
    .line 243
    .line 244
    move-result v17

    .line 245
    if-eqz v17, :cond_c

    .line 246
    .line 247
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v17

    .line 251
    move-object/from16 v4, v17

    .line 252
    .line 253
    check-cast v4, Ljava/lang/String;

    .line 254
    .line 255
    invoke-virtual {v15, v4}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 256
    .line 257
    .line 258
    move-result-object v6

    .line 259
    move-object/from16 v19, v15

    .line 260
    .line 261
    const-string v15, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }"

    .line 262
    .line 263
    invoke-static {v6, v15}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    invoke-interface {v7, v4, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-object/from16 v15, v19

    .line 270
    .line 271
    goto :goto_5

    .line 272
    :cond_b
    move-object/from16 v7, v16

    .line 273
    .line 274
    :cond_c
    sget-object v4, Lr0/n;->j:Lr0/n;

    .line 275
    .line 276
    sget-object v6, LP/m;->a:LG/T0;

    .line 277
    .line 278
    new-instance v6, LP/l;

    .line 279
    .line 280
    invoke-direct {v6, v7, v4}, LP/l;-><init>(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V

    .line 281
    .line 282
    .line 283
    :try_start_0
    new-instance v4, Landroidx/lifecycle/F;

    .line 284
    .line 285
    const/4 v7, 0x2

    .line 286
    invoke-direct {v4, v7, v6}, Landroidx/lifecycle/F;-><init>(ILjava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v13, v5, v4}, Lk1/e;->c(Ljava/lang/String;Lk1/d;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 290
    .line 291
    .line 292
    const/4 v4, 0x1

    .line 293
    goto :goto_6

    .line 294
    :catch_0
    const/4 v4, 0x0

    .line 295
    :goto_6
    new-instance v7, Lr0/p0;

    .line 296
    .line 297
    new-instance v15, Lr0/q0;

    .line 298
    .line 299
    invoke-direct {v15, v4, v13, v5}, Lr0/q0;-><init>(ZLk1/e;Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    invoke-direct {v7, v6, v15}, Lr0/p0;-><init>(LP/l;Lr0/q0;)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v2, v7}, LG/p;->e0(Ljava/lang/Object;)V

    .line 306
    .line 307
    .line 308
    move-object v13, v7

    .line 309
    :cond_d
    check-cast v13, Lr0/p0;

    .line 310
    .line 311
    sget-object v4, Lr1/m;->a:Lr1/m;

    .line 312
    .line 313
    invoke-virtual {v2, v13}, LG/p;->h(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v5

    .line 317
    invoke-virtual/range {p2 .. p2}, LG/p;->K()Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v6

    .line 321
    if-nez v5, :cond_e

    .line 322
    .line 323
    if-ne v6, v10, :cond_f

    .line 324
    .line 325
    :cond_e
    new-instance v6, LA/h0;

    .line 326
    .line 327
    const/16 v5, 0x1b

    .line 328
    .line 329
    invoke-direct {v6, v5, v13}, LA/h0;-><init>(ILjava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v2, v6}, LG/p;->e0(Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    :cond_f
    check-cast v6, Lkotlin/jvm/functions/Function1;

    .line 336
    .line 337
    invoke-static {v4, v6, v2}, LG/d;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LG/p;)V

    .line 338
    .line 339
    .line 340
    invoke-interface {v9}, LG/S0;->getValue()Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v4

    .line 344
    check-cast v4, Landroid/content/res/Configuration;

    .line 345
    .line 346
    invoke-virtual/range {p2 .. p2}, LG/p;->K()Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v5

    .line 350
    if-ne v5, v10, :cond_10

    .line 351
    .line 352
    new-instance v5, Lv0/a;

    .line 353
    .line 354
    invoke-direct {v5}, Lv0/a;-><init>()V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v2, v5}, LG/p;->e0(Ljava/lang/Object;)V

    .line 358
    .line 359
    .line 360
    :cond_10
    check-cast v5, Lv0/a;

    .line 361
    .line 362
    invoke-virtual/range {p2 .. p2}, LG/p;->K()Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v6

    .line 366
    if-ne v6, v10, :cond_12

    .line 367
    .line 368
    new-instance v6, Landroid/content/res/Configuration;

    .line 369
    .line 370
    invoke-direct {v6}, Landroid/content/res/Configuration;-><init>()V

    .line 371
    .line 372
    .line 373
    if-eqz v4, :cond_11

    .line 374
    .line 375
    invoke-virtual {v6, v4}, Landroid/content/res/Configuration;->setTo(Landroid/content/res/Configuration;)V

    .line 376
    .line 377
    .line 378
    :cond_11
    invoke-virtual {v2, v6}, LG/p;->e0(Ljava/lang/Object;)V

    .line 379
    .line 380
    .line 381
    :cond_12
    check-cast v6, Landroid/content/res/Configuration;

    .line 382
    .line 383
    invoke-virtual/range {p2 .. p2}, LG/p;->K()Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v4

    .line 387
    if-ne v4, v10, :cond_13

    .line 388
    .line 389
    new-instance v4, Lr0/T;

    .line 390
    .line 391
    invoke-direct {v4, v6, v5}, Lr0/T;-><init>(Landroid/content/res/Configuration;Lv0/a;)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v2, v4}, LG/p;->e0(Ljava/lang/Object;)V

    .line 395
    .line 396
    .line 397
    :cond_13
    check-cast v4, Lr0/T;

    .line 398
    .line 399
    invoke-virtual {v2, v8}, LG/p;->h(Ljava/lang/Object;)Z

    .line 400
    .line 401
    .line 402
    move-result v6

    .line 403
    invoke-virtual/range {p2 .. p2}, LG/p;->K()Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object v7

    .line 407
    if-nez v6, :cond_14

    .line 408
    .line 409
    if-ne v7, v10, :cond_15

    .line 410
    .line 411
    :cond_14
    new-instance v7, LA/y;

    .line 412
    .line 413
    const/16 v6, 0x1a

    .line 414
    .line 415
    invoke-direct {v7, v8, v6, v4}, LA/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {v2, v7}, LG/p;->e0(Ljava/lang/Object;)V

    .line 419
    .line 420
    .line 421
    :cond_15
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 422
    .line 423
    invoke-static {v5, v7, v2}, LG/d;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LG/p;)V

    .line 424
    .line 425
    .line 426
    invoke-virtual/range {p2 .. p2}, LG/p;->K()Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object v4

    .line 430
    if-ne v4, v10, :cond_16

    .line 431
    .line 432
    new-instance v4, Lv0/b;

    .line 433
    .line 434
    invoke-direct {v4}, Lv0/b;-><init>()V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v2, v4}, LG/p;->e0(Ljava/lang/Object;)V

    .line 438
    .line 439
    .line 440
    :cond_16
    check-cast v4, Lv0/b;

    .line 441
    .line 442
    invoke-virtual/range {p2 .. p2}, LG/p;->K()Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v6

    .line 446
    if-ne v6, v10, :cond_17

    .line 447
    .line 448
    new-instance v6, Lr0/U;

    .line 449
    .line 450
    invoke-direct {v6, v4}, Lr0/U;-><init>(Lv0/b;)V

    .line 451
    .line 452
    .line 453
    invoke-virtual {v2, v6}, LG/p;->e0(Ljava/lang/Object;)V

    .line 454
    .line 455
    .line 456
    :cond_17
    check-cast v6, Lr0/U;

    .line 457
    .line 458
    invoke-virtual {v2, v8}, LG/p;->h(Ljava/lang/Object;)Z

    .line 459
    .line 460
    .line 461
    move-result v7

    .line 462
    invoke-virtual/range {p2 .. p2}, LG/p;->K()Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v15

    .line 466
    if-nez v7, :cond_18

    .line 467
    .line 468
    if-ne v15, v10, :cond_19

    .line 469
    .line 470
    :cond_18
    new-instance v15, LA/y;

    .line 471
    .line 472
    const/16 v7, 0x1b

    .line 473
    .line 474
    invoke-direct {v15, v8, v7, v6}, LA/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 475
    .line 476
    .line 477
    invoke-virtual {v2, v15}, LG/p;->e0(Ljava/lang/Object;)V

    .line 478
    .line 479
    .line 480
    :cond_19
    check-cast v15, Lkotlin/jvm/functions/Function1;

    .line 481
    .line 482
    invoke-static {v4, v15, v2}, LG/d;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LG/p;)V

    .line 483
    .line 484
    .line 485
    sget-object v6, Lr0/m0;->t:LG/z;

    .line 486
    .line 487
    invoke-virtual {v2, v6}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    move-result-object v7

    .line 491
    check-cast v7, Ljava/lang/Boolean;

    .line 492
    .line 493
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 494
    .line 495
    .line 496
    move-result v7

    .line 497
    invoke-virtual/range {p0 .. p0}, Lr0/w;->getScrollCaptureInProgress$ui_release()Z

    .line 498
    .line 499
    .line 500
    move-result v10

    .line 501
    or-int/2addr v7, v10

    .line 502
    invoke-interface {v9}, LG/S0;->getValue()Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-result-object v9

    .line 506
    check-cast v9, Landroid/content/res/Configuration;

    .line 507
    .line 508
    sget-object v10, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LG/z;

    .line 509
    .line 510
    invoke-virtual {v10, v9}, LG/z;->a(Ljava/lang/Object;)LG/q0;

    .line 511
    .line 512
    .line 513
    move-result-object v17

    .line 514
    sget-object v9, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LG/T0;

    .line 515
    .line 516
    invoke-virtual {v9, v8}, LG/T0;->a(Ljava/lang/Object;)LG/q0;

    .line 517
    .line 518
    .line 519
    move-result-object v18

    .line 520
    sget-object v8, Lf1/b;->a:LG/p0;

    .line 521
    .line 522
    iget-object v9, v12, Lr0/l;->a:Landroidx/lifecycle/u;

    .line 523
    .line 524
    invoke-virtual {v8, v9}, LG/p0;->a(Ljava/lang/Object;)LG/q0;

    .line 525
    .line 526
    .line 527
    move-result-object v19

    .line 528
    sget-object v8, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->e:LG/T0;

    .line 529
    .line 530
    invoke-virtual {v8, v14}, LG/T0;->a(Ljava/lang/Object;)LG/q0;

    .line 531
    .line 532
    .line 533
    move-result-object v20

    .line 534
    sget-object v8, LP/m;->a:LG/T0;

    .line 535
    .line 536
    invoke-virtual {v8, v13}, LG/T0;->a(Ljava/lang/Object;)LG/q0;

    .line 537
    .line 538
    .line 539
    move-result-object v21

    .line 540
    invoke-virtual/range {p0 .. p0}, Lr0/w;->getView()Landroid/view/View;

    .line 541
    .line 542
    .line 543
    move-result-object v8

    .line 544
    sget-object v9, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:LG/T0;

    .line 545
    .line 546
    invoke-virtual {v9, v8}, LG/T0;->a(Ljava/lang/Object;)LG/q0;

    .line 547
    .line 548
    .line 549
    move-result-object v22

    .line 550
    sget-object v8, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:LG/T0;

    .line 551
    .line 552
    invoke-virtual {v8, v5}, LG/T0;->a(Ljava/lang/Object;)LG/q0;

    .line 553
    .line 554
    .line 555
    move-result-object v23

    .line 556
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->d:LG/T0;

    .line 557
    .line 558
    invoke-virtual {v5, v4}, LG/T0;->a(Ljava/lang/Object;)LG/q0;

    .line 559
    .line 560
    .line 561
    move-result-object v24

    .line 562
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 563
    .line 564
    .line 565
    move-result-object v4

    .line 566
    invoke-virtual {v6, v4}, LG/z;->a(Ljava/lang/Object;)LG/q0;

    .line 567
    .line 568
    .line 569
    move-result-object v25

    .line 570
    filled-new-array/range {v17 .. v25}, [LG/q0;

    .line 571
    .line 572
    .line 573
    move-result-object v4

    .line 574
    new-instance v5, LD/W;

    .line 575
    .line 576
    const/4 v6, 0x4

    .line 577
    invoke-direct {v5, v0, v11, v1, v6}, LD/W;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 578
    .line 579
    .line 580
    const v6, 0x57b729fc

    .line 581
    .line 582
    .line 583
    invoke-static {v6, v5, v2}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 584
    .line 585
    .line 586
    move-result-object v5

    .line 587
    const/16 v6, 0x38

    .line 588
    .line 589
    invoke-static {v4, v5, v2, v6}, LG/d;->b([LG/q0;LO/o;LG/p;I)V

    .line 590
    .line 591
    .line 592
    :goto_7
    invoke-virtual/range {p2 .. p2}, LG/p;->t()LG/s0;

    .line 593
    .line 594
    .line 595
    move-result-object v2

    .line 596
    if-eqz v2, :cond_1a

    .line 597
    .line 598
    new-instance v4, LD/A0;

    .line 599
    .line 600
    const/16 v5, 0x8

    .line 601
    .line 602
    invoke-direct {v4, v3, v5, v0, v1}, LD/A0;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 603
    .line 604
    .line 605
    iput-object v4, v2, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 606
    .line 607
    :cond_1a
    return-void

    .line 608
    :cond_1b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 609
    .line 610
    const-string v1, "Called when the ViewTreeOwnersAvailability is not yet in Available state"

    .line 611
    .line 612
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 613
    .line 614
    .line 615
    throw v0
.end method

.method public static final b(Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "CompositionLocal "

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string p0, " not present"

    .line 14
    .line 15
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public static final getLocalLifecycleOwner()LG/p0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LG/p0;"
        }
    .end annotation

    .line 1
    sget-object v0, Lf1/b;->a:LG/p0;

    .line 2
    .line 3
    return-object v0
.end method
