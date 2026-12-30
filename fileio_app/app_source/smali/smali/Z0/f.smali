.class public LZ0/f;
.super Landroid/view/accessibility/AccessibilityNodeProvider;
.source "SourceFile"


# instance fields
.field public final a:Ly/s;


# direct methods
.method public constructor <init>(Ly/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/view/accessibility/AccessibilityNodeProvider;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ0/f;->a:Ly/s;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final createAccessibilityNodeInfo(I)Landroid/view/accessibility/AccessibilityNodeInfo;
    .locals 1

    .line 1
    iget-object v0, p0, LZ0/f;->a:Ly/s;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ly/s;->r(I)LZ0/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    iget-object p1, p1, LZ0/e;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 12
    .line 13
    return-object p1
.end method

.method public final findAccessibilityNodeInfosByText(Ljava/lang/String;I)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p1, p0, LZ0/f;->a:Ly/s;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1
.end method

.method public final findFocus(I)Landroid/view/accessibility/AccessibilityNodeInfo;
    .locals 1

    .line 1
    iget-object p1, p0, LZ0/f;->a:Ly/s;

    .line 2
    .line 3
    iget-object v0, p1, Ly/s;->f:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lr0/I;

    .line 6
    .line 7
    iget v0, v0, Lr0/I;->n:I

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ly/s;->r(I)LZ0/e;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return-object p1

    .line 17
    :cond_0
    iget-object p1, p1, LZ0/e;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 18
    .line 19
    return-object p1
.end method

.method public final performAction(IILandroid/os/Bundle;)Z
    .locals 18

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p0

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    iget-object v4, v2, LZ0/f;->a:Ly/s;

    .line 10
    .line 11
    iget-object v4, v4, Ly/s;->f:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v4, Lr0/I;

    .line 14
    .line 15
    invoke-virtual {v4}, Lr0/I;->l()Lj/r;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    invoke-virtual {v5, v0}, Lj/r;->e(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    check-cast v5, Lr0/R0;

    .line 24
    .line 25
    const/4 v6, 0x0

    .line 26
    if-eqz v5, :cond_0

    .line 27
    .line 28
    iget-object v5, v5, Lr0/R0;->a:Lx0/m;

    .line 29
    .line 30
    if-nez v5, :cond_1

    .line 31
    .line 32
    :cond_0
    move v9, v6

    .line 33
    goto/16 :goto_45

    .line 34
    .line 35
    :cond_1
    const/high16 v7, 0x10000

    .line 36
    .line 37
    const/4 v15, 0x1

    .line 38
    const/4 v9, 0x0

    .line 39
    const/16 v10, 0x40

    .line 40
    .line 41
    const/high16 v11, -0x80000000

    .line 42
    .line 43
    iget-object v12, v4, Lr0/I;->d:Lr0/w;

    .line 44
    .line 45
    if-eq v1, v10, :cond_84

    .line 46
    .line 47
    const/16 v10, 0x80

    .line 48
    .line 49
    if-eq v1, v10, :cond_83

    .line 50
    .line 51
    iget-object v7, v5, Lx0/m;->d:Lx0/i;

    .line 52
    .line 53
    const/4 v11, 0x2

    .line 54
    const/16 v13, 0x200

    .line 55
    .line 56
    const/16 v14, 0x100

    .line 57
    .line 58
    iget v10, v5, Lx0/m;->g:I

    .line 59
    .line 60
    iget-object v8, v7, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 61
    .line 62
    if-eq v1, v14, :cond_63

    .line 63
    .line 64
    if-eq v1, v13, :cond_63

    .line 65
    .line 66
    const/16 v7, 0x4000

    .line 67
    .line 68
    if-eq v1, v7, :cond_61

    .line 69
    .line 70
    const/high16 v7, 0x20000

    .line 71
    .line 72
    if-eq v1, v7, :cond_5d

    .line 73
    .line 74
    invoke-static {v5}, Lr0/Q;->a(Lx0/m;)Z

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    if-nez v7, :cond_2

    .line 79
    .line 80
    goto/16 :goto_46

    .line 81
    .line 82
    :cond_2
    if-eq v1, v15, :cond_5b

    .line 83
    .line 84
    if-eq v1, v11, :cond_59

    .line 85
    .line 86
    const/4 v7, 0x0

    .line 87
    sparse-switch v1, :sswitch_data_0

    .line 88
    .line 89
    .line 90
    packed-switch v1, :pswitch_data_0

    .line 91
    .line 92
    .line 93
    packed-switch v1, :pswitch_data_1

    .line 94
    .line 95
    .line 96
    iget-object v3, v4, Lr0/I;->s:Lj/I;

    .line 97
    .line 98
    invoke-virtual {v3, v0}, Lj/I;->b(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Lj/I;

    .line 103
    .line 104
    if-eqz v0, :cond_87

    .line 105
    .line 106
    invoke-virtual {v0, v1}, Lj/I;->b(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Ljava/lang/CharSequence;

    .line 111
    .line 112
    if-nez v0, :cond_3

    .line 113
    .line 114
    goto/16 :goto_46

    .line 115
    .line 116
    :cond_3
    sget-object v0, Lx0/h;->v:Lx0/s;

    .line 117
    .line 118
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    if-nez v0, :cond_4

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_4
    move-object v9, v0

    .line 126
    :goto_0
    check-cast v9, Ljava/util/List;

    .line 127
    .line 128
    if-nez v9, :cond_5

    .line 129
    .line 130
    goto/16 :goto_46

    .line 131
    .line 132
    :cond_5
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-gtz v0, :cond_6

    .line 137
    .line 138
    goto/16 :goto_46

    .line 139
    .line 140
    :cond_6
    invoke-interface {v9, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    new-instance v0, Ljava/lang/ClassCastException;

    .line 148
    .line 149
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 150
    .line 151
    .line 152
    throw v0

    .line 153
    :pswitch_0
    sget-object v0, Lx0/h;->z:Lx0/s;

    .line 154
    .line 155
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    if-nez v0, :cond_7

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_7
    move-object v9, v0

    .line 163
    :goto_1
    check-cast v9, Lx0/a;

    .line 164
    .line 165
    if-eqz v9, :cond_87

    .line 166
    .line 167
    iget-object v0, v9, Lx0/a;->b:Lr1/c;

    .line 168
    .line 169
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 170
    .line 171
    if-eqz v0, :cond_87

    .line 172
    .line 173
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    check-cast v0, Ljava/lang/Boolean;

    .line 178
    .line 179
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 180
    .line 181
    .line 182
    move-result v6

    .line 183
    goto/16 :goto_46

    .line 184
    .line 185
    :pswitch_1
    sget-object v0, Lx0/h;->x:Lx0/s;

    .line 186
    .line 187
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    if-nez v0, :cond_8

    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_8
    move-object v9, v0

    .line 195
    :goto_2
    check-cast v9, Lx0/a;

    .line 196
    .line 197
    if-eqz v9, :cond_87

    .line 198
    .line 199
    iget-object v0, v9, Lx0/a;->b:Lr1/c;

    .line 200
    .line 201
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 202
    .line 203
    if-eqz v0, :cond_87

    .line 204
    .line 205
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    check-cast v0, Ljava/lang/Boolean;

    .line 210
    .line 211
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 212
    .line 213
    .line 214
    move-result v6

    .line 215
    goto/16 :goto_46

    .line 216
    .line 217
    :pswitch_2
    sget-object v0, Lx0/h;->y:Lx0/s;

    .line 218
    .line 219
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    if-nez v0, :cond_9

    .line 224
    .line 225
    goto :goto_3

    .line 226
    :cond_9
    move-object v9, v0

    .line 227
    :goto_3
    check-cast v9, Lx0/a;

    .line 228
    .line 229
    if-eqz v9, :cond_87

    .line 230
    .line 231
    iget-object v0, v9, Lx0/a;->b:Lr1/c;

    .line 232
    .line 233
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 234
    .line 235
    if-eqz v0, :cond_87

    .line 236
    .line 237
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    check-cast v0, Ljava/lang/Boolean;

    .line 242
    .line 243
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 244
    .line 245
    .line 246
    move-result v6

    .line 247
    goto/16 :goto_46

    .line 248
    .line 249
    :pswitch_3
    sget-object v0, Lx0/h;->w:Lx0/s;

    .line 250
    .line 251
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    if-nez v0, :cond_a

    .line 256
    .line 257
    goto :goto_4

    .line 258
    :cond_a
    move-object v9, v0

    .line 259
    :goto_4
    check-cast v9, Lx0/a;

    .line 260
    .line 261
    if-eqz v9, :cond_87

    .line 262
    .line 263
    iget-object v0, v9, Lx0/a;->b:Lr1/c;

    .line 264
    .line 265
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 266
    .line 267
    if-eqz v0, :cond_87

    .line 268
    .line 269
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    check-cast v0, Ljava/lang/Boolean;

    .line 274
    .line 275
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 276
    .line 277
    .line 278
    move-result v6

    .line 279
    goto/16 :goto_46

    .line 280
    .line 281
    :sswitch_0
    sget-object v0, Lx0/h;->n:Lx0/s;

    .line 282
    .line 283
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    if-nez v0, :cond_b

    .line 288
    .line 289
    goto :goto_5

    .line 290
    :cond_b
    move-object v9, v0

    .line 291
    :goto_5
    check-cast v9, Lx0/a;

    .line 292
    .line 293
    if-eqz v9, :cond_87

    .line 294
    .line 295
    iget-object v0, v9, Lx0/a;->b:Lr1/c;

    .line 296
    .line 297
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 298
    .line 299
    if-eqz v0, :cond_87

    .line 300
    .line 301
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    check-cast v0, Ljava/lang/Boolean;

    .line 306
    .line 307
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 308
    .line 309
    .line 310
    move-result v6

    .line 311
    goto/16 :goto_46

    .line 312
    .line 313
    :sswitch_1
    if-eqz v3, :cond_87

    .line 314
    .line 315
    const-string v0, "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"

    .line 316
    .line 317
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 318
    .line 319
    .line 320
    move-result v1

    .line 321
    if-nez v1, :cond_c

    .line 322
    .line 323
    goto/16 :goto_46

    .line 324
    .line 325
    :cond_c
    sget-object v1, Lx0/h;->g:Lx0/s;

    .line 326
    .line 327
    invoke-virtual {v8, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v1

    .line 331
    if-nez v1, :cond_d

    .line 332
    .line 333
    goto :goto_6

    .line 334
    :cond_d
    move-object v9, v1

    .line 335
    :goto_6
    check-cast v9, Lx0/a;

    .line 336
    .line 337
    if-eqz v9, :cond_87

    .line 338
    .line 339
    iget-object v1, v9, Lx0/a;->b:Lr1/c;

    .line 340
    .line 341
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 342
    .line 343
    if-eqz v1, :cond_87

    .line 344
    .line 345
    invoke-virtual {v3, v0}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 346
    .line 347
    .line 348
    move-result v0

    .line 349
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    check-cast v0, Ljava/lang/Boolean;

    .line 358
    .line 359
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 360
    .line 361
    .line 362
    move-result v6

    .line 363
    goto/16 :goto_46

    .line 364
    .line 365
    :sswitch_2
    invoke-virtual {v5}, Lx0/m;->j()Lx0/m;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    if-eqz v0, :cond_f

    .line 370
    .line 371
    iget-object v1, v0, Lx0/m;->d:Lx0/i;

    .line 372
    .line 373
    sget-object v3, Lx0/h;->d:Lx0/s;

    .line 374
    .line 375
    iget-object v1, v1, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 376
    .line 377
    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-result-object v1

    .line 381
    if-nez v1, :cond_e

    .line 382
    .line 383
    move-object v1, v9

    .line 384
    :cond_e
    check-cast v1, Lx0/a;

    .line 385
    .line 386
    goto :goto_7

    .line 387
    :cond_f
    move-object v1, v9

    .line 388
    :goto_7
    if-eqz v0, :cond_12

    .line 389
    .line 390
    if-eqz v1, :cond_10

    .line 391
    .line 392
    goto :goto_8

    .line 393
    :cond_10
    invoke-virtual {v0}, Lx0/m;->j()Lx0/m;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    if-eqz v0, :cond_f

    .line 398
    .line 399
    iget-object v1, v0, Lx0/m;->d:Lx0/i;

    .line 400
    .line 401
    sget-object v3, Lx0/h;->d:Lx0/s;

    .line 402
    .line 403
    iget-object v1, v1, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 404
    .line 405
    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object v1

    .line 409
    if-nez v1, :cond_11

    .line 410
    .line 411
    move-object v1, v9

    .line 412
    :cond_11
    check-cast v1, Lx0/a;

    .line 413
    .line 414
    goto :goto_7

    .line 415
    :cond_12
    :goto_8
    if-nez v0, :cond_13

    .line 416
    .line 417
    goto/16 :goto_46

    .line 418
    .line 419
    :cond_13
    iget-object v3, v0, Lx0/m;->c:Lq0/D;

    .line 420
    .line 421
    iget-object v4, v3, Lq0/D;->y:LG/t;

    .line 422
    .line 423
    iget-object v4, v4, LG/t;->c:Ljava/lang/Object;

    .line 424
    .line 425
    check-cast v4, Lq0/t;

    .line 426
    .line 427
    invoke-static {v4}, Lo0/S;->d(Lo0/p;)LY/e;

    .line 428
    .line 429
    .line 430
    move-result-object v4

    .line 431
    iget-object v3, v3, Lq0/D;->y:LG/t;

    .line 432
    .line 433
    iget-object v3, v3, LG/t;->c:Ljava/lang/Object;

    .line 434
    .line 435
    check-cast v3, Lq0/t;

    .line 436
    .line 437
    invoke-virtual {v3}, Lq0/Z;->x()Lo0/p;

    .line 438
    .line 439
    .line 440
    move-result-object v3

    .line 441
    const-wide/16 v10, 0x0

    .line 442
    .line 443
    if-eqz v3, :cond_14

    .line 444
    .line 445
    check-cast v3, Lq0/Z;

    .line 446
    .line 447
    invoke-virtual {v3, v10, v11}, Lq0/Z;->M(J)J

    .line 448
    .line 449
    .line 450
    move-result-wide v12

    .line 451
    goto :goto_9

    .line 452
    :cond_14
    move-wide v12, v10

    .line 453
    :goto_9
    invoke-virtual {v4, v12, v13}, LY/e;->h(J)LY/e;

    .line 454
    .line 455
    .line 456
    move-result-object v3

    .line 457
    invoke-virtual {v5}, Lx0/m;->c()Lq0/Z;

    .line 458
    .line 459
    .line 460
    move-result-object v4

    .line 461
    if-eqz v4, :cond_16

    .line 462
    .line 463
    invoke-virtual {v4}, Lq0/Z;->I0()LS/p;

    .line 464
    .line 465
    .line 466
    move-result-object v8

    .line 467
    iget-boolean v8, v8, LS/p;->p:Z

    .line 468
    .line 469
    if-eqz v8, :cond_15

    .line 470
    .line 471
    goto :goto_a

    .line 472
    :cond_15
    move-object v4, v9

    .line 473
    :goto_a
    if-eqz v4, :cond_16

    .line 474
    .line 475
    invoke-virtual {v4, v10, v11}, Lq0/Z;->M(J)J

    .line 476
    .line 477
    .line 478
    move-result-wide v12

    .line 479
    goto :goto_b

    .line 480
    :cond_16
    move-wide v12, v10

    .line 481
    :goto_b
    invoke-virtual {v5}, Lx0/m;->c()Lq0/Z;

    .line 482
    .line 483
    .line 484
    move-result-object v4

    .line 485
    if-eqz v4, :cond_17

    .line 486
    .line 487
    iget-wide v10, v4, Lo0/M;->f:J

    .line 488
    .line 489
    :cond_17
    invoke-static {v10, v11}, Li0/c;->I(J)J

    .line 490
    .line 491
    .line 492
    move-result-wide v10

    .line 493
    invoke-static {v12, v13, v10, v11}, LY/f;->d(JJ)LY/e;

    .line 494
    .line 495
    .line 496
    move-result-object v4

    .line 497
    sget-object v8, Lx0/p;->o:Lx0/s;

    .line 498
    .line 499
    iget-object v0, v0, Lx0/m;->d:Lx0/i;

    .line 500
    .line 501
    iget-object v0, v0, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 502
    .line 503
    invoke-virtual {v0, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v8

    .line 507
    if-nez v8, :cond_18

    .line 508
    .line 509
    move-object v8, v9

    .line 510
    :cond_18
    check-cast v8, Lx0/g;

    .line 511
    .line 512
    sget-object v10, Lx0/p;->p:Lx0/s;

    .line 513
    .line 514
    invoke-virtual {v0, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object v0

    .line 518
    if-nez v0, :cond_19

    .line 519
    .line 520
    goto :goto_c

    .line 521
    :cond_19
    move-object v9, v0

    .line 522
    :goto_c
    check-cast v9, Lx0/g;

    .line 523
    .line 524
    iget v0, v4, LY/e;->a:F

    .line 525
    .line 526
    iget v10, v3, LY/e;->a:F

    .line 527
    .line 528
    sub-float/2addr v0, v10

    .line 529
    iget v10, v4, LY/e;->c:F

    .line 530
    .line 531
    iget v11, v3, LY/e;->c:F

    .line 532
    .line 533
    sub-float/2addr v10, v11

    .line 534
    invoke-static {v0}, Ljava/lang/Math;->signum(F)F

    .line 535
    .line 536
    .line 537
    move-result v11

    .line 538
    invoke-static {v10}, Ljava/lang/Math;->signum(F)F

    .line 539
    .line 540
    .line 541
    move-result v12

    .line 542
    cmpg-float v11, v11, v12

    .line 543
    .line 544
    if-nez v11, :cond_1b

    .line 545
    .line 546
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 547
    .line 548
    .line 549
    move-result v11

    .line 550
    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    .line 551
    .line 552
    .line 553
    move-result v12

    .line 554
    cmpg-float v11, v11, v12

    .line 555
    .line 556
    if-gez v11, :cond_1a

    .line 557
    .line 558
    goto :goto_d

    .line 559
    :cond_1a
    move v0, v10

    .line 560
    goto :goto_d

    .line 561
    :cond_1b
    move v0, v7

    .line 562
    :goto_d
    if-eqz v8, :cond_1c

    .line 563
    .line 564
    iget-boolean v8, v8, Lx0/g;->c:Z

    .line 565
    .line 566
    if-ne v8, v15, :cond_1c

    .line 567
    .line 568
    neg-float v0, v0

    .line 569
    :cond_1c
    invoke-static {v5}, Lr0/Q;->b(Lx0/m;)Z

    .line 570
    .line 571
    .line 572
    move-result v5

    .line 573
    if-eqz v5, :cond_1d

    .line 574
    .line 575
    neg-float v0, v0

    .line 576
    :cond_1d
    iget v5, v4, LY/e;->b:F

    .line 577
    .line 578
    iget v8, v3, LY/e;->b:F

    .line 579
    .line 580
    sub-float/2addr v5, v8

    .line 581
    iget v4, v4, LY/e;->d:F

    .line 582
    .line 583
    iget v3, v3, LY/e;->d:F

    .line 584
    .line 585
    sub-float/2addr v4, v3

    .line 586
    invoke-static {v5}, Ljava/lang/Math;->signum(F)F

    .line 587
    .line 588
    .line 589
    move-result v3

    .line 590
    invoke-static {v4}, Ljava/lang/Math;->signum(F)F

    .line 591
    .line 592
    .line 593
    move-result v8

    .line 594
    cmpg-float v3, v3, v8

    .line 595
    .line 596
    if-nez v3, :cond_1f

    .line 597
    .line 598
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 599
    .line 600
    .line 601
    move-result v3

    .line 602
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 603
    .line 604
    .line 605
    move-result v7

    .line 606
    cmpg-float v3, v3, v7

    .line 607
    .line 608
    if-gez v3, :cond_1e

    .line 609
    .line 610
    move v7, v5

    .line 611
    goto :goto_e

    .line 612
    :cond_1e
    move v7, v4

    .line 613
    :cond_1f
    :goto_e
    if-eqz v9, :cond_20

    .line 614
    .line 615
    iget-boolean v3, v9, Lx0/g;->c:Z

    .line 616
    .line 617
    if-ne v3, v15, :cond_20

    .line 618
    .line 619
    neg-float v7, v7

    .line 620
    :cond_20
    if-eqz v1, :cond_87

    .line 621
    .line 622
    iget-object v1, v1, Lx0/a;->b:Lr1/c;

    .line 623
    .line 624
    check-cast v1, Lkotlin/jvm/functions/Function2;

    .line 625
    .line 626
    if-eqz v1, :cond_87

    .line 627
    .line 628
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 629
    .line 630
    .line 631
    move-result-object v0

    .line 632
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 633
    .line 634
    .line 635
    move-result-object v3

    .line 636
    invoke-interface {v1, v0, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 637
    .line 638
    .line 639
    move-result-object v0

    .line 640
    check-cast v0, Ljava/lang/Boolean;

    .line 641
    .line 642
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 643
    .line 644
    .line 645
    move-result v6

    .line 646
    goto/16 :goto_46

    .line 647
    .line 648
    :sswitch_3
    if-eqz v3, :cond_21

    .line 649
    .line 650
    const-string v0, "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE"

    .line 651
    .line 652
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 653
    .line 654
    .line 655
    move-result-object v0

    .line 656
    goto :goto_f

    .line 657
    :cond_21
    move-object v0, v9

    .line 658
    :goto_f
    sget-object v1, Lx0/h;->i:Lx0/s;

    .line 659
    .line 660
    invoke-virtual {v8, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 661
    .line 662
    .line 663
    move-result-object v1

    .line 664
    if-nez v1, :cond_22

    .line 665
    .line 666
    move-object v1, v9

    .line 667
    :cond_22
    check-cast v1, Lx0/a;

    .line 668
    .line 669
    if-eqz v1, :cond_87

    .line 670
    .line 671
    iget-object v1, v1, Lx0/a;->b:Lr1/c;

    .line 672
    .line 673
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 674
    .line 675
    if-eqz v1, :cond_87

    .line 676
    .line 677
    new-instance v3, Lz0/f;

    .line 678
    .line 679
    if-nez v0, :cond_23

    .line 680
    .line 681
    const-string v0, ""

    .line 682
    .line 683
    :cond_23
    const/4 v4, 0x6

    .line 684
    invoke-direct {v3, v0, v9, v4}, Lz0/f;-><init>(Ljava/lang/String;Ljava/util/ArrayList;I)V

    .line 685
    .line 686
    .line 687
    invoke-interface {v1, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 688
    .line 689
    .line 690
    move-result-object v0

    .line 691
    check-cast v0, Ljava/lang/Boolean;

    .line 692
    .line 693
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 694
    .line 695
    .line 696
    move-result v6

    .line 697
    goto/16 :goto_46

    .line 698
    .line 699
    :sswitch_4
    sget-object v0, Lx0/h;->t:Lx0/s;

    .line 700
    .line 701
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 702
    .line 703
    .line 704
    move-result-object v0

    .line 705
    if-nez v0, :cond_24

    .line 706
    .line 707
    goto :goto_10

    .line 708
    :cond_24
    move-object v9, v0

    .line 709
    :goto_10
    check-cast v9, Lx0/a;

    .line 710
    .line 711
    if-eqz v9, :cond_87

    .line 712
    .line 713
    iget-object v0, v9, Lx0/a;->b:Lr1/c;

    .line 714
    .line 715
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 716
    .line 717
    if-eqz v0, :cond_87

    .line 718
    .line 719
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 720
    .line 721
    .line 722
    move-result-object v0

    .line 723
    check-cast v0, Ljava/lang/Boolean;

    .line 724
    .line 725
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 726
    .line 727
    .line 728
    move-result v6

    .line 729
    goto/16 :goto_46

    .line 730
    .line 731
    :sswitch_5
    sget-object v0, Lx0/h;->s:Lx0/s;

    .line 732
    .line 733
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 734
    .line 735
    .line 736
    move-result-object v0

    .line 737
    if-nez v0, :cond_25

    .line 738
    .line 739
    goto :goto_11

    .line 740
    :cond_25
    move-object v9, v0

    .line 741
    :goto_11
    check-cast v9, Lx0/a;

    .line 742
    .line 743
    if-eqz v9, :cond_87

    .line 744
    .line 745
    iget-object v0, v9, Lx0/a;->b:Lr1/c;

    .line 746
    .line 747
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 748
    .line 749
    if-eqz v0, :cond_87

    .line 750
    .line 751
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 752
    .line 753
    .line 754
    move-result-object v0

    .line 755
    check-cast v0, Ljava/lang/Boolean;

    .line 756
    .line 757
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 758
    .line 759
    .line 760
    move-result v6

    .line 761
    goto/16 :goto_46

    .line 762
    .line 763
    :sswitch_6
    sget-object v0, Lx0/h;->r:Lx0/s;

    .line 764
    .line 765
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 766
    .line 767
    .line 768
    move-result-object v0

    .line 769
    if-nez v0, :cond_26

    .line 770
    .line 771
    goto :goto_12

    .line 772
    :cond_26
    move-object v9, v0

    .line 773
    :goto_12
    check-cast v9, Lx0/a;

    .line 774
    .line 775
    if-eqz v9, :cond_87

    .line 776
    .line 777
    iget-object v0, v9, Lx0/a;->b:Lr1/c;

    .line 778
    .line 779
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 780
    .line 781
    if-eqz v0, :cond_87

    .line 782
    .line 783
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 784
    .line 785
    .line 786
    move-result-object v0

    .line 787
    check-cast v0, Ljava/lang/Boolean;

    .line 788
    .line 789
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 790
    .line 791
    .line 792
    move-result v6

    .line 793
    goto/16 :goto_46

    .line 794
    .line 795
    :sswitch_7
    sget-object v0, Lx0/h;->p:Lx0/s;

    .line 796
    .line 797
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 798
    .line 799
    .line 800
    move-result-object v0

    .line 801
    if-nez v0, :cond_27

    .line 802
    .line 803
    goto :goto_13

    .line 804
    :cond_27
    move-object v9, v0

    .line 805
    :goto_13
    check-cast v9, Lx0/a;

    .line 806
    .line 807
    if-eqz v9, :cond_87

    .line 808
    .line 809
    iget-object v0, v9, Lx0/a;->b:Lr1/c;

    .line 810
    .line 811
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 812
    .line 813
    if-eqz v0, :cond_87

    .line 814
    .line 815
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 816
    .line 817
    .line 818
    move-result-object v0

    .line 819
    check-cast v0, Ljava/lang/Boolean;

    .line 820
    .line 821
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 822
    .line 823
    .line 824
    move-result v6

    .line 825
    goto/16 :goto_46

    .line 826
    .line 827
    :sswitch_8
    sget-object v0, Lx0/h;->q:Lx0/s;

    .line 828
    .line 829
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 830
    .line 831
    .line 832
    move-result-object v0

    .line 833
    if-nez v0, :cond_28

    .line 834
    .line 835
    goto :goto_14

    .line 836
    :cond_28
    move-object v9, v0

    .line 837
    :goto_14
    check-cast v9, Lx0/a;

    .line 838
    .line 839
    if-eqz v9, :cond_87

    .line 840
    .line 841
    iget-object v0, v9, Lx0/a;->b:Lr1/c;

    .line 842
    .line 843
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 844
    .line 845
    if-eqz v0, :cond_87

    .line 846
    .line 847
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 848
    .line 849
    .line 850
    move-result-object v0

    .line 851
    check-cast v0, Ljava/lang/Boolean;

    .line 852
    .line 853
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 854
    .line 855
    .line 856
    move-result v6

    .line 857
    goto/16 :goto_46

    .line 858
    .line 859
    :pswitch_4
    :sswitch_9
    const/16 v0, 0x1000

    .line 860
    .line 861
    if-ne v1, v0, :cond_29

    .line 862
    .line 863
    move v0, v15

    .line 864
    goto :goto_15

    .line 865
    :cond_29
    move v0, v6

    .line 866
    :goto_15
    const/16 v3, 0x2000

    .line 867
    .line 868
    if-ne v1, v3, :cond_2a

    .line 869
    .line 870
    move v3, v15

    .line 871
    goto :goto_16

    .line 872
    :cond_2a
    move v3, v6

    .line 873
    :goto_16
    const v4, 0x1020039

    .line 874
    .line 875
    .line 876
    if-ne v1, v4, :cond_2b

    .line 877
    .line 878
    move v4, v15

    .line 879
    goto :goto_17

    .line 880
    :cond_2b
    move v4, v6

    .line 881
    :goto_17
    const v10, 0x102003b

    .line 882
    .line 883
    .line 884
    if-ne v1, v10, :cond_2c

    .line 885
    .line 886
    move v10, v15

    .line 887
    goto :goto_18

    .line 888
    :cond_2c
    move v10, v6

    .line 889
    :goto_18
    const v11, 0x1020038

    .line 890
    .line 891
    .line 892
    if-ne v1, v11, :cond_2d

    .line 893
    .line 894
    move v11, v15

    .line 895
    goto :goto_19

    .line 896
    :cond_2d
    move v11, v6

    .line 897
    :goto_19
    const v12, 0x102003a

    .line 898
    .line 899
    .line 900
    if-ne v1, v12, :cond_2e

    .line 901
    .line 902
    move v1, v15

    .line 903
    goto :goto_1a

    .line 904
    :cond_2e
    move v1, v6

    .line 905
    :goto_1a
    if-nez v4, :cond_30

    .line 906
    .line 907
    if-nez v10, :cond_30

    .line 908
    .line 909
    if-nez v0, :cond_30

    .line 910
    .line 911
    if-eqz v3, :cond_2f

    .line 912
    .line 913
    goto :goto_1b

    .line 914
    :cond_2f
    move v12, v6

    .line 915
    goto :goto_1c

    .line 916
    :cond_30
    :goto_1b
    move v12, v15

    .line 917
    :goto_1c
    if-nez v11, :cond_32

    .line 918
    .line 919
    if-nez v1, :cond_32

    .line 920
    .line 921
    if-nez v0, :cond_32

    .line 922
    .line 923
    if-eqz v3, :cond_31

    .line 924
    .line 925
    goto :goto_1d

    .line 926
    :cond_31
    move v1, v6

    .line 927
    goto :goto_1e

    .line 928
    :cond_32
    :goto_1d
    move v1, v15

    .line 929
    :goto_1e
    if-nez v0, :cond_33

    .line 930
    .line 931
    if-eqz v3, :cond_39

    .line 932
    .line 933
    :cond_33
    sget-object v0, Lx0/p;->c:Lx0/s;

    .line 934
    .line 935
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 936
    .line 937
    .line 938
    move-result-object v0

    .line 939
    if-nez v0, :cond_34

    .line 940
    .line 941
    move-object v0, v9

    .line 942
    :cond_34
    check-cast v0, Lx0/e;

    .line 943
    .line 944
    sget-object v13, Lx0/h;->g:Lx0/s;

    .line 945
    .line 946
    invoke-virtual {v8, v13}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 947
    .line 948
    .line 949
    move-result-object v13

    .line 950
    if-nez v13, :cond_35

    .line 951
    .line 952
    move-object v13, v9

    .line 953
    :cond_35
    check-cast v13, Lx0/a;

    .line 954
    .line 955
    if-eqz v0, :cond_39

    .line 956
    .line 957
    if-eqz v13, :cond_39

    .line 958
    .line 959
    iget-object v1, v0, Lx0/e;->a:LI1/a;

    .line 960
    .line 961
    iget v4, v1, LI1/a;->b:F

    .line 962
    .line 963
    iget v1, v1, LI1/a;->a:F

    .line 964
    .line 965
    cmpg-float v5, v4, v1

    .line 966
    .line 967
    if-gez v5, :cond_36

    .line 968
    .line 969
    move v5, v1

    .line 970
    goto :goto_1f

    .line 971
    :cond_36
    move v5, v4

    .line 972
    :goto_1f
    invoke-static {v1, v4}, La/a;->r(FF)F

    .line 973
    .line 974
    .line 975
    move-result v1

    .line 976
    iget v0, v0, Lx0/e;->b:I

    .line 977
    .line 978
    if-lez v0, :cond_37

    .line 979
    .line 980
    sub-float/2addr v5, v1

    .line 981
    add-int/2addr v0, v15

    .line 982
    :goto_20
    int-to-float v0, v0

    .line 983
    div-float/2addr v5, v0

    .line 984
    goto :goto_21

    .line 985
    :cond_37
    sub-float/2addr v5, v1

    .line 986
    const/16 v0, 0x14

    .line 987
    .line 988
    goto :goto_20

    .line 989
    :goto_21
    if-eqz v3, :cond_38

    .line 990
    .line 991
    neg-float v5, v5

    .line 992
    :cond_38
    iget-object v0, v13, Lx0/a;->b:Lr1/c;

    .line 993
    .line 994
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 995
    .line 996
    if-eqz v0, :cond_87

    .line 997
    .line 998
    add-float/2addr v7, v5

    .line 999
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v1

    .line 1003
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v0

    .line 1007
    check-cast v0, Ljava/lang/Boolean;

    .line 1008
    .line 1009
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1010
    .line 1011
    .line 1012
    move-result v6

    .line 1013
    goto/16 :goto_46

    .line 1014
    .line 1015
    :cond_39
    iget-object v0, v5, Lx0/m;->c:Lq0/D;

    .line 1016
    .line 1017
    iget-object v0, v0, Lq0/D;->y:LG/t;

    .line 1018
    .line 1019
    iget-object v0, v0, LG/t;->c:Ljava/lang/Object;

    .line 1020
    .line 1021
    check-cast v0, Lq0/t;

    .line 1022
    .line 1023
    invoke-static {v0}, Lo0/S;->d(Lo0/p;)LY/e;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v0

    .line 1027
    invoke-virtual {v0}, LY/e;->c()F

    .line 1028
    .line 1029
    .line 1030
    move-result v13

    .line 1031
    invoke-virtual {v0}, LY/e;->b()F

    .line 1032
    .line 1033
    .line 1034
    move-result v0

    .line 1035
    invoke-static {v13, v0}, LY/d;->E(FF)J

    .line 1036
    .line 1037
    .line 1038
    move-result-wide v13

    .line 1039
    new-instance v0, Ljava/util/ArrayList;

    .line 1040
    .line 1041
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 1042
    .line 1043
    .line 1044
    sget-object v15, Lx0/h;->A:Lx0/s;

    .line 1045
    .line 1046
    invoke-virtual {v8, v15}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v15

    .line 1050
    if-nez v15, :cond_3a

    .line 1051
    .line 1052
    move-object v15, v9

    .line 1053
    :cond_3a
    check-cast v15, Lx0/a;

    .line 1054
    .line 1055
    if-eqz v15, :cond_3b

    .line 1056
    .line 1057
    iget-object v15, v15, Lx0/a;->b:Lr1/c;

    .line 1058
    .line 1059
    check-cast v15, Lkotlin/jvm/functions/Function1;

    .line 1060
    .line 1061
    if-eqz v15, :cond_3b

    .line 1062
    .line 1063
    invoke-interface {v15, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v15

    .line 1067
    check-cast v15, Ljava/lang/Boolean;

    .line 1068
    .line 1069
    invoke-virtual {v15}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1070
    .line 1071
    .line 1072
    move-result v15

    .line 1073
    if-eqz v15, :cond_3b

    .line 1074
    .line 1075
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v0

    .line 1079
    check-cast v0, Ljava/lang/Float;

    .line 1080
    .line 1081
    goto :goto_22

    .line 1082
    :cond_3b
    move-object v0, v9

    .line 1083
    :goto_22
    sget-object v15, Lx0/h;->d:Lx0/s;

    .line 1084
    .line 1085
    invoke-virtual {v8, v15}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1086
    .line 1087
    .line 1088
    move-result-object v15

    .line 1089
    if-nez v15, :cond_3c

    .line 1090
    .line 1091
    move-object v15, v9

    .line 1092
    :cond_3c
    check-cast v15, Lx0/a;

    .line 1093
    .line 1094
    if-nez v15, :cond_3d

    .line 1095
    .line 1096
    goto/16 :goto_46

    .line 1097
    .line 1098
    :cond_3d
    sget-object v6, Lx0/p;->o:Lx0/s;

    .line 1099
    .line 1100
    invoke-virtual {v8, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v6

    .line 1104
    if-nez v6, :cond_3e

    .line 1105
    .line 1106
    move-object v6, v9

    .line 1107
    :cond_3e
    check-cast v6, Lx0/g;

    .line 1108
    .line 1109
    iget-object v15, v15, Lx0/a;->b:Lr1/c;

    .line 1110
    .line 1111
    if-eqz v6, :cond_4a

    .line 1112
    .line 1113
    if-eqz v12, :cond_4a

    .line 1114
    .line 1115
    if-eqz v0, :cond_3f

    .line 1116
    .line 1117
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 1118
    .line 1119
    .line 1120
    move-result v12

    .line 1121
    goto :goto_23

    .line 1122
    :cond_3f
    invoke-static {v13, v14}, LY/i;->d(J)F

    .line 1123
    .line 1124
    .line 1125
    move-result v12

    .line 1126
    :goto_23
    if-nez v4, :cond_40

    .line 1127
    .line 1128
    if-eqz v3, :cond_41

    .line 1129
    .line 1130
    :cond_40
    neg-float v12, v12

    .line 1131
    :cond_41
    iget-boolean v9, v6, Lx0/g;->c:Z

    .line 1132
    .line 1133
    if-eqz v9, :cond_42

    .line 1134
    .line 1135
    neg-float v12, v12

    .line 1136
    :cond_42
    invoke-static {v5}, Lr0/Q;->b(Lx0/m;)Z

    .line 1137
    .line 1138
    .line 1139
    move-result v5

    .line 1140
    if-eqz v5, :cond_44

    .line 1141
    .line 1142
    if-nez v4, :cond_43

    .line 1143
    .line 1144
    if-eqz v10, :cond_44

    .line 1145
    .line 1146
    :cond_43
    neg-float v12, v12

    .line 1147
    :cond_44
    invoke-static {v6, v12}, Lr0/I;->t(Lx0/g;F)Z

    .line 1148
    .line 1149
    .line 1150
    move-result v4

    .line 1151
    if-eqz v4, :cond_4a

    .line 1152
    .line 1153
    sget-object v0, Lx0/h;->x:Lx0/s;

    .line 1154
    .line 1155
    invoke-interface {v8, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1156
    .line 1157
    .line 1158
    move-result v1

    .line 1159
    if-nez v1, :cond_46

    .line 1160
    .line 1161
    sget-object v1, Lx0/h;->z:Lx0/s;

    .line 1162
    .line 1163
    invoke-interface {v8, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1164
    .line 1165
    .line 1166
    move-result v1

    .line 1167
    if-eqz v1, :cond_45

    .line 1168
    .line 1169
    goto :goto_24

    .line 1170
    :cond_45
    check-cast v15, Lkotlin/jvm/functions/Function2;

    .line 1171
    .line 1172
    if-eqz v15, :cond_55

    .line 1173
    .line 1174
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v0

    .line 1178
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1179
    .line 1180
    .line 1181
    move-result-object v1

    .line 1182
    invoke-interface {v15, v0, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1183
    .line 1184
    .line 1185
    move-result-object v0

    .line 1186
    check-cast v0, Ljava/lang/Boolean;

    .line 1187
    .line 1188
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1189
    .line 1190
    .line 1191
    move-result v6

    .line 1192
    goto/16 :goto_46

    .line 1193
    .line 1194
    :cond_46
    :goto_24
    cmpl-float v1, v12, v7

    .line 1195
    .line 1196
    if-lez v1, :cond_48

    .line 1197
    .line 1198
    sget-object v0, Lx0/h;->z:Lx0/s;

    .line 1199
    .line 1200
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1201
    .line 1202
    .line 1203
    move-result-object v0

    .line 1204
    if-nez v0, :cond_47

    .line 1205
    .line 1206
    const/4 v9, 0x0

    .line 1207
    goto :goto_25

    .line 1208
    :cond_47
    move-object v9, v0

    .line 1209
    :goto_25
    check-cast v9, Lx0/a;

    .line 1210
    .line 1211
    goto :goto_27

    .line 1212
    :cond_48
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v0

    .line 1216
    if-nez v0, :cond_49

    .line 1217
    .line 1218
    const/4 v9, 0x0

    .line 1219
    goto :goto_26

    .line 1220
    :cond_49
    move-object v9, v0

    .line 1221
    :goto_26
    check-cast v9, Lx0/a;

    .line 1222
    .line 1223
    :goto_27
    if-eqz v9, :cond_55

    .line 1224
    .line 1225
    iget-object v0, v9, Lx0/a;->b:Lr1/c;

    .line 1226
    .line 1227
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 1228
    .line 1229
    if-eqz v0, :cond_55

    .line 1230
    .line 1231
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 1232
    .line 1233
    .line 1234
    move-result-object v0

    .line 1235
    check-cast v0, Ljava/lang/Boolean;

    .line 1236
    .line 1237
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1238
    .line 1239
    .line 1240
    move-result v6

    .line 1241
    goto/16 :goto_46

    .line 1242
    .line 1243
    :cond_4a
    sget-object v4, Lx0/p;->p:Lx0/s;

    .line 1244
    .line 1245
    invoke-virtual {v8, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1246
    .line 1247
    .line 1248
    move-result-object v4

    .line 1249
    if-nez v4, :cond_4b

    .line 1250
    .line 1251
    const/4 v4, 0x0

    .line 1252
    :cond_4b
    check-cast v4, Lx0/g;

    .line 1253
    .line 1254
    if-eqz v4, :cond_55

    .line 1255
    .line 1256
    if-eqz v1, :cond_55

    .line 1257
    .line 1258
    if-eqz v0, :cond_4c

    .line 1259
    .line 1260
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 1261
    .line 1262
    .line 1263
    move-result v0

    .line 1264
    goto :goto_28

    .line 1265
    :cond_4c
    invoke-static {v13, v14}, LY/i;->b(J)F

    .line 1266
    .line 1267
    .line 1268
    move-result v0

    .line 1269
    :goto_28
    if-nez v11, :cond_4d

    .line 1270
    .line 1271
    if-eqz v3, :cond_4e

    .line 1272
    .line 1273
    :cond_4d
    neg-float v0, v0

    .line 1274
    :cond_4e
    iget-boolean v1, v4, Lx0/g;->c:Z

    .line 1275
    .line 1276
    if-eqz v1, :cond_4f

    .line 1277
    .line 1278
    neg-float v0, v0

    .line 1279
    :cond_4f
    invoke-static {v4, v0}, Lr0/I;->t(Lx0/g;F)Z

    .line 1280
    .line 1281
    .line 1282
    move-result v1

    .line 1283
    if-eqz v1, :cond_55

    .line 1284
    .line 1285
    sget-object v1, Lx0/h;->w:Lx0/s;

    .line 1286
    .line 1287
    invoke-interface {v8, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1288
    .line 1289
    .line 1290
    move-result v3

    .line 1291
    if-nez v3, :cond_51

    .line 1292
    .line 1293
    sget-object v3, Lx0/h;->y:Lx0/s;

    .line 1294
    .line 1295
    invoke-interface {v8, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1296
    .line 1297
    .line 1298
    move-result v3

    .line 1299
    if-eqz v3, :cond_50

    .line 1300
    .line 1301
    goto :goto_29

    .line 1302
    :cond_50
    check-cast v15, Lkotlin/jvm/functions/Function2;

    .line 1303
    .line 1304
    if-eqz v15, :cond_55

    .line 1305
    .line 1306
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1307
    .line 1308
    .line 1309
    move-result-object v1

    .line 1310
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1311
    .line 1312
    .line 1313
    move-result-object v0

    .line 1314
    invoke-interface {v15, v1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1315
    .line 1316
    .line 1317
    move-result-object v0

    .line 1318
    check-cast v0, Ljava/lang/Boolean;

    .line 1319
    .line 1320
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1321
    .line 1322
    .line 1323
    move-result v6

    .line 1324
    goto/16 :goto_46

    .line 1325
    .line 1326
    :cond_51
    :goto_29
    cmpl-float v0, v0, v7

    .line 1327
    .line 1328
    if-lez v0, :cond_53

    .line 1329
    .line 1330
    sget-object v0, Lx0/h;->y:Lx0/s;

    .line 1331
    .line 1332
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1333
    .line 1334
    .line 1335
    move-result-object v0

    .line 1336
    if-nez v0, :cond_52

    .line 1337
    .line 1338
    const/4 v9, 0x0

    .line 1339
    goto :goto_2a

    .line 1340
    :cond_52
    move-object v9, v0

    .line 1341
    :goto_2a
    check-cast v9, Lx0/a;

    .line 1342
    .line 1343
    goto :goto_2c

    .line 1344
    :cond_53
    invoke-virtual {v8, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1345
    .line 1346
    .line 1347
    move-result-object v0

    .line 1348
    if-nez v0, :cond_54

    .line 1349
    .line 1350
    const/4 v9, 0x0

    .line 1351
    goto :goto_2b

    .line 1352
    :cond_54
    move-object v9, v0

    .line 1353
    :goto_2b
    check-cast v9, Lx0/a;

    .line 1354
    .line 1355
    :goto_2c
    if-eqz v9, :cond_55

    .line 1356
    .line 1357
    iget-object v0, v9, Lx0/a;->b:Lr1/c;

    .line 1358
    .line 1359
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 1360
    .line 1361
    if-eqz v0, :cond_55

    .line 1362
    .line 1363
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 1364
    .line 1365
    .line 1366
    move-result-object v0

    .line 1367
    check-cast v0, Ljava/lang/Boolean;

    .line 1368
    .line 1369
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1370
    .line 1371
    .line 1372
    move-result v6

    .line 1373
    goto/16 :goto_46

    .line 1374
    .line 1375
    :cond_55
    :goto_2d
    const/4 v6, 0x0

    .line 1376
    goto/16 :goto_46

    .line 1377
    .line 1378
    :sswitch_a
    sget-object v0, Lx0/h;->c:Lx0/s;

    .line 1379
    .line 1380
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1381
    .line 1382
    .line 1383
    move-result-object v0

    .line 1384
    if-nez v0, :cond_56

    .line 1385
    .line 1386
    const/4 v9, 0x0

    .line 1387
    goto :goto_2e

    .line 1388
    :cond_56
    move-object v9, v0

    .line 1389
    :goto_2e
    check-cast v9, Lx0/a;

    .line 1390
    .line 1391
    if-eqz v9, :cond_55

    .line 1392
    .line 1393
    iget-object v0, v9, Lx0/a;->b:Lr1/c;

    .line 1394
    .line 1395
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 1396
    .line 1397
    if-eqz v0, :cond_55

    .line 1398
    .line 1399
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 1400
    .line 1401
    .line 1402
    move-result-object v0

    .line 1403
    check-cast v0, Ljava/lang/Boolean;

    .line 1404
    .line 1405
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1406
    .line 1407
    .line 1408
    move-result v6

    .line 1409
    goto/16 :goto_46

    .line 1410
    .line 1411
    :sswitch_b
    sget-object v1, Lx0/h;->b:Lx0/s;

    .line 1412
    .line 1413
    invoke-virtual {v8, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1414
    .line 1415
    .line 1416
    move-result-object v1

    .line 1417
    if-nez v1, :cond_57

    .line 1418
    .line 1419
    const/4 v1, 0x0

    .line 1420
    :cond_57
    check-cast v1, Lx0/a;

    .line 1421
    .line 1422
    if-eqz v1, :cond_58

    .line 1423
    .line 1424
    iget-object v1, v1, Lx0/a;->b:Lr1/c;

    .line 1425
    .line 1426
    check-cast v1, Lkotlin/jvm/functions/Function0;

    .line 1427
    .line 1428
    if-eqz v1, :cond_58

    .line 1429
    .line 1430
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 1431
    .line 1432
    .line 1433
    move-result-object v1

    .line 1434
    check-cast v1, Ljava/lang/Boolean;

    .line 1435
    .line 1436
    move-object/from16 v17, v1

    .line 1437
    .line 1438
    const/16 v1, 0xc

    .line 1439
    .line 1440
    const/4 v3, 0x0

    .line 1441
    goto :goto_2f

    .line 1442
    :cond_58
    const/16 v1, 0xc

    .line 1443
    .line 1444
    const/4 v3, 0x0

    .line 1445
    const/16 v17, 0x0

    .line 1446
    .line 1447
    :goto_2f
    invoke-static {v4, v0, v15, v3, v1}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 1448
    .line 1449
    .line 1450
    if-eqz v17, :cond_55

    .line 1451
    .line 1452
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1453
    .line 1454
    .line 1455
    move-result v6

    .line 1456
    goto/16 :goto_46

    .line 1457
    .line 1458
    :cond_59
    sget-object v0, Lx0/p;->k:Lx0/s;

    .line 1459
    .line 1460
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1461
    .line 1462
    .line 1463
    move-result-object v0

    .line 1464
    if-nez v0, :cond_5a

    .line 1465
    .line 1466
    const/4 v9, 0x0

    .line 1467
    goto :goto_30

    .line 1468
    :cond_5a
    move-object v9, v0

    .line 1469
    :goto_30
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1470
    .line 1471
    invoke-static {v9, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1472
    .line 1473
    .line 1474
    move-result v0

    .line 1475
    if-eqz v0, :cond_55

    .line 1476
    .line 1477
    invoke-virtual {v12}, Lr0/w;->getFocusOwner()LX/h;

    .line 1478
    .line 1479
    .line 1480
    move-result-object v0

    .line 1481
    check-cast v0, Landroidx/compose/ui/focus/b;

    .line 1482
    .line 1483
    const/4 v1, 0x0

    .line 1484
    const/16 v3, 0x8

    .line 1485
    .line 1486
    invoke-virtual {v0, v3, v1, v15}, Landroidx/compose/ui/focus/b;->a(IZZ)Z

    .line 1487
    .line 1488
    .line 1489
    :goto_31
    move v6, v15

    .line 1490
    goto/16 :goto_46

    .line 1491
    .line 1492
    :cond_5b
    sget-object v0, Lx0/h;->u:Lx0/s;

    .line 1493
    .line 1494
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1495
    .line 1496
    .line 1497
    move-result-object v0

    .line 1498
    if-nez v0, :cond_5c

    .line 1499
    .line 1500
    const/4 v9, 0x0

    .line 1501
    goto :goto_32

    .line 1502
    :cond_5c
    move-object v9, v0

    .line 1503
    :goto_32
    check-cast v9, Lx0/a;

    .line 1504
    .line 1505
    if-eqz v9, :cond_55

    .line 1506
    .line 1507
    iget-object v0, v9, Lx0/a;->b:Lr1/c;

    .line 1508
    .line 1509
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 1510
    .line 1511
    if-eqz v0, :cond_55

    .line 1512
    .line 1513
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 1514
    .line 1515
    .line 1516
    move-result-object v0

    .line 1517
    check-cast v0, Ljava/lang/Boolean;

    .line 1518
    .line 1519
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1520
    .line 1521
    .line 1522
    move-result v6

    .line 1523
    goto/16 :goto_46

    .line 1524
    .line 1525
    :cond_5d
    if-eqz v3, :cond_5e

    .line 1526
    .line 1527
    const-string v0, "ACTION_ARGUMENT_SELECTION_START_INT"

    .line 1528
    .line 1529
    const/4 v1, -0x1

    .line 1530
    invoke-virtual {v3, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 1531
    .line 1532
    .line 1533
    move-result v16

    .line 1534
    move/from16 v0, v16

    .line 1535
    .line 1536
    goto :goto_33

    .line 1537
    :cond_5e
    const/4 v1, -0x1

    .line 1538
    move v0, v1

    .line 1539
    :goto_33
    if-eqz v3, :cond_5f

    .line 1540
    .line 1541
    const-string v6, "ACTION_ARGUMENT_SELECTION_END_INT"

    .line 1542
    .line 1543
    invoke-virtual {v3, v6, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 1544
    .line 1545
    .line 1546
    move-result v1

    .line 1547
    :goto_34
    const/4 v3, 0x0

    .line 1548
    goto :goto_35

    .line 1549
    :cond_5f
    const/4 v1, -0x1

    .line 1550
    goto :goto_34

    .line 1551
    :goto_35
    invoke-virtual {v4, v5, v0, v1, v3}, Lr0/I;->G(Lx0/m;IIZ)Z

    .line 1552
    .line 1553
    .line 1554
    move-result v0

    .line 1555
    if-eqz v0, :cond_60

    .line 1556
    .line 1557
    invoke-virtual {v4, v10}, Lr0/I;->w(I)I

    .line 1558
    .line 1559
    .line 1560
    move-result v1

    .line 1561
    const/16 v5, 0xc

    .line 1562
    .line 1563
    const/4 v6, 0x0

    .line 1564
    invoke-static {v4, v1, v3, v6, v5}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 1565
    .line 1566
    .line 1567
    :cond_60
    move v6, v0

    .line 1568
    goto/16 :goto_46

    .line 1569
    .line 1570
    :cond_61
    sget-object v0, Lx0/h;->o:Lx0/s;

    .line 1571
    .line 1572
    invoke-virtual {v8, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1573
    .line 1574
    .line 1575
    move-result-object v0

    .line 1576
    if-nez v0, :cond_62

    .line 1577
    .line 1578
    const/4 v9, 0x0

    .line 1579
    goto :goto_36

    .line 1580
    :cond_62
    move-object v9, v0

    .line 1581
    :goto_36
    check-cast v9, Lx0/a;

    .line 1582
    .line 1583
    if-eqz v9, :cond_55

    .line 1584
    .line 1585
    iget-object v0, v9, Lx0/a;->b:Lr1/c;

    .line 1586
    .line 1587
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 1588
    .line 1589
    if-eqz v0, :cond_55

    .line 1590
    .line 1591
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 1592
    .line 1593
    .line 1594
    move-result-object v0

    .line 1595
    check-cast v0, Ljava/lang/Boolean;

    .line 1596
    .line 1597
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1598
    .line 1599
    .line 1600
    move-result v6

    .line 1601
    goto/16 :goto_46

    .line 1602
    .line 1603
    :cond_63
    if-eqz v3, :cond_81

    .line 1604
    .line 1605
    const-string v0, "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT"

    .line 1606
    .line 1607
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 1608
    .line 1609
    .line 1610
    move-result v0

    .line 1611
    const-string v6, "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN"

    .line 1612
    .line 1613
    invoke-virtual {v3, v6}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 1614
    .line 1615
    .line 1616
    move-result v3

    .line 1617
    if-ne v1, v14, :cond_64

    .line 1618
    .line 1619
    move v1, v15

    .line 1620
    goto :goto_37

    .line 1621
    :cond_64
    const/4 v1, 0x0

    .line 1622
    :goto_37
    iget-object v6, v4, Lr0/I;->v:Ljava/lang/Integer;

    .line 1623
    .line 1624
    if-nez v6, :cond_65

    .line 1625
    .line 1626
    :goto_38
    const/4 v6, -0x1

    .line 1627
    goto :goto_39

    .line 1628
    :cond_65
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 1629
    .line 1630
    .line 1631
    move-result v6

    .line 1632
    if-eq v10, v6, :cond_66

    .line 1633
    .line 1634
    goto :goto_38

    .line 1635
    :goto_39
    iput v6, v4, Lr0/I;->u:I

    .line 1636
    .line 1637
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1638
    .line 1639
    .line 1640
    move-result-object v6

    .line 1641
    iput-object v6, v4, Lr0/I;->v:Ljava/lang/Integer;

    .line 1642
    .line 1643
    :cond_66
    invoke-static {v5}, Lr0/I;->p(Lx0/m;)Ljava/lang/String;

    .line 1644
    .line 1645
    .line 1646
    move-result-object v6

    .line 1647
    if-eqz v6, :cond_81

    .line 1648
    .line 1649
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1650
    .line 1651
    .line 1652
    move-result v9

    .line 1653
    if-nez v9, :cond_67

    .line 1654
    .line 1655
    goto/16 :goto_44

    .line 1656
    .line 1657
    :cond_67
    invoke-static {v5}, Lr0/I;->p(Lx0/m;)Ljava/lang/String;

    .line 1658
    .line 1659
    .line 1660
    move-result-object v9

    .line 1661
    if-eqz v9, :cond_69

    .line 1662
    .line 1663
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 1664
    .line 1665
    .line 1666
    move-result v10

    .line 1667
    if-nez v10, :cond_68

    .line 1668
    .line 1669
    goto :goto_3a

    .line 1670
    :cond_68
    if-eq v0, v15, :cond_74

    .line 1671
    .line 1672
    if-eq v0, v11, :cond_72

    .line 1673
    .line 1674
    const/4 v10, 0x4

    .line 1675
    if-eq v0, v10, :cond_6c

    .line 1676
    .line 1677
    const/16 v11, 0x8

    .line 1678
    .line 1679
    if-eq v0, v11, :cond_6a

    .line 1680
    .line 1681
    const/16 v11, 0x10

    .line 1682
    .line 1683
    if-eq v0, v11, :cond_6c

    .line 1684
    .line 1685
    :cond_69
    :goto_3a
    const/4 v9, 0x0

    .line 1686
    goto/16 :goto_3d

    .line 1687
    .line 1688
    :cond_6a
    sget-object v7, Lr0/e;->c:Lr0/e;

    .line 1689
    .line 1690
    if-nez v7, :cond_6b

    .line 1691
    .line 1692
    new-instance v7, Lr0/e;

    .line 1693
    .line 1694
    invoke-direct {v7}, Lr0/b;-><init>()V

    .line 1695
    .line 1696
    .line 1697
    sput-object v7, Lr0/e;->c:Lr0/e;

    .line 1698
    .line 1699
    :cond_6b
    sget-object v7, Lr0/e;->c:Lr0/e;

    .line 1700
    .line 1701
    const-string v10, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator"

    .line 1702
    .line 1703
    invoke-static {v7, v10}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1704
    .line 1705
    .line 1706
    iput-object v9, v7, Lr0/b;->a:Ljava/lang/String;

    .line 1707
    .line 1708
    :goto_3b
    move-object v9, v7

    .line 1709
    goto/16 :goto_3d

    .line 1710
    .line 1711
    :cond_6c
    sget-object v11, Lx0/h;->a:Lx0/s;

    .line 1712
    .line 1713
    invoke-interface {v8, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1714
    .line 1715
    .line 1716
    move-result v11

    .line 1717
    if-nez v11, :cond_6d

    .line 1718
    .line 1719
    goto :goto_3a

    .line 1720
    :cond_6d
    invoke-static {v7}, Lr0/Q;->g(Lx0/i;)Lz0/D;

    .line 1721
    .line 1722
    .line 1723
    move-result-object v7

    .line 1724
    if-nez v7, :cond_6e

    .line 1725
    .line 1726
    goto :goto_3a

    .line 1727
    :cond_6e
    if-ne v0, v10, :cond_70

    .line 1728
    .line 1729
    sget-object v10, Lr0/c;->g:Lr0/c;

    .line 1730
    .line 1731
    if-nez v10, :cond_6f

    .line 1732
    .line 1733
    new-instance v10, Lr0/c;

    .line 1734
    .line 1735
    const/4 v11, 0x2

    .line 1736
    invoke-direct {v10, v11}, Lr0/c;-><init>(I)V

    .line 1737
    .line 1738
    .line 1739
    sput-object v10, Lr0/c;->g:Lr0/c;

    .line 1740
    .line 1741
    :cond_6f
    sget-object v10, Lr0/c;->g:Lr0/c;

    .line 1742
    .line 1743
    const-string v11, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator"

    .line 1744
    .line 1745
    invoke-static {v10, v11}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1746
    .line 1747
    .line 1748
    iput-object v9, v10, Lr0/b;->a:Ljava/lang/String;

    .line 1749
    .line 1750
    iput-object v7, v10, Lr0/c;->d:Ljava/lang/Object;

    .line 1751
    .line 1752
    :goto_3c
    move-object v9, v10

    .line 1753
    goto/16 :goto_3d

    .line 1754
    .line 1755
    :cond_70
    sget-object v10, Lr0/d;->e:Lr0/d;

    .line 1756
    .line 1757
    if-nez v10, :cond_71

    .line 1758
    .line 1759
    new-instance v10, Lr0/d;

    .line 1760
    .line 1761
    invoke-direct {v10}, Lr0/b;-><init>()V

    .line 1762
    .line 1763
    .line 1764
    new-instance v11, Landroid/graphics/Rect;

    .line 1765
    .line 1766
    invoke-direct {v11}, Landroid/graphics/Rect;-><init>()V

    .line 1767
    .line 1768
    .line 1769
    sput-object v10, Lr0/d;->e:Lr0/d;

    .line 1770
    .line 1771
    :cond_71
    sget-object v10, Lr0/d;->e:Lr0/d;

    .line 1772
    .line 1773
    const-string v11, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator"

    .line 1774
    .line 1775
    invoke-static {v10, v11}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1776
    .line 1777
    .line 1778
    iput-object v9, v10, Lr0/b;->a:Ljava/lang/String;

    .line 1779
    .line 1780
    iput-object v7, v10, Lr0/d;->c:Lz0/D;

    .line 1781
    .line 1782
    iput-object v5, v10, Lr0/d;->d:Lx0/m;

    .line 1783
    .line 1784
    goto :goto_3c

    .line 1785
    :cond_72
    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1786
    .line 1787
    .line 1788
    move-result-object v7

    .line 1789
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1790
    .line 1791
    .line 1792
    move-result-object v7

    .line 1793
    invoke-virtual {v7}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 1794
    .line 1795
    .line 1796
    move-result-object v7

    .line 1797
    iget-object v7, v7, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 1798
    .line 1799
    sget-object v10, Lr0/c;->f:Lr0/c;

    .line 1800
    .line 1801
    if-nez v10, :cond_73

    .line 1802
    .line 1803
    new-instance v10, Lr0/c;

    .line 1804
    .line 1805
    const/4 v11, 0x1

    .line 1806
    invoke-direct {v10, v11}, Lr0/c;-><init>(I)V

    .line 1807
    .line 1808
    .line 1809
    invoke-static {v7}, Ljava/text/BreakIterator;->getWordInstance(Ljava/util/Locale;)Ljava/text/BreakIterator;

    .line 1810
    .line 1811
    .line 1812
    move-result-object v7

    .line 1813
    iput-object v7, v10, Lr0/c;->d:Ljava/lang/Object;

    .line 1814
    .line 1815
    sput-object v10, Lr0/c;->f:Lr0/c;

    .line 1816
    .line 1817
    :cond_73
    sget-object v7, Lr0/c;->f:Lr0/c;

    .line 1818
    .line 1819
    const-string v10, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator"

    .line 1820
    .line 1821
    invoke-static {v7, v10}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1822
    .line 1823
    .line 1824
    invoke-virtual {v7, v9}, Lr0/c;->f(Ljava/lang/String;)V

    .line 1825
    .line 1826
    .line 1827
    goto :goto_3b

    .line 1828
    :cond_74
    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1829
    .line 1830
    .line 1831
    move-result-object v7

    .line 1832
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1833
    .line 1834
    .line 1835
    move-result-object v7

    .line 1836
    invoke-virtual {v7}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 1837
    .line 1838
    .line 1839
    move-result-object v7

    .line 1840
    iget-object v7, v7, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 1841
    .line 1842
    sget-object v10, Lr0/c;->e:Lr0/c;

    .line 1843
    .line 1844
    if-nez v10, :cond_75

    .line 1845
    .line 1846
    new-instance v10, Lr0/c;

    .line 1847
    .line 1848
    const/4 v11, 0x0

    .line 1849
    invoke-direct {v10, v11}, Lr0/c;-><init>(I)V

    .line 1850
    .line 1851
    .line 1852
    invoke-static {v7}, Ljava/text/BreakIterator;->getCharacterInstance(Ljava/util/Locale;)Ljava/text/BreakIterator;

    .line 1853
    .line 1854
    .line 1855
    move-result-object v7

    .line 1856
    iput-object v7, v10, Lr0/c;->d:Ljava/lang/Object;

    .line 1857
    .line 1858
    sput-object v10, Lr0/c;->e:Lr0/c;

    .line 1859
    .line 1860
    :cond_75
    sget-object v7, Lr0/c;->e:Lr0/c;

    .line 1861
    .line 1862
    const-string v10, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator"

    .line 1863
    .line 1864
    invoke-static {v7, v10}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1865
    .line 1866
    .line 1867
    invoke-virtual {v7, v9}, Lr0/c;->f(Ljava/lang/String;)V

    .line 1868
    .line 1869
    .line 1870
    goto/16 :goto_3b

    .line 1871
    .line 1872
    :goto_3d
    if-nez v9, :cond_76

    .line 1873
    .line 1874
    goto/16 :goto_2d

    .line 1875
    .line 1876
    :cond_76
    invoke-virtual {v4, v5}, Lr0/I;->j(Lx0/m;)I

    .line 1877
    .line 1878
    .line 1879
    move-result v7

    .line 1880
    const/4 v10, -0x1

    .line 1881
    if-ne v7, v10, :cond_78

    .line 1882
    .line 1883
    if-eqz v1, :cond_77

    .line 1884
    .line 1885
    const/4 v6, 0x0

    .line 1886
    goto :goto_3e

    .line 1887
    :cond_77
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 1888
    .line 1889
    .line 1890
    move-result v6

    .line 1891
    :goto_3e
    move v7, v6

    .line 1892
    :cond_78
    if-eqz v1, :cond_79

    .line 1893
    .line 1894
    invoke-virtual {v9, v7}, Lr0/b;->a(I)[I

    .line 1895
    .line 1896
    .line 1897
    move-result-object v6

    .line 1898
    goto :goto_3f

    .line 1899
    :cond_79
    invoke-virtual {v9, v7}, Lr0/b;->d(I)[I

    .line 1900
    .line 1901
    .line 1902
    move-result-object v6

    .line 1903
    :goto_3f
    if-nez v6, :cond_7a

    .line 1904
    .line 1905
    goto/16 :goto_2d

    .line 1906
    .line 1907
    :cond_7a
    const/4 v9, 0x0

    .line 1908
    aget v11, v6, v9

    .line 1909
    .line 1910
    aget v12, v6, v15

    .line 1911
    .line 1912
    if-eqz v3, :cond_7e

    .line 1913
    .line 1914
    sget-object v3, Lx0/p;->a:Lx0/s;

    .line 1915
    .line 1916
    invoke-interface {v8, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1917
    .line 1918
    .line 1919
    move-result v3

    .line 1920
    if-nez v3, :cond_7e

    .line 1921
    .line 1922
    sget-object v3, Lx0/p;->x:Lx0/s;

    .line 1923
    .line 1924
    invoke-interface {v8, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 1925
    .line 1926
    .line 1927
    move-result v3

    .line 1928
    if-eqz v3, :cond_7e

    .line 1929
    .line 1930
    invoke-virtual {v4, v5}, Lr0/I;->k(Lx0/m;)I

    .line 1931
    .line 1932
    .line 1933
    move-result v3

    .line 1934
    const/4 v6, -0x1

    .line 1935
    if-ne v3, v6, :cond_7c

    .line 1936
    .line 1937
    if-eqz v1, :cond_7b

    .line 1938
    .line 1939
    move v3, v11

    .line 1940
    goto :goto_40

    .line 1941
    :cond_7b
    move v3, v12

    .line 1942
    :cond_7c
    :goto_40
    if-eqz v1, :cond_7d

    .line 1943
    .line 1944
    move v6, v12

    .line 1945
    goto :goto_42

    .line 1946
    :cond_7d
    move v6, v11

    .line 1947
    goto :goto_42

    .line 1948
    :cond_7e
    if-eqz v1, :cond_7f

    .line 1949
    .line 1950
    move v3, v12

    .line 1951
    goto :goto_41

    .line 1952
    :cond_7f
    move v3, v11

    .line 1953
    :goto_41
    move v6, v3

    .line 1954
    :goto_42
    if-eqz v1, :cond_80

    .line 1955
    .line 1956
    move v9, v14

    .line 1957
    goto :goto_43

    .line 1958
    :cond_80
    move v9, v13

    .line 1959
    :goto_43
    new-instance v1, Lr0/D;

    .line 1960
    .line 1961
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 1962
    .line 1963
    .line 1964
    move-result-wide v13

    .line 1965
    move-object v7, v1

    .line 1966
    move-object v8, v5

    .line 1967
    move v10, v0

    .line 1968
    invoke-direct/range {v7 .. v14}, Lr0/D;-><init>(Lx0/m;IIIIJ)V

    .line 1969
    .line 1970
    .line 1971
    iput-object v1, v4, Lr0/I;->z:Lr0/D;

    .line 1972
    .line 1973
    invoke-virtual {v4, v5, v3, v6, v15}, Lr0/I;->G(Lx0/m;IIZ)Z

    .line 1974
    .line 1975
    .line 1976
    goto/16 :goto_31

    .line 1977
    .line 1978
    :cond_81
    :goto_44
    const/4 v9, 0x0

    .line 1979
    :cond_82
    :goto_45
    move v6, v9

    .line 1980
    goto :goto_46

    .line 1981
    :cond_83
    move v9, v6

    .line 1982
    iget v1, v4, Lr0/I;->n:I

    .line 1983
    .line 1984
    if-ne v1, v0, :cond_82

    .line 1985
    .line 1986
    iput v11, v4, Lr0/I;->n:I

    .line 1987
    .line 1988
    const/4 v1, 0x0

    .line 1989
    iput-object v1, v4, Lr0/I;->o:LZ0/e;

    .line 1990
    .line 1991
    invoke-virtual {v12}, Landroid/view/View;->invalidate()V

    .line 1992
    .line 1993
    .line 1994
    const/16 v3, 0xc

    .line 1995
    .line 1996
    invoke-static {v4, v0, v7, v1, v3}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 1997
    .line 1998
    .line 1999
    goto/16 :goto_31

    .line 2000
    .line 2001
    :cond_84
    move v9, v6

    .line 2002
    iget-object v1, v4, Lr0/I;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 2003
    .line 2004
    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 2005
    .line 2006
    .line 2007
    move-result v3

    .line 2008
    if-eqz v3, :cond_82

    .line 2009
    .line 2010
    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 2011
    .line 2012
    .line 2013
    move-result v1

    .line 2014
    if-eqz v1, :cond_82

    .line 2015
    .line 2016
    iget v1, v4, Lr0/I;->n:I

    .line 2017
    .line 2018
    if-ne v1, v0, :cond_85

    .line 2019
    .line 2020
    goto :goto_45

    .line 2021
    :cond_85
    const/16 v3, 0xc

    .line 2022
    .line 2023
    const/4 v5, 0x0

    .line 2024
    if-eq v1, v11, :cond_86

    .line 2025
    .line 2026
    invoke-static {v4, v1, v7, v5, v3}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 2027
    .line 2028
    .line 2029
    :cond_86
    iput v0, v4, Lr0/I;->n:I

    .line 2030
    .line 2031
    invoke-virtual {v12}, Landroid/view/View;->invalidate()V

    .line 2032
    .line 2033
    .line 2034
    const v1, 0x8000

    .line 2035
    .line 2036
    .line 2037
    invoke-static {v4, v0, v1, v5, v3}, Lr0/I;->A(Lr0/I;IILjava/lang/Integer;I)V

    .line 2038
    .line 2039
    .line 2040
    goto/16 :goto_31

    .line 2041
    .line 2042
    :cond_87
    :goto_46
    return v6

    :sswitch_data_0
    .sparse-switch
        0x10 -> :sswitch_b
        0x20 -> :sswitch_a
        0x1000 -> :sswitch_9
        0x2000 -> :sswitch_9
        0x8000 -> :sswitch_8
        0x10000 -> :sswitch_7
        0x40000 -> :sswitch_6
        0x80000 -> :sswitch_5
        0x100000 -> :sswitch_4
        0x200000 -> :sswitch_3
        0x1020036 -> :sswitch_2
        0x102003d -> :sswitch_1
        0x1020054 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x1020038
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1020046
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
