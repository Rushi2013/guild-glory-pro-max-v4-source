.class public final LD/z;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LD/z;->e:I

    iput-object p2, p0, LD/z;->f:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(LD/D0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LD/z;->e:I

    sget-object v0, Lo1/c;->a:LO/o;

    .line 2
    iput-object p1, p0, LD/z;->f:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function2;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, LD/z;->e:I

    .line 3
    check-cast p1, LD1/j;

    iput-object p1, p0, LD/z;->f:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lr/H;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LD/z;->e:I

    sget-object v0, Lo1/c;->a:LO/o;

    .line 4
    iput-object p1, p0, LD/z;->f:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    const-wide/16 v4, 0xff

    .line 6
    .line 7
    const/16 v6, 0x8

    .line 8
    .line 9
    const-wide v7, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    const/4 v9, 0x7

    .line 15
    const/4 v10, 0x0

    .line 16
    const/4 v11, 0x2

    .line 17
    const/4 v12, 0x3

    .line 18
    const/4 v13, 0x0

    .line 19
    const/4 v14, 0x1

    .line 20
    iget v15, v1, LD/z;->e:I

    .line 21
    .line 22
    packed-switch v15, :pswitch_data_0

    .line 23
    .line 24
    .line 25
    move-object/from16 v2, p1

    .line 26
    .line 27
    check-cast v2, Landroid/graphics/RectF;

    .line 28
    .line 29
    check-cast v0, Landroid/graphics/RectF;

    .line 30
    .line 31
    invoke-static {v2}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {v0}, LZ/J;->D(Landroid/graphics/RectF;)LY/e;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v3, v1, LD/z;->f:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v3, LA/s;

    .line 42
    .line 43
    iget v3, v3, LA/s;->a:I

    .line 44
    .line 45
    packed-switch v3, :pswitch_data_1

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, LY/e;->a()J

    .line 49
    .line 50
    .line 51
    move-result-wide v2

    .line 52
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    invoke-static {v2, v3}, LY/c;->d(J)F

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    iget v5, v0, LY/e;->a:F

    .line 60
    .line 61
    cmpl-float v4, v4, v5

    .line 62
    .line 63
    if-ltz v4, :cond_0

    .line 64
    .line 65
    invoke-static {v2, v3}, LY/c;->d(J)F

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    iget v5, v0, LY/e;->c:F

    .line 70
    .line 71
    cmpg-float v4, v4, v5

    .line 72
    .line 73
    if-gez v4, :cond_0

    .line 74
    .line 75
    invoke-static {v2, v3}, LY/c;->e(J)F

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    iget v5, v0, LY/e;->b:F

    .line 80
    .line 81
    cmpl-float v4, v4, v5

    .line 82
    .line 83
    if-ltz v4, :cond_0

    .line 84
    .line 85
    invoke-static {v2, v3}, LY/c;->e(J)F

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    iget v0, v0, LY/e;->d:F

    .line 90
    .line 91
    cmpg-float v0, v2, v0

    .line 92
    .line 93
    if-gez v0, :cond_0

    .line 94
    .line 95
    move v13, v14

    .line 96
    goto :goto_0

    .line 97
    :pswitch_0
    invoke-virtual {v2, v0}, LY/e;->f(LY/e;)Z

    .line 98
    .line 99
    .line 100
    move-result v13

    .line 101
    :cond_0
    :goto_0
    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    return-object v0

    .line 106
    :pswitch_1
    move-object/from16 v2, p1

    .line 107
    .line 108
    check-cast v2, Lk0/s;

    .line 109
    .line 110
    check-cast v0, LY/c;

    .line 111
    .line 112
    iget-wide v2, v0, LY/c;->a:J

    .line 113
    .line 114
    iget-object v0, v1, LD/z;->f:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v0, Lw/Z;

    .line 117
    .line 118
    invoke-interface {v0, v2, v3}, Lw/Z;->d(J)V

    .line 119
    .line 120
    .line 121
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 122
    .line 123
    return-object v0

    .line 124
    :pswitch_2
    move-object/from16 v2, p1

    .line 125
    .line 126
    check-cast v2, LG/p;

    .line 127
    .line 128
    check-cast v0, Ljava/lang/Number;

    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    and-int/2addr v0, v12

    .line 135
    if-ne v0, v11, :cond_2

    .line 136
    .line 137
    invoke-virtual {v2}, LG/p;->B()Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-nez v0, :cond_1

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_1
    invoke-virtual {v2}, LG/p;->P()V

    .line 145
    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_2
    :goto_1
    iget-object v0, v1, LD/z;->f:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast v0, Lr0/a;

    .line 151
    .line 152
    invoke-virtual {v0, v13, v2}, Lr0/a;->a(ILG/p;)V

    .line 153
    .line 154
    .line 155
    :goto_2
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 156
    .line 157
    return-object v0

    .line 158
    :pswitch_3
    move-object/from16 v2, p1

    .line 159
    .line 160
    check-cast v2, LZ/p;

    .line 161
    .line 162
    check-cast v0, Lc0/b;

    .line 163
    .line 164
    iget-object v3, v1, LD/z;->f:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v3, Lq0/Z;

    .line 167
    .line 168
    iget-object v4, v3, Lq0/Z;->o:Lq0/D;

    .line 169
    .line 170
    invoke-virtual {v4}, Lq0/D;->E()Z

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    if-eqz v4, :cond_3

    .line 175
    .line 176
    iget-object v4, v3, Lq0/Z;->o:Lq0/D;

    .line 177
    .line 178
    invoke-static {v4}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    check-cast v4, Lr0/w;

    .line 183
    .line 184
    invoke-virtual {v4}, Lr0/w;->getSnapshotObserver()Lq0/h0;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    sget-object v5, Lq0/Z;->H:LZ/L;

    .line 189
    .line 190
    sget-object v5, Lq0/e;->h:Lq0/e;

    .line 191
    .line 192
    new-instance v6, Ln/o;

    .line 193
    .line 194
    invoke-direct {v6, v3, v2, v0, v12}, Ln/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v4, v3, v5, v6}, Lq0/h0;->a(Lq0/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 198
    .line 199
    .line 200
    iput-boolean v13, v3, Lq0/Z;->F:Z

    .line 201
    .line 202
    goto :goto_3

    .line 203
    :cond_3
    iput-boolean v14, v3, Lq0/Z;->F:Z

    .line 204
    .line 205
    :goto_3
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 206
    .line 207
    return-object v0

    .line 208
    :pswitch_4
    move-object/from16 v2, p1

    .line 209
    .line 210
    check-cast v2, Ljava/lang/Number;

    .line 211
    .line 212
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    check-cast v0, Ljava/lang/Number;

    .line 217
    .line 218
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    iget-object v3, v1, LD/z;->f:Ljava/lang/Object;

    .line 223
    .line 224
    check-cast v3, Lp/l0;

    .line 225
    .line 226
    invoke-virtual {v3}, LS/p;->k0()LM1/w;

    .line 227
    .line 228
    .line 229
    move-result-object v4

    .line 230
    new-instance v5, Lp/j0;

    .line 231
    .line 232
    invoke-direct {v5, v3, v2, v0, v10}, Lp/j0;-><init>(Lp/l0;FFLv1/d;)V

    .line 233
    .line 234
    .line 235
    invoke-static {v4, v10, v13, v5, v12}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 236
    .line 237
    .line 238
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 239
    .line 240
    return-object v0

    .line 241
    :pswitch_5
    move-object/from16 v2, p1

    .line 242
    .line 243
    check-cast v2, Ll/u;

    .line 244
    .line 245
    check-cast v0, Ll/u;

    .line 246
    .line 247
    sget-object v3, Ll/u;->f:Ll/u;

    .line 248
    .line 249
    if-ne v2, v3, :cond_4

    .line 250
    .line 251
    if-ne v0, v3, :cond_4

    .line 252
    .line 253
    iget-object v0, v1, LD/z;->f:Ljava/lang/Object;

    .line 254
    .line 255
    check-cast v0, Ll/E;

    .line 256
    .line 257
    iget-object v0, v0, Ll/E;->a:Ll/L;

    .line 258
    .line 259
    iget-boolean v0, v0, Ll/L;->b:Z

    .line 260
    .line 261
    if-nez v0, :cond_4

    .line 262
    .line 263
    move v13, v14

    .line 264
    :cond_4
    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    return-object v0

    .line 269
    :pswitch_6
    move-object/from16 v2, p1

    .line 270
    .line 271
    check-cast v2, LS/q;

    .line 272
    .line 273
    check-cast v0, LS/o;

    .line 274
    .line 275
    instance-of v3, v0, LS/l;

    .line 276
    .line 277
    if-eqz v3, :cond_5

    .line 278
    .line 279
    check-cast v0, LS/l;

    .line 280
    .line 281
    iget-object v0, v0, LS/l;->b:LD1/j;

    .line 282
    .line 283
    invoke-static {v12, v0}, LD1/w;->d(ILjava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    sget-object v3, LS/n;->a:LS/n;

    .line 287
    .line 288
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 289
    .line 290
    .line 291
    move-result-object v4

    .line 292
    iget-object v5, v1, LD/z;->f:Ljava/lang/Object;

    .line 293
    .line 294
    check-cast v5, LG/p;

    .line 295
    .line 296
    invoke-interface {v0, v3, v5, v4}, Lkotlin/jvm/functions/Function3;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    check-cast v0, LS/q;

    .line 301
    .line 302
    invoke-static {v5, v0}, LS/a;->c(LG/p;LS/q;)LS/q;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    :cond_5
    invoke-interface {v2, v0}, LS/q;->i(LS/q;)LS/q;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    return-object v0

    .line 311
    :pswitch_7
    move-object/from16 v2, p1

    .line 312
    .line 313
    check-cast v2, Ljava/lang/Number;

    .line 314
    .line 315
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 316
    .line 317
    .line 318
    move-result v2

    .line 319
    check-cast v0, Lv1/g;

    .line 320
    .line 321
    invoke-interface {v0}, Lv1/g;->getKey()Lv1/h;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    iget-object v4, v1, LD/z;->f:Ljava/lang/Object;

    .line 326
    .line 327
    check-cast v4, LQ1/t;

    .line 328
    .line 329
    iget-object v4, v4, LQ1/t;->h:Lv1/i;

    .line 330
    .line 331
    invoke-interface {v4, v3}, Lv1/i;->j(Lv1/h;)Lv1/g;

    .line 332
    .line 333
    .line 334
    move-result-object v4

    .line 335
    sget-object v5, LM1/t;->e:LM1/t;

    .line 336
    .line 337
    if-eq v3, v5, :cond_7

    .line 338
    .line 339
    if-eq v0, v4, :cond_6

    .line 340
    .line 341
    const/high16 v0, -0x80000000

    .line 342
    .line 343
    goto :goto_4

    .line 344
    :cond_6
    add-int/lit8 v0, v2, 0x1

    .line 345
    .line 346
    :goto_4
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    goto :goto_9

    .line 351
    :cond_7
    check-cast v4, LM1/U;

    .line 352
    .line 353
    check-cast v0, LM1/U;

    .line 354
    .line 355
    :goto_5
    if-nez v0, :cond_8

    .line 356
    .line 357
    goto :goto_7

    .line 358
    :cond_8
    if-ne v0, v4, :cond_9

    .line 359
    .line 360
    :goto_6
    move-object v10, v0

    .line 361
    goto :goto_7

    .line 362
    :cond_9
    instance-of v3, v0, LR1/r;

    .line 363
    .line 364
    if-nez v3, :cond_c

    .line 365
    .line 366
    goto :goto_6

    .line 367
    :goto_7
    if-ne v10, v4, :cond_b

    .line 368
    .line 369
    if-nez v4, :cond_a

    .line 370
    .line 371
    goto :goto_8

    .line 372
    :cond_a
    add-int/2addr v2, v14

    .line 373
    :goto_8
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    :goto_9
    return-object v0

    .line 378
    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 379
    .line 380
    new-instance v2, Ljava/lang/StringBuilder;

    .line 381
    .line 382
    const-string v3, "Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of "

    .line 383
    .line 384
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 388
    .line 389
    .line 390
    const-string v3, ", expected child of "

    .line 391
    .line 392
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 393
    .line 394
    .line 395
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 396
    .line 397
    .line 398
    const-string v3, ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use \'channelFlow\' builder instead of \'flow\'"

    .line 399
    .line 400
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 401
    .line 402
    .line 403
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v2

    .line 407
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v2

    .line 411
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    throw v0

    .line 415
    :cond_c
    invoke-interface {v0}, LM1/U;->getParent()LM1/U;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    goto :goto_5

    .line 420
    :pswitch_8
    move-object/from16 v2, p1

    .line 421
    .line 422
    check-cast v2, Ljava/util/Set;

    .line 423
    .line 424
    check-cast v0, LQ/i;

    .line 425
    .line 426
    :goto_a
    iget-object v0, v1, LD/z;->f:Ljava/lang/Object;

    .line 427
    .line 428
    check-cast v0, LQ/v;

    .line 429
    .line 430
    iget-object v3, v0, LQ/v;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 431
    .line 432
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v4

    .line 436
    if-nez v4, :cond_d

    .line 437
    .line 438
    move-object v5, v2

    .line 439
    check-cast v5, Ljava/util/Collection;

    .line 440
    .line 441
    goto :goto_b

    .line 442
    :cond_d
    instance-of v5, v4, Ljava/util/Set;

    .line 443
    .line 444
    if-eqz v5, :cond_e

    .line 445
    .line 446
    new-array v5, v11, [Ljava/util/Set;

    .line 447
    .line 448
    aput-object v4, v5, v13

    .line 449
    .line 450
    aput-object v2, v5, v14

    .line 451
    .line 452
    invoke-static {v5}, Ls1/m;->H([Ljava/lang/Object;)Ljava/util/List;

    .line 453
    .line 454
    .line 455
    move-result-object v5

    .line 456
    goto :goto_b

    .line 457
    :cond_e
    instance-of v5, v4, Ljava/util/List;

    .line 458
    .line 459
    if-eqz v5, :cond_12

    .line 460
    .line 461
    move-object v5, v4

    .line 462
    check-cast v5, Ljava/util/Collection;

    .line 463
    .line 464
    invoke-static {v2}, LY/f;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 465
    .line 466
    .line 467
    move-result-object v6

    .line 468
    invoke-static {v5, v6}, Ls1/l;->Y(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 469
    .line 470
    .line 471
    move-result-object v5

    .line 472
    :cond_f
    :goto_b
    invoke-virtual {v3, v4, v5}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    move-result v6

    .line 476
    if-eqz v6, :cond_11

    .line 477
    .line 478
    invoke-static {v0}, LQ/v;->a(LQ/v;)Z

    .line 479
    .line 480
    .line 481
    move-result v2

    .line 482
    if-eqz v2, :cond_10

    .line 483
    .line 484
    new-instance v2, LA/K;

    .line 485
    .line 486
    const/16 v3, 0xb

    .line 487
    .line 488
    invoke-direct {v2, v3, v0}, LA/K;-><init>(ILjava/lang/Object;)V

    .line 489
    .line 490
    .line 491
    iget-object v0, v0, LQ/v;->a:LD1/j;

    .line 492
    .line 493
    invoke-interface {v0, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    :cond_10
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 497
    .line 498
    return-object v0

    .line 499
    :cond_11
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 500
    .line 501
    .line 502
    move-result-object v6

    .line 503
    if-eq v6, v4, :cond_f

    .line 504
    .line 505
    goto :goto_a

    .line 506
    :cond_12
    const-string v0, "Unexpected notification"

    .line 507
    .line 508
    invoke-static {v0}, LG/d;->v(Ljava/lang/String;)V

    .line 509
    .line 510
    .line 511
    throw v10

    .line 512
    :pswitch_9
    move-object/from16 v2, p1

    .line 513
    .line 514
    check-cast v2, LP/b;

    .line 515
    .line 516
    iget-object v3, v1, LD/z;->f:Ljava/lang/Object;

    .line 517
    .line 518
    check-cast v3, LD1/j;

    .line 519
    .line 520
    invoke-interface {v3, v2, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v0

    .line 524
    check-cast v0, Ljava/util/List;

    .line 525
    .line 526
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 527
    .line 528
    .line 529
    move-result v3

    .line 530
    :goto_c
    if-ge v13, v3, :cond_15

    .line 531
    .line 532
    invoke-interface {v0, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v4

    .line 536
    if-eqz v4, :cond_14

    .line 537
    .line 538
    iget-object v5, v2, LP/b;->e:LP/k;

    .line 539
    .line 540
    if-eqz v5, :cond_14

    .line 541
    .line 542
    invoke-interface {v5, v4}, LP/k;->b(Ljava/lang/Object;)Z

    .line 543
    .line 544
    .line 545
    move-result v4

    .line 546
    if-eqz v4, :cond_13

    .line 547
    .line 548
    goto :goto_d

    .line 549
    :cond_13
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 550
    .line 551
    const-string v2, "item can\'t be saved"

    .line 552
    .line 553
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 554
    .line 555
    .line 556
    throw v0

    .line 557
    :cond_14
    :goto_d
    add-int/2addr v13, v14

    .line 558
    goto :goto_c

    .line 559
    :cond_15
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 560
    .line 561
    .line 562
    move-result v2

    .line 563
    if-nez v2, :cond_16

    .line 564
    .line 565
    new-instance v10, Ljava/util/ArrayList;

    .line 566
    .line 567
    invoke-direct {v10, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 568
    .line 569
    .line 570
    :cond_16
    return-object v10

    .line 571
    :pswitch_a
    move-object/from16 v10, p1

    .line 572
    .line 573
    check-cast v10, Ljava/util/Set;

    .line 574
    .line 575
    check-cast v0, LQ/i;

    .line 576
    .line 577
    instance-of v0, v10, LI/f;

    .line 578
    .line 579
    const/4 v15, 0x4

    .line 580
    if-eqz v0, :cond_1a

    .line 581
    .line 582
    move-object v0, v10

    .line 583
    check-cast v0, LI/f;

    .line 584
    .line 585
    iget-object v0, v0, LI/f;->d:Lj/C;

    .line 586
    .line 587
    iget-object v13, v0, Lj/C;->b:[Ljava/lang/Object;

    .line 588
    .line 589
    iget-object v0, v0, Lj/C;->a:[J

    .line 590
    .line 591
    array-length v14, v0

    .line 592
    sub-int/2addr v14, v11

    .line 593
    if-ltz v14, :cond_1e

    .line 594
    .line 595
    move-object/from16 p1, v13

    .line 596
    .line 597
    const/4 v11, 0x0

    .line 598
    :goto_e
    aget-wide v12, v0, v11

    .line 599
    .line 600
    not-long v2, v12

    .line 601
    shl-long/2addr v2, v9

    .line 602
    and-long/2addr v2, v12

    .line 603
    and-long/2addr v2, v7

    .line 604
    cmp-long v2, v2, v7

    .line 605
    .line 606
    if-eqz v2, :cond_19

    .line 607
    .line 608
    sub-int v2, v11, v14

    .line 609
    .line 610
    not-int v2, v2

    .line 611
    ushr-int/lit8 v2, v2, 0x1f

    .line 612
    .line 613
    rsub-int/lit8 v2, v2, 0x8

    .line 614
    .line 615
    const/4 v3, 0x0

    .line 616
    :goto_f
    if-ge v3, v2, :cond_18

    .line 617
    .line 618
    and-long v19, v12, v4

    .line 619
    .line 620
    const-wide/16 v17, 0x80

    .line 621
    .line 622
    cmp-long v19, v19, v17

    .line 623
    .line 624
    if-gez v19, :cond_17

    .line 625
    .line 626
    const/16 v16, 0x3

    .line 627
    .line 628
    shl-int/lit8 v19, v11, 0x3

    .line 629
    .line 630
    add-int v19, v19, v3

    .line 631
    .line 632
    aget-object v4, p1, v19

    .line 633
    .line 634
    instance-of v5, v4, LQ/y;

    .line 635
    .line 636
    if-eqz v5, :cond_1d

    .line 637
    .line 638
    check-cast v4, LQ/y;

    .line 639
    .line 640
    invoke-virtual {v4, v15}, LQ/y;->e(I)Z

    .line 641
    .line 642
    .line 643
    move-result v4

    .line 644
    if-eqz v4, :cond_17

    .line 645
    .line 646
    goto :goto_11

    .line 647
    :cond_17
    shr-long/2addr v12, v6

    .line 648
    const/4 v4, 0x1

    .line 649
    add-int/2addr v3, v4

    .line 650
    const-wide/16 v4, 0xff

    .line 651
    .line 652
    goto :goto_f

    .line 653
    :cond_18
    const/4 v4, 0x1

    .line 654
    if-ne v2, v6, :cond_1e

    .line 655
    .line 656
    goto :goto_10

    .line 657
    :cond_19
    const/4 v4, 0x1

    .line 658
    :goto_10
    if-eq v11, v14, :cond_1e

    .line 659
    .line 660
    add-int/2addr v11, v4

    .line 661
    const-wide/16 v4, 0xff

    .line 662
    .line 663
    goto :goto_e

    .line 664
    :cond_1a
    move-object v0, v10

    .line 665
    check-cast v0, Ljava/lang/Iterable;

    .line 666
    .line 667
    instance-of v2, v0, Ljava/util/Collection;

    .line 668
    .line 669
    if-eqz v2, :cond_1b

    .line 670
    .line 671
    move-object v2, v0

    .line 672
    check-cast v2, Ljava/util/Collection;

    .line 673
    .line 674
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 675
    .line 676
    .line 677
    move-result v2

    .line 678
    if-eqz v2, :cond_1b

    .line 679
    .line 680
    goto :goto_12

    .line 681
    :cond_1b
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 682
    .line 683
    .line 684
    move-result-object v0

    .line 685
    :cond_1c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 686
    .line 687
    .line 688
    move-result v2

    .line 689
    if-eqz v2, :cond_1e

    .line 690
    .line 691
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 692
    .line 693
    .line 694
    move-result-object v2

    .line 695
    instance-of v3, v2, LQ/y;

    .line 696
    .line 697
    if-eqz v3, :cond_1d

    .line 698
    .line 699
    check-cast v2, LQ/y;

    .line 700
    .line 701
    invoke-virtual {v2, v15}, LQ/y;->e(I)Z

    .line 702
    .line 703
    .line 704
    move-result v2

    .line 705
    if-eqz v2, :cond_1c

    .line 706
    .line 707
    :cond_1d
    :goto_11
    iget-object v0, v1, LD/z;->f:Ljava/lang/Object;

    .line 708
    .line 709
    check-cast v0, LO1/b;

    .line 710
    .line 711
    invoke-interface {v0, v10}, LO1/q;->m(Ljava/lang/Object;)Ljava/lang/Object;

    .line 712
    .line 713
    .line 714
    :cond_1e
    :goto_12
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 715
    .line 716
    return-object v0

    .line 717
    :pswitch_b
    move-object/from16 v2, p1

    .line 718
    .line 719
    check-cast v2, Ljava/util/Set;

    .line 720
    .line 721
    check-cast v0, LQ/i;

    .line 722
    .line 723
    iget-object v0, v1, LD/z;->f:Ljava/lang/Object;

    .line 724
    .line 725
    check-cast v0, LG/z0;

    .line 726
    .line 727
    iget-object v3, v0, LG/z0;->b:Ljava/lang/Object;

    .line 728
    .line 729
    monitor-enter v3

    .line 730
    :try_start_0
    iget-object v4, v0, LG/z0;->r:LP1/G;

    .line 731
    .line 732
    invoke-virtual {v4}, LP1/G;->getValue()Ljava/lang/Object;

    .line 733
    .line 734
    .line 735
    move-result-object v4

    .line 736
    check-cast v4, LG/t0;

    .line 737
    .line 738
    sget-object v5, LG/t0;->h:LG/t0;

    .line 739
    .line 740
    invoke-virtual {v4, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 741
    .line 742
    .line 743
    move-result v4

    .line 744
    if-ltz v4, :cond_26

    .line 745
    .line 746
    iget-object v4, v0, LG/z0;->g:Lj/C;

    .line 747
    .line 748
    instance-of v5, v2, LI/f;

    .line 749
    .line 750
    if-eqz v5, :cond_23

    .line 751
    .line 752
    check-cast v2, LI/f;

    .line 753
    .line 754
    iget-object v2, v2, LI/f;->d:Lj/C;

    .line 755
    .line 756
    iget-object v5, v2, Lj/C;->b:[Ljava/lang/Object;

    .line 757
    .line 758
    iget-object v2, v2, Lj/C;->a:[J

    .line 759
    .line 760
    array-length v10, v2

    .line 761
    sub-int/2addr v10, v11

    .line 762
    if-ltz v10, :cond_25

    .line 763
    .line 764
    const/4 v11, 0x0

    .line 765
    :goto_13
    aget-wide v12, v2, v11

    .line 766
    .line 767
    not-long v14, v12

    .line 768
    shl-long/2addr v14, v9

    .line 769
    and-long/2addr v14, v12

    .line 770
    and-long/2addr v14, v7

    .line 771
    cmp-long v14, v14, v7

    .line 772
    .line 773
    if-eqz v14, :cond_22

    .line 774
    .line 775
    sub-int v14, v11, v10

    .line 776
    .line 777
    not-int v14, v14

    .line 778
    ushr-int/lit8 v14, v14, 0x1f

    .line 779
    .line 780
    rsub-int/lit8 v14, v14, 0x8

    .line 781
    .line 782
    const/4 v15, 0x0

    .line 783
    :goto_14
    if-ge v15, v14, :cond_21

    .line 784
    .line 785
    const-wide/16 v19, 0xff

    .line 786
    .line 787
    and-long v21, v12, v19

    .line 788
    .line 789
    const-wide/16 v17, 0x80

    .line 790
    .line 791
    cmp-long v21, v21, v17

    .line 792
    .line 793
    if-gez v21, :cond_20

    .line 794
    .line 795
    const/16 v16, 0x3

    .line 796
    .line 797
    shl-int/lit8 v21, v11, 0x3

    .line 798
    .line 799
    add-int v21, v21, v15

    .line 800
    .line 801
    aget-object v7, v5, v21

    .line 802
    .line 803
    instance-of v8, v7, LQ/y;

    .line 804
    .line 805
    if-eqz v8, :cond_1f

    .line 806
    .line 807
    move-object v8, v7

    .line 808
    check-cast v8, LQ/y;

    .line 809
    .line 810
    const/4 v9, 0x1

    .line 811
    invoke-virtual {v8, v9}, LQ/y;->e(I)Z

    .line 812
    .line 813
    .line 814
    move-result v8

    .line 815
    if-nez v8, :cond_1f

    .line 816
    .line 817
    goto :goto_15

    .line 818
    :catchall_0
    move-exception v0

    .line 819
    goto :goto_18

    .line 820
    :cond_1f
    invoke-virtual {v4, v7}, Lj/C;->a(Ljava/lang/Object;)Z

    .line 821
    .line 822
    .line 823
    :cond_20
    :goto_15
    shr-long/2addr v12, v6

    .line 824
    const/4 v7, 0x1

    .line 825
    add-int/2addr v15, v7

    .line 826
    const-wide v7, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    const/4 v9, 0x7

    .line 832
    goto :goto_14

    .line 833
    :cond_21
    const/4 v7, 0x1

    .line 834
    const-wide/16 v17, 0x80

    .line 835
    .line 836
    const-wide/16 v19, 0xff

    .line 837
    .line 838
    if-ne v14, v6, :cond_25

    .line 839
    .line 840
    goto :goto_16

    .line 841
    :cond_22
    const/4 v7, 0x1

    .line 842
    const-wide/16 v17, 0x80

    .line 843
    .line 844
    const-wide/16 v19, 0xff

    .line 845
    .line 846
    :goto_16
    if-eq v11, v10, :cond_25

    .line 847
    .line 848
    add-int/2addr v11, v7

    .line 849
    const-wide v7, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    const/4 v9, 0x7

    .line 855
    goto :goto_13

    .line 856
    :cond_23
    check-cast v2, Ljava/lang/Iterable;

    .line 857
    .line 858
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 859
    .line 860
    .line 861
    move-result-object v2

    .line 862
    :goto_17
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 863
    .line 864
    .line 865
    move-result v5

    .line 866
    if-eqz v5, :cond_25

    .line 867
    .line 868
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 869
    .line 870
    .line 871
    move-result-object v5

    .line 872
    instance-of v6, v5, LQ/y;

    .line 873
    .line 874
    if-eqz v6, :cond_24

    .line 875
    .line 876
    move-object v6, v5

    .line 877
    check-cast v6, LQ/y;

    .line 878
    .line 879
    const/4 v7, 0x1

    .line 880
    invoke-virtual {v6, v7}, LQ/y;->e(I)Z

    .line 881
    .line 882
    .line 883
    move-result v6

    .line 884
    if-nez v6, :cond_24

    .line 885
    .line 886
    goto :goto_17

    .line 887
    :cond_24
    invoke-virtual {v4, v5}, Lj/C;->a(Ljava/lang/Object;)Z

    .line 888
    .line 889
    .line 890
    goto :goto_17

    .line 891
    :cond_25
    invoke-virtual {v0}, LG/z0;->t()LM1/e;

    .line 892
    .line 893
    .line 894
    move-result-object v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 895
    :cond_26
    monitor-exit v3

    .line 896
    if-eqz v10, :cond_27

    .line 897
    .line 898
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 899
    .line 900
    check-cast v10, LM1/f;

    .line 901
    .line 902
    invoke-virtual {v10, v0}, LM1/f;->r(Ljava/lang/Object;)V

    .line 903
    .line 904
    .line 905
    :cond_27
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 906
    .line 907
    return-object v0

    .line 908
    :goto_18
    monitor-exit v3

    .line 909
    throw v0

    .line 910
    :pswitch_c
    move-object/from16 v2, p1

    .line 911
    .line 912
    check-cast v2, LG/p;

    .line 913
    .line 914
    check-cast v0, Ljava/lang/Number;

    .line 915
    .line 916
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 917
    .line 918
    .line 919
    move-result v0

    .line 920
    const/4 v3, 0x3

    .line 921
    and-int/2addr v0, v3

    .line 922
    if-ne v0, v11, :cond_29

    .line 923
    .line 924
    invoke-virtual {v2}, LG/p;->B()Z

    .line 925
    .line 926
    .line 927
    move-result v0

    .line 928
    if-nez v0, :cond_28

    .line 929
    .line 930
    goto :goto_19

    .line 931
    :cond_28
    invoke-virtual {v2}, LG/p;->P()V

    .line 932
    .line 933
    .line 934
    goto :goto_1a

    .line 935
    :cond_29
    :goto_19
    iget-object v0, v1, LD/z;->f:Ljava/lang/Object;

    .line 936
    .line 937
    check-cast v0, LD/D0;

    .line 938
    .line 939
    iget-object v0, v0, LD/D0;->j:Lz0/G;

    .line 940
    .line 941
    sget-object v3, Lo1/c;->a:LO/o;

    .line 942
    .line 943
    const/4 v4, 0x0

    .line 944
    invoke-static {v0, v3, v2, v4}, LD/C0;->a(Lz0/G;LO/o;LG/p;I)V

    .line 945
    .line 946
    .line 947
    :goto_1a
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 948
    .line 949
    return-object v0

    .line 950
    :pswitch_d
    move-object/from16 v2, p1

    .line 951
    .line 952
    check-cast v2, LG/p;

    .line 953
    .line 954
    check-cast v0, Ljava/lang/Number;

    .line 955
    .line 956
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 957
    .line 958
    .line 959
    move-result v0

    .line 960
    const/4 v3, 0x3

    .line 961
    and-int/2addr v0, v3

    .line 962
    if-ne v0, v11, :cond_2b

    .line 963
    .line 964
    invoke-virtual {v2}, LG/p;->B()Z

    .line 965
    .line 966
    .line 967
    move-result v0

    .line 968
    if-nez v0, :cond_2a

    .line 969
    .line 970
    goto :goto_1b

    .line 971
    :cond_2a
    invoke-virtual {v2}, LG/p;->P()V

    .line 972
    .line 973
    .line 974
    goto :goto_1d

    .line 975
    :cond_2b
    :goto_1b
    sget v0, LD/u;->b:F

    .line 976
    .line 977
    sget v3, LD/u;->c:F

    .line 978
    .line 979
    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/b;->c(FF)LS/q;

    .line 980
    .line 981
    .line 982
    move-result-object v0

    .line 983
    iget-object v3, v1, LD/z;->f:Ljava/lang/Object;

    .line 984
    .line 985
    check-cast v3, Lr/H;

    .line 986
    .line 987
    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/b;->h(LS/q;Lr/H;)LS/q;

    .line 988
    .line 989
    .line 990
    move-result-object v0

    .line 991
    sget-object v3, Lr/j;->d:Lr/e;

    .line 992
    .line 993
    sget-object v4, LS/b;->n:LS/h;

    .line 994
    .line 995
    const/16 v5, 0x36

    .line 996
    .line 997
    invoke-static {v3, v4, v2, v5}, Lr/L;->a(Lr/f;LS/h;LG/p;I)Lr/M;

    .line 998
    .line 999
    .line 1000
    move-result-object v3

    .line 1001
    iget v4, v2, LG/p;->P:I

    .line 1002
    .line 1003
    invoke-virtual {v2}, LG/p;->m()LG/n0;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v5

    .line 1007
    invoke-static {v2, v0}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v0

    .line 1011
    sget-object v6, Lq0/j;->c:Lq0/i;

    .line 1012
    .line 1013
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1014
    .line 1015
    .line 1016
    sget-object v6, Lq0/i;->b:Lq0/n;

    .line 1017
    .line 1018
    invoke-virtual {v2}, LG/p;->Y()V

    .line 1019
    .line 1020
    .line 1021
    iget-boolean v7, v2, LG/p;->O:Z

    .line 1022
    .line 1023
    if-eqz v7, :cond_2c

    .line 1024
    .line 1025
    invoke-virtual {v2, v6}, LG/p;->l(Lq0/n;)V

    .line 1026
    .line 1027
    .line 1028
    goto :goto_1c

    .line 1029
    :cond_2c
    invoke-virtual {v2}, LG/p;->h0()V

    .line 1030
    .line 1031
    .line 1032
    :goto_1c
    sget-object v6, Lq0/i;->e:Lq0/h;

    .line 1033
    .line 1034
    invoke-static {v2, v3, v6}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 1035
    .line 1036
    .line 1037
    sget-object v3, Lq0/i;->d:Lq0/h;

    .line 1038
    .line 1039
    invoke-static {v2, v5, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 1040
    .line 1041
    .line 1042
    sget-object v3, Lq0/i;->f:Lq0/h;

    .line 1043
    .line 1044
    iget-boolean v5, v2, LG/p;->O:Z

    .line 1045
    .line 1046
    if-nez v5, :cond_2d

    .line 1047
    .line 1048
    invoke-virtual {v2}, LG/p;->K()Ljava/lang/Object;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v5

    .line 1052
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v6

    .line 1056
    invoke-static {v5, v6}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1057
    .line 1058
    .line 1059
    move-result v5

    .line 1060
    if-nez v5, :cond_2e

    .line 1061
    .line 1062
    :cond_2d
    invoke-static {v4, v2, v4, v3}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 1063
    .line 1064
    .line 1065
    :cond_2e
    sget-object v3, Lq0/i;->c:Lq0/h;

    .line 1066
    .line 1067
    invoke-static {v2, v0, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 1068
    .line 1069
    .line 1070
    sget-object v0, Lr/N;->a:Lr/N;

    .line 1071
    .line 1072
    const/4 v3, 0x6

    .line 1073
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v3

    .line 1077
    sget-object v4, Lo1/c;->d:LO/o;

    .line 1078
    .line 1079
    invoke-virtual {v4, v0, v2, v3}, LO/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1080
    .line 1081
    .line 1082
    const/4 v0, 0x1

    .line 1083
    invoke-virtual {v2, v0}, LG/p;->p(Z)V

    .line 1084
    .line 1085
    .line 1086
    :goto_1d
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 1087
    .line 1088
    return-object v0

    .line 1089
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    :pswitch_data_1
    .packed-switch 0xa
        :pswitch_0
    .end packed-switch
.end method
