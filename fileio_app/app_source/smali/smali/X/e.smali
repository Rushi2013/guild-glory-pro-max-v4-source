.class public final synthetic LX/e;
.super LD1/g;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V
    .locals 7

    .line 1
    iput p7, p0, LX/e;->l:I

    move-object v0, p0

    move v1, p1

    move v2, p6

    move-object v3, p3

    move-object v4, p2

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v0 .. v6}, LD1/g;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 37

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LX/e;->l:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, LD1/c;->e:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lr0/w;

    .line 11
    .line 12
    invoke-virtual {v1}, Lr0/w;->x()LY/e;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    return-object v1

    .line 17
    :pswitch_0
    iget-object v1, v0, LD1/c;->e:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, Lr0/w;

    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/view/View;->isFocused()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/view/View;->hasFocus()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    :cond_0
    invoke-virtual {v1}, Landroid/view/ViewGroup;->clearFocus()V

    .line 34
    .line 35
    .line 36
    :cond_1
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 37
    .line 38
    return-object v1

    .line 39
    :pswitch_1
    iget-object v1, v0, LD1/c;->e:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v1, Landroid/view/View;

    .line 42
    .line 43
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 44
    .line 45
    const/16 v3, 0x1e

    .line 46
    .line 47
    if-lt v2, v3, :cond_2

    .line 48
    .line 49
    const/4 v3, 0x1

    .line 50
    invoke-static {v1, v3}, Lu0/g;->a(Landroid/view/View;I)V

    .line 51
    .line 52
    .line 53
    :cond_2
    const/16 v3, 0x1d

    .line 54
    .line 55
    const/4 v4, 0x0

    .line 56
    if-lt v2, v3, :cond_4

    .line 57
    .line 58
    invoke-static {v1}, Lu0/f;->a(Landroid/view/View;)Landroid/view/contentcapture/ContentCaptureSession;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    if-nez v2, :cond_3

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    new-instance v4, Lu0/d;

    .line 66
    .line 67
    invoke-direct {v4, v2, v1}, Lu0/d;-><init>(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/View;)V

    .line 68
    .line 69
    .line 70
    :cond_4
    :goto_0
    return-object v4

    .line 71
    :pswitch_2
    iget-object v1, v0, LD1/c;->e:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v1, Lb/F;

    .line 74
    .line 75
    invoke-virtual {v1}, Lb/F;->e()V

    .line 76
    .line 77
    .line 78
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 79
    .line 80
    return-object v1

    .line 81
    :pswitch_3
    iget-object v1, v0, LD1/c;->e:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v1, Lb/F;

    .line 84
    .line 85
    invoke-virtual {v1}, Lb/F;->e()V

    .line 86
    .line 87
    .line 88
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 89
    .line 90
    return-object v1

    .line 91
    :pswitch_4
    iget-object v1, v0, LD1/c;->e:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v1, Landroidx/compose/ui/focus/b;

    .line 94
    .line 95
    iget-object v2, v1, Landroidx/compose/ui/focus/b;->f:LX/t;

    .line 96
    .line 97
    invoke-virtual {v2}, LX/t;->x0()LX/s;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    sget-object v3, LX/s;->f:LX/s;

    .line 102
    .line 103
    if-ne v2, v3, :cond_5

    .line 104
    .line 105
    iget-object v1, v1, Landroidx/compose/ui/focus/b;->c:LX/e;

    .line 106
    .line 107
    invoke-virtual {v1}, LX/e;->invoke()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    :cond_5
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 111
    .line 112
    return-object v1

    .line 113
    :pswitch_5
    iget-object v1, v0, LD1/c;->e:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v1, LX/f;

    .line 116
    .line 117
    iget-object v2, v1, LX/f;->e:Lj/C;

    .line 118
    .line 119
    iget-object v3, v2, Lj/C;->b:[Ljava/lang/Object;

    .line 120
    .line 121
    iget-object v4, v2, Lj/C;->a:[J

    .line 122
    .line 123
    array-length v5, v4

    .line 124
    add-int/lit8 v5, v5, -0x2

    .line 125
    .line 126
    const-string v8, "visitChildren called on an unattached node"

    .line 127
    .line 128
    const/4 v13, 0x7

    .line 129
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    iget-object v6, v1, LX/f;->c:Lj/C;

    .line 135
    .line 136
    const/16 v14, 0x8

    .line 137
    .line 138
    const/16 v18, 0x0

    .line 139
    .line 140
    if-ltz v5, :cond_21

    .line 141
    .line 142
    move/from16 v7, v18

    .line 143
    .line 144
    :goto_1
    aget-wide v9, v4, v7

    .line 145
    .line 146
    not-long v11, v9

    .line 147
    shl-long/2addr v11, v13

    .line 148
    and-long/2addr v11, v9

    .line 149
    and-long/2addr v11, v15

    .line 150
    cmp-long v11, v11, v15

    .line 151
    .line 152
    if-eqz v11, :cond_20

    .line 153
    .line 154
    sub-int v11, v7, v5

    .line 155
    .line 156
    not-int v11, v11

    .line 157
    ushr-int/lit8 v11, v11, 0x1f

    .line 158
    .line 159
    rsub-int/lit8 v11, v11, 0x8

    .line 160
    .line 161
    move/from16 v12, v18

    .line 162
    .line 163
    :goto_2
    if-ge v12, v11, :cond_1f

    .line 164
    .line 165
    const-wide/16 v22, 0xff

    .line 166
    .line 167
    and-long v24, v9, v22

    .line 168
    .line 169
    const-wide/16 v20, 0x80

    .line 170
    .line 171
    cmp-long v24, v24, v20

    .line 172
    .line 173
    if-gez v24, :cond_1e

    .line 174
    .line 175
    shl-int/lit8 v24, v7, 0x3

    .line 176
    .line 177
    add-int v24, v24, v12

    .line 178
    .line 179
    aget-object v24, v3, v24

    .line 180
    .line 181
    check-cast v24, LX/n;

    .line 182
    .line 183
    move-object/from16 v15, v24

    .line 184
    .line 185
    check-cast v15, LS/p;

    .line 186
    .line 187
    iget-object v13, v15, LS/p;->d:LS/p;

    .line 188
    .line 189
    iget-boolean v14, v13, LS/p;->p:Z

    .line 190
    .line 191
    if-eqz v14, :cond_1c

    .line 192
    .line 193
    const/4 v14, 0x0

    .line 194
    :goto_3
    if-eqz v13, :cond_e

    .line 195
    .line 196
    instance-of v0, v13, LX/t;

    .line 197
    .line 198
    if-eqz v0, :cond_7

    .line 199
    .line 200
    check-cast v13, LX/t;

    .line 201
    .line 202
    invoke-virtual {v6, v13}, Lj/C;->a(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    :cond_6
    move-object/from16 v26, v3

    .line 206
    .line 207
    move-object/from16 v27, v4

    .line 208
    .line 209
    goto :goto_8

    .line 210
    :cond_7
    iget v0, v13, LS/p;->f:I

    .line 211
    .line 212
    and-int/lit16 v0, v0, 0x400

    .line 213
    .line 214
    if-eqz v0, :cond_6

    .line 215
    .line 216
    instance-of v0, v13, Lq0/m;

    .line 217
    .line 218
    if-eqz v0, :cond_6

    .line 219
    .line 220
    move-object v0, v13

    .line 221
    check-cast v0, Lq0/m;

    .line 222
    .line 223
    iget-object v0, v0, Lq0/m;->r:LS/p;

    .line 224
    .line 225
    move-object/from16 v26, v3

    .line 226
    .line 227
    move/from16 v3, v18

    .line 228
    .line 229
    :goto_4
    if-eqz v0, :cond_c

    .line 230
    .line 231
    move-object/from16 v27, v4

    .line 232
    .line 233
    iget v4, v0, LS/p;->f:I

    .line 234
    .line 235
    and-int/lit16 v4, v4, 0x400

    .line 236
    .line 237
    if-eqz v4, :cond_b

    .line 238
    .line 239
    add-int/lit8 v3, v3, 0x1

    .line 240
    .line 241
    const/4 v4, 0x1

    .line 242
    if-ne v3, v4, :cond_8

    .line 243
    .line 244
    move-object v13, v0

    .line 245
    goto :goto_6

    .line 246
    :cond_8
    if-nez v14, :cond_9

    .line 247
    .line 248
    new-instance v14, LI/d;

    .line 249
    .line 250
    move/from16 v28, v3

    .line 251
    .line 252
    const/16 v4, 0x10

    .line 253
    .line 254
    new-array v3, v4, [LS/p;

    .line 255
    .line 256
    invoke-direct {v14, v3}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    goto :goto_5

    .line 260
    :cond_9
    move/from16 v28, v3

    .line 261
    .line 262
    :goto_5
    if-eqz v13, :cond_a

    .line 263
    .line 264
    invoke-virtual {v14, v13}, LI/d;->b(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    const/4 v13, 0x0

    .line 268
    :cond_a
    invoke-virtual {v14, v0}, LI/d;->b(Ljava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    move/from16 v3, v28

    .line 272
    .line 273
    :cond_b
    :goto_6
    iget-object v0, v0, LS/p;->i:LS/p;

    .line 274
    .line 275
    move-object/from16 v4, v27

    .line 276
    .line 277
    goto :goto_4

    .line 278
    :cond_c
    move-object/from16 v27, v4

    .line 279
    .line 280
    const/4 v0, 0x1

    .line 281
    if-ne v3, v0, :cond_d

    .line 282
    .line 283
    :goto_7
    move-object/from16 v0, p0

    .line 284
    .line 285
    move-object/from16 v3, v26

    .line 286
    .line 287
    move-object/from16 v4, v27

    .line 288
    .line 289
    goto :goto_3

    .line 290
    :cond_d
    :goto_8
    invoke-static {v14}, Lq0/f;->f(LI/d;)LS/p;

    .line 291
    .line 292
    .line 293
    move-result-object v13

    .line 294
    goto :goto_7

    .line 295
    :cond_e
    move-object/from16 v26, v3

    .line 296
    .line 297
    move-object/from16 v27, v4

    .line 298
    .line 299
    iget-object v0, v15, LS/p;->d:LS/p;

    .line 300
    .line 301
    iget-boolean v3, v0, LS/p;->p:Z

    .line 302
    .line 303
    if-eqz v3, :cond_1b

    .line 304
    .line 305
    new-instance v3, LI/d;

    .line 306
    .line 307
    const/16 v4, 0x10

    .line 308
    .line 309
    new-array v13, v4, [LS/p;

    .line 310
    .line 311
    invoke-direct {v3, v13}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    iget-object v4, v0, LS/p;->i:LS/p;

    .line 315
    .line 316
    if-nez v4, :cond_f

    .line 317
    .line 318
    invoke-static {v3, v0}, Lq0/f;->b(LI/d;LS/p;)V

    .line 319
    .line 320
    .line 321
    goto :goto_9

    .line 322
    :cond_f
    invoke-virtual {v3, v4}, LI/d;->b(Ljava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    :cond_10
    :goto_9
    invoke-virtual {v3}, LI/d;->l()Z

    .line 326
    .line 327
    .line 328
    move-result v0

    .line 329
    if-eqz v0, :cond_1d

    .line 330
    .line 331
    iget v0, v3, LI/d;->f:I

    .line 332
    .line 333
    const/4 v4, 0x1

    .line 334
    sub-int/2addr v0, v4

    .line 335
    invoke-virtual {v3, v0}, LI/d;->n(I)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    check-cast v0, LS/p;

    .line 340
    .line 341
    iget v4, v0, LS/p;->g:I

    .line 342
    .line 343
    and-int/lit16 v4, v4, 0x400

    .line 344
    .line 345
    if-nez v4, :cond_11

    .line 346
    .line 347
    invoke-static {v3, v0}, Lq0/f;->b(LI/d;LS/p;)V

    .line 348
    .line 349
    .line 350
    goto :goto_9

    .line 351
    :cond_11
    :goto_a
    if-eqz v0, :cond_10

    .line 352
    .line 353
    iget v4, v0, LS/p;->f:I

    .line 354
    .line 355
    and-int/lit16 v4, v4, 0x400

    .line 356
    .line 357
    if-eqz v4, :cond_1a

    .line 358
    .line 359
    const/4 v4, 0x0

    .line 360
    :goto_b
    if-eqz v0, :cond_10

    .line 361
    .line 362
    instance-of v13, v0, LX/t;

    .line 363
    .line 364
    if-eqz v13, :cond_13

    .line 365
    .line 366
    check-cast v0, LX/t;

    .line 367
    .line 368
    invoke-virtual {v6, v0}, Lj/C;->a(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    :cond_12
    move-object/from16 v28, v3

    .line 372
    .line 373
    goto :goto_10

    .line 374
    :cond_13
    iget v13, v0, LS/p;->f:I

    .line 375
    .line 376
    and-int/lit16 v13, v13, 0x400

    .line 377
    .line 378
    if-eqz v13, :cond_12

    .line 379
    .line 380
    instance-of v13, v0, Lq0/m;

    .line 381
    .line 382
    if-eqz v13, :cond_12

    .line 383
    .line 384
    move-object v13, v0

    .line 385
    check-cast v13, Lq0/m;

    .line 386
    .line 387
    iget-object v13, v13, Lq0/m;->r:LS/p;

    .line 388
    .line 389
    move/from16 v14, v18

    .line 390
    .line 391
    :goto_c
    if-eqz v13, :cond_18

    .line 392
    .line 393
    iget v15, v13, LS/p;->f:I

    .line 394
    .line 395
    and-int/lit16 v15, v15, 0x400

    .line 396
    .line 397
    if-eqz v15, :cond_17

    .line 398
    .line 399
    add-int/lit8 v14, v14, 0x1

    .line 400
    .line 401
    const/4 v15, 0x1

    .line 402
    if-ne v14, v15, :cond_14

    .line 403
    .line 404
    move-object/from16 v28, v3

    .line 405
    .line 406
    move-object v0, v13

    .line 407
    goto :goto_e

    .line 408
    :cond_14
    if-nez v4, :cond_15

    .line 409
    .line 410
    new-instance v4, LI/d;

    .line 411
    .line 412
    move-object/from16 v28, v3

    .line 413
    .line 414
    const/16 v15, 0x10

    .line 415
    .line 416
    new-array v3, v15, [LS/p;

    .line 417
    .line 418
    invoke-direct {v4, v3}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 419
    .line 420
    .line 421
    goto :goto_d

    .line 422
    :cond_15
    move-object/from16 v28, v3

    .line 423
    .line 424
    :goto_d
    if-eqz v0, :cond_16

    .line 425
    .line 426
    invoke-virtual {v4, v0}, LI/d;->b(Ljava/lang/Object;)V

    .line 427
    .line 428
    .line 429
    const/4 v0, 0x0

    .line 430
    :cond_16
    invoke-virtual {v4, v13}, LI/d;->b(Ljava/lang/Object;)V

    .line 431
    .line 432
    .line 433
    goto :goto_e

    .line 434
    :cond_17
    move-object/from16 v28, v3

    .line 435
    .line 436
    :goto_e
    iget-object v13, v13, LS/p;->i:LS/p;

    .line 437
    .line 438
    move-object/from16 v3, v28

    .line 439
    .line 440
    goto :goto_c

    .line 441
    :cond_18
    move-object/from16 v28, v3

    .line 442
    .line 443
    const/4 v3, 0x1

    .line 444
    if-ne v14, v3, :cond_19

    .line 445
    .line 446
    :goto_f
    move-object/from16 v3, v28

    .line 447
    .line 448
    goto :goto_b

    .line 449
    :cond_19
    :goto_10
    invoke-static {v4}, Lq0/f;->f(LI/d;)LS/p;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    goto :goto_f

    .line 454
    :cond_1a
    move-object/from16 v28, v3

    .line 455
    .line 456
    iget-object v0, v0, LS/p;->i:LS/p;

    .line 457
    .line 458
    move-object/from16 v3, v28

    .line 459
    .line 460
    goto :goto_a

    .line 461
    :cond_1b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 462
    .line 463
    invoke-direct {v0, v8}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    throw v0

    .line 467
    :cond_1c
    move-object/from16 v26, v3

    .line 468
    .line 469
    move-object/from16 v27, v4

    .line 470
    .line 471
    :cond_1d
    const/16 v0, 0x8

    .line 472
    .line 473
    goto :goto_11

    .line 474
    :cond_1e
    move-object/from16 v26, v3

    .line 475
    .line 476
    move-object/from16 v27, v4

    .line 477
    .line 478
    move v0, v14

    .line 479
    :goto_11
    shr-long/2addr v9, v0

    .line 480
    add-int/lit8 v12, v12, 0x1

    .line 481
    .line 482
    move v14, v0

    .line 483
    move-object/from16 v3, v26

    .line 484
    .line 485
    move-object/from16 v4, v27

    .line 486
    .line 487
    const/4 v13, 0x7

    .line 488
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    move-object/from16 v0, p0

    .line 494
    .line 495
    goto/16 :goto_2

    .line 496
    .line 497
    :cond_1f
    move-object/from16 v26, v3

    .line 498
    .line 499
    move-object/from16 v27, v4

    .line 500
    .line 501
    move v0, v14

    .line 502
    if-ne v11, v0, :cond_21

    .line 503
    .line 504
    goto :goto_12

    .line 505
    :cond_20
    move-object/from16 v26, v3

    .line 506
    .line 507
    move-object/from16 v27, v4

    .line 508
    .line 509
    :goto_12
    if-eq v7, v5, :cond_21

    .line 510
    .line 511
    add-int/lit8 v7, v7, 0x1

    .line 512
    .line 513
    move-object/from16 v0, p0

    .line 514
    .line 515
    move-object/from16 v3, v26

    .line 516
    .line 517
    move-object/from16 v4, v27

    .line 518
    .line 519
    const/4 v13, 0x7

    .line 520
    const/16 v14, 0x8

    .line 521
    .line 522
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    goto/16 :goto_1

    .line 528
    .line 529
    :cond_21
    invoke-virtual {v2}, Lj/C;->b()V

    .line 530
    .line 531
    .line 532
    iget-object v0, v1, LX/f;->d:Lj/C;

    .line 533
    .line 534
    iget-object v3, v0, Lj/C;->b:[Ljava/lang/Object;

    .line 535
    .line 536
    iget-object v4, v0, Lj/C;->a:[J

    .line 537
    .line 538
    array-length v5, v4

    .line 539
    add-int/lit8 v5, v5, -0x2

    .line 540
    .line 541
    iget-object v7, v1, LX/f;->f:Lj/C;

    .line 542
    .line 543
    if-ltz v5, :cond_45

    .line 544
    .line 545
    move/from16 v9, v18

    .line 546
    .line 547
    :goto_13
    aget-wide v10, v4, v9

    .line 548
    .line 549
    not-long v12, v10

    .line 550
    const/4 v14, 0x7

    .line 551
    shl-long/2addr v12, v14

    .line 552
    and-long/2addr v12, v10

    .line 553
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    and-long/2addr v12, v14

    .line 559
    cmp-long v12, v12, v14

    .line 560
    .line 561
    if-eqz v12, :cond_44

    .line 562
    .line 563
    sub-int v12, v9, v5

    .line 564
    .line 565
    not-int v12, v12

    .line 566
    ushr-int/lit8 v12, v12, 0x1f

    .line 567
    .line 568
    const/16 v13, 0x8

    .line 569
    .line 570
    rsub-int/lit8 v14, v12, 0x8

    .line 571
    .line 572
    move/from16 v12, v18

    .line 573
    .line 574
    :goto_14
    if-ge v12, v14, :cond_43

    .line 575
    .line 576
    const-wide/16 v22, 0xff

    .line 577
    .line 578
    and-long v26, v10, v22

    .line 579
    .line 580
    const-wide/16 v20, 0x80

    .line 581
    .line 582
    cmp-long v13, v26, v20

    .line 583
    .line 584
    if-gez v13, :cond_42

    .line 585
    .line 586
    shl-int/lit8 v13, v9, 0x3

    .line 587
    .line 588
    add-int/2addr v13, v12

    .line 589
    aget-object v13, v3, v13

    .line 590
    .line 591
    check-cast v13, LX/c;

    .line 592
    .line 593
    move-object v15, v13

    .line 594
    check-cast v15, LS/p;

    .line 595
    .line 596
    move-object/from16 v26, v3

    .line 597
    .line 598
    iget-object v3, v15, LS/p;->d:LS/p;

    .line 599
    .line 600
    move-object/from16 v27, v4

    .line 601
    .line 602
    iget-boolean v4, v3, LS/p;->p:Z

    .line 603
    .line 604
    move-object/from16 v28, v3

    .line 605
    .line 606
    sget-object v3, LX/s;->f:LX/s;

    .line 607
    .line 608
    if-nez v4, :cond_22

    .line 609
    .line 610
    invoke-interface {v13, v3}, LX/c;->L(LX/s;)V

    .line 611
    .line 612
    .line 613
    move-object/from16 v36, v0

    .line 614
    .line 615
    move-object/from16 v34, v1

    .line 616
    .line 617
    move-object/from16 v33, v2

    .line 618
    .line 619
    goto/16 :goto_28

    .line 620
    .line 621
    :cond_22
    move/from16 v31, v18

    .line 622
    .line 623
    move-object/from16 v4, v28

    .line 624
    .line 625
    const/16 v28, 0x1

    .line 626
    .line 627
    const/16 v29, 0x0

    .line 628
    .line 629
    const/16 v30, 0x0

    .line 630
    .line 631
    :goto_15
    if-eqz v4, :cond_2d

    .line 632
    .line 633
    move-object/from16 v32, v3

    .line 634
    .line 635
    instance-of v3, v4, LX/t;

    .line 636
    .line 637
    if-eqz v3, :cond_25

    .line 638
    .line 639
    check-cast v4, LX/t;

    .line 640
    .line 641
    if-eqz v29, :cond_23

    .line 642
    .line 643
    const/16 v31, 0x1

    .line 644
    .line 645
    :cond_23
    invoke-virtual {v6, v4}, Lj/C;->c(Ljava/lang/Object;)Z

    .line 646
    .line 647
    .line 648
    move-result v3

    .line 649
    if-eqz v3, :cond_24

    .line 650
    .line 651
    invoke-virtual {v7, v4}, Lj/C;->a(Ljava/lang/Object;)Z

    .line 652
    .line 653
    .line 654
    move/from16 v28, v18

    .line 655
    .line 656
    :cond_24
    move-object/from16 v36, v0

    .line 657
    .line 658
    move-object/from16 v34, v1

    .line 659
    .line 660
    move-object/from16 v33, v2

    .line 661
    .line 662
    move-object/from16 v29, v4

    .line 663
    .line 664
    goto/16 :goto_1a

    .line 665
    .line 666
    :cond_25
    iget v3, v4, LS/p;->f:I

    .line 667
    .line 668
    and-int/lit16 v3, v3, 0x400

    .line 669
    .line 670
    if-eqz v3, :cond_2b

    .line 671
    .line 672
    instance-of v3, v4, Lq0/m;

    .line 673
    .line 674
    if-eqz v3, :cond_2b

    .line 675
    .line 676
    move-object v3, v4

    .line 677
    check-cast v3, Lq0/m;

    .line 678
    .line 679
    iget-object v3, v3, Lq0/m;->r:LS/p;

    .line 680
    .line 681
    move-object/from16 v33, v2

    .line 682
    .line 683
    move/from16 v2, v18

    .line 684
    .line 685
    :goto_16
    if-eqz v3, :cond_2a

    .line 686
    .line 687
    move-object/from16 v34, v1

    .line 688
    .line 689
    iget v1, v3, LS/p;->f:I

    .line 690
    .line 691
    and-int/lit16 v1, v1, 0x400

    .line 692
    .line 693
    if-eqz v1, :cond_29

    .line 694
    .line 695
    add-int/lit8 v2, v2, 0x1

    .line 696
    .line 697
    const/4 v1, 0x1

    .line 698
    if-ne v2, v1, :cond_26

    .line 699
    .line 700
    move-object/from16 v36, v0

    .line 701
    .line 702
    move-object v4, v3

    .line 703
    goto :goto_18

    .line 704
    :cond_26
    if-nez v30, :cond_27

    .line 705
    .line 706
    new-instance v1, LI/d;

    .line 707
    .line 708
    move-object/from16 v36, v0

    .line 709
    .line 710
    move/from16 v35, v2

    .line 711
    .line 712
    const/16 v2, 0x10

    .line 713
    .line 714
    new-array v0, v2, [LS/p;

    .line 715
    .line 716
    invoke-direct {v1, v0}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 717
    .line 718
    .line 719
    goto :goto_17

    .line 720
    :cond_27
    move-object/from16 v36, v0

    .line 721
    .line 722
    move/from16 v35, v2

    .line 723
    .line 724
    move-object/from16 v1, v30

    .line 725
    .line 726
    :goto_17
    if-eqz v4, :cond_28

    .line 727
    .line 728
    invoke-virtual {v1, v4}, LI/d;->b(Ljava/lang/Object;)V

    .line 729
    .line 730
    .line 731
    const/4 v4, 0x0

    .line 732
    :cond_28
    invoke-virtual {v1, v3}, LI/d;->b(Ljava/lang/Object;)V

    .line 733
    .line 734
    .line 735
    move-object/from16 v30, v1

    .line 736
    .line 737
    move/from16 v2, v35

    .line 738
    .line 739
    goto :goto_18

    .line 740
    :cond_29
    move-object/from16 v36, v0

    .line 741
    .line 742
    :goto_18
    iget-object v3, v3, LS/p;->i:LS/p;

    .line 743
    .line 744
    move-object/from16 v1, v34

    .line 745
    .line 746
    move-object/from16 v0, v36

    .line 747
    .line 748
    goto :goto_16

    .line 749
    :cond_2a
    move-object/from16 v36, v0

    .line 750
    .line 751
    move-object/from16 v34, v1

    .line 752
    .line 753
    const/4 v0, 0x1

    .line 754
    if-ne v2, v0, :cond_2c

    .line 755
    .line 756
    :goto_19
    move-object/from16 v3, v32

    .line 757
    .line 758
    move-object/from16 v2, v33

    .line 759
    .line 760
    move-object/from16 v1, v34

    .line 761
    .line 762
    move-object/from16 v0, v36

    .line 763
    .line 764
    goto/16 :goto_15

    .line 765
    .line 766
    :cond_2b
    move-object/from16 v36, v0

    .line 767
    .line 768
    move-object/from16 v34, v1

    .line 769
    .line 770
    move-object/from16 v33, v2

    .line 771
    .line 772
    :cond_2c
    :goto_1a
    invoke-static/range {v30 .. v30}, Lq0/f;->f(LI/d;)LS/p;

    .line 773
    .line 774
    .line 775
    move-result-object v4

    .line 776
    goto :goto_19

    .line 777
    :cond_2d
    move-object/from16 v36, v0

    .line 778
    .line 779
    move-object/from16 v34, v1

    .line 780
    .line 781
    move-object/from16 v33, v2

    .line 782
    .line 783
    move-object/from16 v32, v3

    .line 784
    .line 785
    iget-object v0, v15, LS/p;->d:LS/p;

    .line 786
    .line 787
    iget-boolean v1, v0, LS/p;->p:Z

    .line 788
    .line 789
    if-eqz v1, :cond_41

    .line 790
    .line 791
    new-instance v1, LI/d;

    .line 792
    .line 793
    const/16 v2, 0x10

    .line 794
    .line 795
    new-array v3, v2, [LS/p;

    .line 796
    .line 797
    invoke-direct {v1, v3}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 798
    .line 799
    .line 800
    iget-object v2, v0, LS/p;->i:LS/p;

    .line 801
    .line 802
    if-nez v2, :cond_2e

    .line 803
    .line 804
    invoke-static {v1, v0}, Lq0/f;->b(LI/d;LS/p;)V

    .line 805
    .line 806
    .line 807
    goto :goto_1b

    .line 808
    :cond_2e
    invoke-virtual {v1, v2}, LI/d;->b(Ljava/lang/Object;)V

    .line 809
    .line 810
    .line 811
    :goto_1b
    invoke-virtual {v1}, LI/d;->l()Z

    .line 812
    .line 813
    .line 814
    move-result v0

    .line 815
    if-eqz v0, :cond_3d

    .line 816
    .line 817
    iget v0, v1, LI/d;->f:I

    .line 818
    .line 819
    const/4 v2, 0x1

    .line 820
    sub-int/2addr v0, v2

    .line 821
    invoke-virtual {v1, v0}, LI/d;->n(I)Ljava/lang/Object;

    .line 822
    .line 823
    .line 824
    move-result-object v0

    .line 825
    check-cast v0, LS/p;

    .line 826
    .line 827
    iget v2, v0, LS/p;->g:I

    .line 828
    .line 829
    and-int/lit16 v2, v2, 0x400

    .line 830
    .line 831
    if-nez v2, :cond_30

    .line 832
    .line 833
    invoke-static {v1, v0}, Lq0/f;->b(LI/d;LS/p;)V

    .line 834
    .line 835
    .line 836
    :cond_2f
    move-object/from16 v17, v1

    .line 837
    .line 838
    const/4 v1, 0x1

    .line 839
    const/16 v15, 0x10

    .line 840
    .line 841
    goto/16 :goto_24

    .line 842
    .line 843
    :cond_30
    :goto_1c
    if-eqz v0, :cond_2f

    .line 844
    .line 845
    iget v2, v0, LS/p;->f:I

    .line 846
    .line 847
    and-int/lit16 v2, v2, 0x400

    .line 848
    .line 849
    if-eqz v2, :cond_3c

    .line 850
    .line 851
    const/4 v2, 0x0

    .line 852
    :goto_1d
    if-eqz v0, :cond_3b

    .line 853
    .line 854
    instance-of v3, v0, LX/t;

    .line 855
    .line 856
    if-eqz v3, :cond_34

    .line 857
    .line 858
    check-cast v0, LX/t;

    .line 859
    .line 860
    if-eqz v29, :cond_31

    .line 861
    .line 862
    const/16 v31, 0x1

    .line 863
    .line 864
    :cond_31
    invoke-virtual {v6, v0}, Lj/C;->c(Ljava/lang/Object;)Z

    .line 865
    .line 866
    .line 867
    move-result v3

    .line 868
    if-eqz v3, :cond_32

    .line 869
    .line 870
    invoke-virtual {v7, v0}, Lj/C;->a(Ljava/lang/Object;)Z

    .line 871
    .line 872
    .line 873
    move/from16 v28, v18

    .line 874
    .line 875
    :cond_32
    move-object/from16 v29, v0

    .line 876
    .line 877
    :cond_33
    move-object/from16 v17, v1

    .line 878
    .line 879
    const/4 v1, 0x1

    .line 880
    const/16 v15, 0x10

    .line 881
    .line 882
    goto :goto_23

    .line 883
    :cond_34
    iget v3, v0, LS/p;->f:I

    .line 884
    .line 885
    and-int/lit16 v3, v3, 0x400

    .line 886
    .line 887
    if-eqz v3, :cond_33

    .line 888
    .line 889
    instance-of v3, v0, Lq0/m;

    .line 890
    .line 891
    if-eqz v3, :cond_33

    .line 892
    .line 893
    move-object v3, v0

    .line 894
    check-cast v3, Lq0/m;

    .line 895
    .line 896
    iget-object v3, v3, Lq0/m;->r:LS/p;

    .line 897
    .line 898
    move/from16 v4, v18

    .line 899
    .line 900
    :goto_1e
    if-eqz v3, :cond_39

    .line 901
    .line 902
    iget v15, v3, LS/p;->f:I

    .line 903
    .line 904
    and-int/lit16 v15, v15, 0x400

    .line 905
    .line 906
    if-eqz v15, :cond_38

    .line 907
    .line 908
    add-int/lit8 v4, v4, 0x1

    .line 909
    .line 910
    const/4 v15, 0x1

    .line 911
    if-ne v4, v15, :cond_35

    .line 912
    .line 913
    move-object/from16 v17, v1

    .line 914
    .line 915
    move-object v0, v3

    .line 916
    :goto_1f
    const/16 v15, 0x10

    .line 917
    .line 918
    goto :goto_21

    .line 919
    :cond_35
    if-nez v2, :cond_36

    .line 920
    .line 921
    new-instance v2, LI/d;

    .line 922
    .line 923
    move-object/from16 v17, v1

    .line 924
    .line 925
    const/16 v15, 0x10

    .line 926
    .line 927
    new-array v1, v15, [LS/p;

    .line 928
    .line 929
    invoke-direct {v2, v1}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 930
    .line 931
    .line 932
    goto :goto_20

    .line 933
    :cond_36
    move-object/from16 v17, v1

    .line 934
    .line 935
    const/16 v15, 0x10

    .line 936
    .line 937
    :goto_20
    if-eqz v0, :cond_37

    .line 938
    .line 939
    invoke-virtual {v2, v0}, LI/d;->b(Ljava/lang/Object;)V

    .line 940
    .line 941
    .line 942
    const/4 v0, 0x0

    .line 943
    :cond_37
    invoke-virtual {v2, v3}, LI/d;->b(Ljava/lang/Object;)V

    .line 944
    .line 945
    .line 946
    goto :goto_21

    .line 947
    :cond_38
    move-object/from16 v17, v1

    .line 948
    .line 949
    goto :goto_1f

    .line 950
    :goto_21
    iget-object v3, v3, LS/p;->i:LS/p;

    .line 951
    .line 952
    move-object/from16 v1, v17

    .line 953
    .line 954
    goto :goto_1e

    .line 955
    :cond_39
    move-object/from16 v17, v1

    .line 956
    .line 957
    const/4 v1, 0x1

    .line 958
    const/16 v15, 0x10

    .line 959
    .line 960
    if-ne v4, v1, :cond_3a

    .line 961
    .line 962
    :goto_22
    move-object/from16 v1, v17

    .line 963
    .line 964
    goto :goto_1d

    .line 965
    :cond_3a
    :goto_23
    invoke-static {v2}, Lq0/f;->f(LI/d;)LS/p;

    .line 966
    .line 967
    .line 968
    move-result-object v0

    .line 969
    goto :goto_22

    .line 970
    :cond_3b
    const/16 v15, 0x10

    .line 971
    .line 972
    goto/16 :goto_1b

    .line 973
    .line 974
    :cond_3c
    move-object/from16 v17, v1

    .line 975
    .line 976
    const/4 v1, 0x1

    .line 977
    const/16 v15, 0x10

    .line 978
    .line 979
    iget-object v0, v0, LS/p;->i:LS/p;

    .line 980
    .line 981
    move-object/from16 v1, v17

    .line 982
    .line 983
    goto/16 :goto_1c

    .line 984
    .line 985
    :goto_24
    move-object/from16 v1, v17

    .line 986
    .line 987
    goto/16 :goto_1b

    .line 988
    .line 989
    :cond_3d
    const/4 v1, 0x1

    .line 990
    const/16 v15, 0x10

    .line 991
    .line 992
    if-eqz v28, :cond_40

    .line 993
    .line 994
    if-eqz v31, :cond_3e

    .line 995
    .line 996
    invoke-static {v13}, LX/d;->o(LX/c;)LX/s;

    .line 997
    .line 998
    .line 999
    move-result-object v0

    .line 1000
    goto :goto_26

    .line 1001
    :cond_3e
    if-eqz v29, :cond_3f

    .line 1002
    .line 1003
    invoke-virtual/range {v29 .. v29}, LX/t;->x0()LX/s;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v3

    .line 1007
    goto :goto_25

    .line 1008
    :cond_3f
    move-object/from16 v3, v32

    .line 1009
    .line 1010
    :goto_25
    move-object v0, v3

    .line 1011
    :goto_26
    invoke-interface {v13, v0}, LX/c;->L(LX/s;)V

    .line 1012
    .line 1013
    .line 1014
    :cond_40
    :goto_27
    const/16 v0, 0x8

    .line 1015
    .line 1016
    goto :goto_29

    .line 1017
    :cond_41
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1018
    .line 1019
    invoke-direct {v0, v8}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1020
    .line 1021
    .line 1022
    throw v0

    .line 1023
    :cond_42
    move-object/from16 v36, v0

    .line 1024
    .line 1025
    move-object/from16 v34, v1

    .line 1026
    .line 1027
    move-object/from16 v33, v2

    .line 1028
    .line 1029
    move-object/from16 v26, v3

    .line 1030
    .line 1031
    move-object/from16 v27, v4

    .line 1032
    .line 1033
    :goto_28
    const/4 v1, 0x1

    .line 1034
    const/16 v15, 0x10

    .line 1035
    .line 1036
    goto :goto_27

    .line 1037
    :goto_29
    shr-long/2addr v10, v0

    .line 1038
    add-int/lit8 v12, v12, 0x1

    .line 1039
    .line 1040
    move-object/from16 v3, v26

    .line 1041
    .line 1042
    move-object/from16 v4, v27

    .line 1043
    .line 1044
    move-object/from16 v2, v33

    .line 1045
    .line 1046
    move-object/from16 v1, v34

    .line 1047
    .line 1048
    move-object/from16 v0, v36

    .line 1049
    .line 1050
    goto/16 :goto_14

    .line 1051
    .line 1052
    :cond_43
    move-object/from16 v36, v0

    .line 1053
    .line 1054
    move-object/from16 v34, v1

    .line 1055
    .line 1056
    move-object/from16 v33, v2

    .line 1057
    .line 1058
    move-object/from16 v26, v3

    .line 1059
    .line 1060
    move-object/from16 v27, v4

    .line 1061
    .line 1062
    const/16 v0, 0x8

    .line 1063
    .line 1064
    const/4 v1, 0x1

    .line 1065
    const/16 v15, 0x10

    .line 1066
    .line 1067
    if-ne v14, v0, :cond_46

    .line 1068
    .line 1069
    goto :goto_2a

    .line 1070
    :cond_44
    move-object/from16 v36, v0

    .line 1071
    .line 1072
    move-object/from16 v34, v1

    .line 1073
    .line 1074
    move-object/from16 v33, v2

    .line 1075
    .line 1076
    move-object/from16 v26, v3

    .line 1077
    .line 1078
    move-object/from16 v27, v4

    .line 1079
    .line 1080
    const/4 v1, 0x1

    .line 1081
    const/16 v15, 0x10

    .line 1082
    .line 1083
    :goto_2a
    if-eq v9, v5, :cond_46

    .line 1084
    .line 1085
    add-int/lit8 v9, v9, 0x1

    .line 1086
    .line 1087
    move-object/from16 v3, v26

    .line 1088
    .line 1089
    move-object/from16 v4, v27

    .line 1090
    .line 1091
    move-object/from16 v2, v33

    .line 1092
    .line 1093
    move-object/from16 v1, v34

    .line 1094
    .line 1095
    move-object/from16 v0, v36

    .line 1096
    .line 1097
    goto/16 :goto_13

    .line 1098
    .line 1099
    :cond_45
    move-object/from16 v36, v0

    .line 1100
    .line 1101
    move-object/from16 v34, v1

    .line 1102
    .line 1103
    move-object/from16 v33, v2

    .line 1104
    .line 1105
    :cond_46
    invoke-virtual/range {v36 .. v36}, Lj/C;->b()V

    .line 1106
    .line 1107
    .line 1108
    iget-object v0, v6, Lj/C;->b:[Ljava/lang/Object;

    .line 1109
    .line 1110
    iget-object v1, v6, Lj/C;->a:[J

    .line 1111
    .line 1112
    array-length v2, v1

    .line 1113
    add-int/lit8 v2, v2, -0x2

    .line 1114
    .line 1115
    if-ltz v2, :cond_4b

    .line 1116
    .line 1117
    move/from16 v3, v18

    .line 1118
    .line 1119
    :goto_2b
    aget-wide v4, v1, v3

    .line 1120
    .line 1121
    not-long v8, v4

    .line 1122
    const/4 v10, 0x7

    .line 1123
    shl-long/2addr v8, v10

    .line 1124
    and-long/2addr v8, v4

    .line 1125
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    and-long/2addr v8, v11

    .line 1131
    cmp-long v8, v8, v11

    .line 1132
    .line 1133
    if-eqz v8, :cond_4a

    .line 1134
    .line 1135
    sub-int v8, v3, v2

    .line 1136
    .line 1137
    not-int v8, v8

    .line 1138
    ushr-int/lit8 v8, v8, 0x1f

    .line 1139
    .line 1140
    const/16 v9, 0x8

    .line 1141
    .line 1142
    rsub-int/lit8 v14, v8, 0x8

    .line 1143
    .line 1144
    move/from16 v8, v18

    .line 1145
    .line 1146
    :goto_2c
    if-ge v8, v14, :cond_49

    .line 1147
    .line 1148
    const-wide/16 v15, 0xff

    .line 1149
    .line 1150
    and-long v22, v4, v15

    .line 1151
    .line 1152
    const-wide/16 v19, 0x80

    .line 1153
    .line 1154
    cmp-long v9, v22, v19

    .line 1155
    .line 1156
    if-gez v9, :cond_48

    .line 1157
    .line 1158
    shl-int/lit8 v9, v3, 0x3

    .line 1159
    .line 1160
    add-int/2addr v9, v8

    .line 1161
    aget-object v9, v0, v9

    .line 1162
    .line 1163
    check-cast v9, LX/t;

    .line 1164
    .line 1165
    iget-boolean v13, v9, LS/p;->p:Z

    .line 1166
    .line 1167
    if-eqz v13, :cond_48

    .line 1168
    .line 1169
    invoke-virtual {v9}, LX/t;->x0()LX/s;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v13

    .line 1173
    invoke-virtual {v9}, LX/t;->A0()V

    .line 1174
    .line 1175
    .line 1176
    invoke-virtual {v9}, LX/t;->x0()LX/s;

    .line 1177
    .line 1178
    .line 1179
    move-result-object v10

    .line 1180
    if-ne v13, v10, :cond_47

    .line 1181
    .line 1182
    invoke-virtual {v7, v9}, Lj/C;->c(Ljava/lang/Object;)Z

    .line 1183
    .line 1184
    .line 1185
    move-result v10

    .line 1186
    if-eqz v10, :cond_48

    .line 1187
    .line 1188
    :cond_47
    invoke-static {v9}, LX/d;->A(LX/t;)V

    .line 1189
    .line 1190
    .line 1191
    :cond_48
    const/16 v9, 0x8

    .line 1192
    .line 1193
    shr-long/2addr v4, v9

    .line 1194
    add-int/lit8 v8, v8, 0x1

    .line 1195
    .line 1196
    const/4 v10, 0x7

    .line 1197
    goto :goto_2c

    .line 1198
    :cond_49
    const/16 v9, 0x8

    .line 1199
    .line 1200
    const-wide/16 v15, 0xff

    .line 1201
    .line 1202
    const-wide/16 v19, 0x80

    .line 1203
    .line 1204
    if-ne v14, v9, :cond_4b

    .line 1205
    .line 1206
    goto :goto_2d

    .line 1207
    :cond_4a
    const/16 v9, 0x8

    .line 1208
    .line 1209
    const-wide/16 v15, 0xff

    .line 1210
    .line 1211
    const-wide/16 v19, 0x80

    .line 1212
    .line 1213
    :goto_2d
    if-eq v3, v2, :cond_4b

    .line 1214
    .line 1215
    add-int/lit8 v3, v3, 0x1

    .line 1216
    .line 1217
    goto :goto_2b

    .line 1218
    :cond_4b
    invoke-virtual {v6}, Lj/C;->b()V

    .line 1219
    .line 1220
    .line 1221
    invoke-virtual {v7}, Lj/C;->b()V

    .line 1222
    .line 1223
    .line 1224
    move-object/from16 v1, v34

    .line 1225
    .line 1226
    iget-object v0, v1, LX/f;->b:LX/e;

    .line 1227
    .line 1228
    invoke-virtual {v0}, LX/e;->invoke()Ljava/lang/Object;

    .line 1229
    .line 1230
    .line 1231
    invoke-virtual/range {v33 .. v33}, Lj/C;->g()Z

    .line 1232
    .line 1233
    .line 1234
    move-result v0

    .line 1235
    if-eqz v0, :cond_4e

    .line 1236
    .line 1237
    invoke-virtual/range {v36 .. v36}, Lj/C;->g()Z

    .line 1238
    .line 1239
    .line 1240
    move-result v0

    .line 1241
    if-eqz v0, :cond_4d

    .line 1242
    .line 1243
    invoke-virtual {v6}, Lj/C;->g()Z

    .line 1244
    .line 1245
    .line 1246
    move-result v0

    .line 1247
    if-eqz v0, :cond_4c

    .line 1248
    .line 1249
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 1250
    .line 1251
    return-object v0

    .line 1252
    :cond_4c
    const-string v0, "Unprocessed FocusTarget nodes"

    .line 1253
    .line 1254
    invoke-static {v0}, LY/h;->I(Ljava/lang/String;)V

    .line 1255
    .line 1256
    .line 1257
    const/4 v0, 0x0

    .line 1258
    throw v0

    .line 1259
    :cond_4d
    const/4 v0, 0x0

    .line 1260
    const-string v1, "Unprocessed FocusEvent nodes"

    .line 1261
    .line 1262
    invoke-static {v1}, LY/h;->I(Ljava/lang/String;)V

    .line 1263
    .line 1264
    .line 1265
    throw v0

    .line 1266
    :cond_4e
    const/4 v0, 0x0

    .line 1267
    const-string v1, "Unprocessed FocusProperties nodes"

    .line 1268
    .line 1269
    invoke-static {v1}, LY/h;->I(Ljava/lang/String;)V

    .line 1270
    .line 1271
    .line 1272
    throw v0

    .line 1273
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
