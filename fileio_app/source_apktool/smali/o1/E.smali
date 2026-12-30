.class public final Lo1/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Landroid/content/Context;

.field public final synthetic i:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lkotlin/jvm/functions/Function0;I)V
    .locals 0

    .line 1
    iput p6, p0, Lo1/E;->d:I

    iput-object p1, p0, Lo1/E;->e:Ljava/lang/String;

    iput-object p2, p0, Lo1/E;->f:Ljava/lang/String;

    iput-object p3, p0, Lo1/E;->g:Ljava/lang/String;

    iput-object p4, p0, Lo1/E;->h:Landroid/content/Context;

    iput-object p5, p0, Lo1/E;->i:Lkotlin/jvm/functions/Function0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 48

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 4
    .line 5
    const/16 v2, 0xa

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x3

    .line 10
    const/4 v6, 0x1

    .line 11
    iget v7, v0, Lo1/E;->d:I

    .line 12
    .line 13
    packed-switch v7, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    move-object/from16 v7, p1

    .line 17
    .line 18
    check-cast v7, LG/p;

    .line 19
    .line 20
    move-object/from16 v8, p2

    .line 21
    .line 22
    check-cast v8, Ljava/lang/Number;

    .line 23
    .line 24
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result v8

    .line 28
    and-int/2addr v5, v8

    .line 29
    if-ne v5, v4, :cond_1

    .line 30
    .line 31
    invoke-virtual {v7}, LG/p;->B()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-nez v4, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {v7}, LG/p;->P()V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_2

    .line 42
    .line 43
    :cond_1
    :goto_0
    const/16 v4, 0x18

    .line 44
    .line 45
    int-to-float v4, v4

    .line 46
    sget-object v5, Landroidx/compose/foundation/layout/b;->b:Landroidx/compose/foundation/layout/FillElement;

    .line 47
    .line 48
    invoke-static {v5, v4}, Landroidx/compose/foundation/layout/b;->i(LS/q;F)LS/q;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    sget-object v5, LS/b;->h:LS/i;

    .line 53
    .line 54
    invoke-static {v5, v3}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    iget v5, v7, LG/p;->P:I

    .line 59
    .line 60
    invoke-virtual {v7}, LG/p;->m()LG/n0;

    .line 61
    .line 62
    .line 63
    move-result-object v8

    .line 64
    invoke-static {v7, v4}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    sget-object v9, Lq0/j;->c:Lq0/i;

    .line 69
    .line 70
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    sget-object v9, Lq0/i;->b:Lq0/n;

    .line 74
    .line 75
    invoke-virtual {v7}, LG/p;->Y()V

    .line 76
    .line 77
    .line 78
    iget-boolean v10, v7, LG/p;->O:Z

    .line 79
    .line 80
    if-eqz v10, :cond_2

    .line 81
    .line 82
    invoke-virtual {v7, v9}, LG/p;->l(Lq0/n;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    invoke-virtual {v7}, LG/p;->h0()V

    .line 87
    .line 88
    .line 89
    :goto_1
    sget-object v9, Lq0/i;->e:Lq0/h;

    .line 90
    .line 91
    invoke-static {v7, v3, v9}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 92
    .line 93
    .line 94
    sget-object v3, Lq0/i;->d:Lq0/h;

    .line 95
    .line 96
    invoke-static {v7, v8, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 97
    .line 98
    .line 99
    sget-object v3, Lq0/i;->f:Lq0/h;

    .line 100
    .line 101
    iget-boolean v8, v7, LG/p;->O:Z

    .line 102
    .line 103
    if-nez v8, :cond_3

    .line 104
    .line 105
    invoke-virtual {v7}, LG/p;->K()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v8

    .line 109
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v9

    .line 113
    invoke-static {v8, v9}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    if-nez v8, :cond_4

    .line 118
    .line 119
    :cond_3
    invoke-static {v5, v7, v5, v3}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 120
    .line 121
    .line 122
    :cond_4
    sget-object v3, Lq0/i;->c:Lq0/h;

    .line 123
    .line 124
    invoke-static {v7, v4, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 125
    .line 126
    .line 127
    const/16 v3, 0x1c

    .line 128
    .line 129
    int-to-float v3, v3

    .line 130
    invoke-static {v3}, Lv/e;->b(F)Lv/d;

    .line 131
    .line 132
    .line 133
    move-result-object v9

    .line 134
    sget-wide v10, Lq1/h;->b:J

    .line 135
    .line 136
    int-to-float v15, v2

    .line 137
    new-instance v2, Lo1/E;

    .line 138
    .line 139
    iget-object v3, v0, Lo1/E;->e:Ljava/lang/String;

    .line 140
    .line 141
    iget-object v4, v0, Lo1/E;->f:Ljava/lang/String;

    .line 142
    .line 143
    iget-object v5, v0, Lo1/E;->g:Ljava/lang/String;

    .line 144
    .line 145
    iget-object v8, v0, Lo1/E;->h:Landroid/content/Context;

    .line 146
    .line 147
    iget-object v12, v0, Lo1/E;->i:Lkotlin/jvm/functions/Function0;

    .line 148
    .line 149
    const/16 v22, 0x0

    .line 150
    .line 151
    move-object/from16 v16, v2

    .line 152
    .line 153
    move-object/from16 v17, v3

    .line 154
    .line 155
    move-object/from16 v18, v4

    .line 156
    .line 157
    move-object/from16 v19, v5

    .line 158
    .line 159
    move-object/from16 v20, v8

    .line 160
    .line 161
    move-object/from16 v21, v12

    .line 162
    .line 163
    invoke-direct/range {v16 .. v22}, Lo1/E;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lkotlin/jvm/functions/Function0;I)V

    .line 164
    .line 165
    .line 166
    const v3, -0x9a42c51

    .line 167
    .line 168
    .line 169
    invoke-static {v3, v2, v7}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 170
    .line 171
    .line 172
    move-result-object v16

    .line 173
    const v18, 0xc30180

    .line 174
    .line 175
    .line 176
    const/16 v19, 0x59

    .line 177
    .line 178
    const/4 v8, 0x0

    .line 179
    const-wide/16 v12, 0x0

    .line 180
    .line 181
    const/4 v14, 0x0

    .line 182
    move-object/from16 v17, v7

    .line 183
    .line 184
    invoke-static/range {v8 .. v19}, LD/z0;->a(LS/q;LZ/O;JJFFLO/o;LG/p;II)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v7, v6}, LG/p;->p(Z)V

    .line 188
    .line 189
    .line 190
    :goto_2
    return-object v1

    .line 191
    :pswitch_0
    move-object/from16 v7, p1

    .line 192
    .line 193
    check-cast v7, LG/p;

    .line 194
    .line 195
    move-object/from16 v8, p2

    .line 196
    .line 197
    check-cast v8, Ljava/lang/Number;

    .line 198
    .line 199
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 200
    .line 201
    .line 202
    move-result v8

    .line 203
    and-int/2addr v8, v5

    .line 204
    if-ne v8, v4, :cond_6

    .line 205
    .line 206
    invoke-virtual {v7}, LG/p;->B()Z

    .line 207
    .line 208
    .line 209
    move-result v4

    .line 210
    if-nez v4, :cond_5

    .line 211
    .line 212
    goto :goto_3

    .line 213
    :cond_5
    invoke-virtual {v7}, LG/p;->P()V

    .line 214
    .line 215
    .line 216
    move-object/from16 v18, v1

    .line 217
    .line 218
    goto/16 :goto_b

    .line 219
    .line 220
    :cond_6
    :goto_3
    sget-object v4, LS/n;->a:LS/n;

    .line 221
    .line 222
    const/16 v8, 0x1a

    .line 223
    .line 224
    int-to-float v8, v8

    .line 225
    sget-object v9, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/FillElement;

    .line 226
    .line 227
    invoke-static {v9, v8}, Landroidx/compose/foundation/layout/b;->i(LS/q;F)LS/q;

    .line 228
    .line 229
    .line 230
    move-result-object v8

    .line 231
    sget-object v10, LS/b;->q:LS/g;

    .line 232
    .line 233
    sget-object v11, Lr/j;->c:Lr/d;

    .line 234
    .line 235
    const/16 v12, 0x30

    .line 236
    .line 237
    invoke-static {v11, v10, v7, v12}, Lr/r;->a(Lr/h;LS/g;LG/p;I)Lr/t;

    .line 238
    .line 239
    .line 240
    move-result-object v10

    .line 241
    iget v11, v7, LG/p;->P:I

    .line 242
    .line 243
    invoke-virtual {v7}, LG/p;->m()LG/n0;

    .line 244
    .line 245
    .line 246
    move-result-object v12

    .line 247
    invoke-static {v7, v8}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 248
    .line 249
    .line 250
    move-result-object v8

    .line 251
    sget-object v13, Lq0/j;->c:Lq0/i;

    .line 252
    .line 253
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 254
    .line 255
    .line 256
    sget-object v13, Lq0/i;->b:Lq0/n;

    .line 257
    .line 258
    invoke-virtual {v7}, LG/p;->Y()V

    .line 259
    .line 260
    .line 261
    iget-boolean v14, v7, LG/p;->O:Z

    .line 262
    .line 263
    if-eqz v14, :cond_7

    .line 264
    .line 265
    invoke-virtual {v7, v13}, LG/p;->l(Lq0/n;)V

    .line 266
    .line 267
    .line 268
    goto :goto_4

    .line 269
    :cond_7
    invoke-virtual {v7}, LG/p;->h0()V

    .line 270
    .line 271
    .line 272
    :goto_4
    sget-object v14, Lq0/i;->e:Lq0/h;

    .line 273
    .line 274
    invoke-static {v7, v10, v14}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 275
    .line 276
    .line 277
    sget-object v10, Lq0/i;->d:Lq0/h;

    .line 278
    .line 279
    invoke-static {v7, v12, v10}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 280
    .line 281
    .line 282
    sget-object v12, Lq0/i;->f:Lq0/h;

    .line 283
    .line 284
    iget-boolean v15, v7, LG/p;->O:Z

    .line 285
    .line 286
    if-nez v15, :cond_8

    .line 287
    .line 288
    invoke-virtual {v7}, LG/p;->K()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v15

    .line 292
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    invoke-static {v15, v2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v2

    .line 300
    if-nez v2, :cond_9

    .line 301
    .line 302
    :cond_8
    invoke-static {v11, v7, v11, v12}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 303
    .line 304
    .line 305
    :cond_9
    sget-object v2, Lq0/i;->c:Lq0/h;

    .line 306
    .line 307
    invoke-static {v7, v8, v2}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 308
    .line 309
    .line 310
    const/16 v8, 0x48

    .line 311
    .line 312
    int-to-float v8, v8

    .line 313
    invoke-static {v4, v8}, Landroidx/compose/foundation/layout/b;->o(LS/q;F)LS/q;

    .line 314
    .line 315
    .line 316
    move-result-object v8

    .line 317
    sget-object v11, Lv/e;->a:Lv/d;

    .line 318
    .line 319
    invoke-static {v8, v11}, La/a;->p(LS/q;LZ/O;)LS/q;

    .line 320
    .line 321
    .line 322
    move-result-object v8

    .line 323
    sget-wide v5, Lq1/h;->n:J

    .line 324
    .line 325
    sget-object v11, LZ/J;->a:LE0/a;

    .line 326
    .line 327
    invoke-static {v8, v5, v6, v11}, Landroidx/compose/foundation/a;->b(LS/q;JLZ/O;)LS/q;

    .line 328
    .line 329
    .line 330
    move-result-object v5

    .line 331
    sget-object v6, LS/b;->h:LS/i;

    .line 332
    .line 333
    invoke-static {v6, v3}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 334
    .line 335
    .line 336
    move-result-object v8

    .line 337
    iget v15, v7, LG/p;->P:I

    .line 338
    .line 339
    invoke-virtual {v7}, LG/p;->m()LG/n0;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    invoke-static {v7, v5}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 344
    .line 345
    .line 346
    move-result-object v5

    .line 347
    invoke-virtual {v7}, LG/p;->Y()V

    .line 348
    .line 349
    .line 350
    move-object/from16 v18, v1

    .line 351
    .line 352
    iget-boolean v1, v7, LG/p;->O:Z

    .line 353
    .line 354
    if-eqz v1, :cond_a

    .line 355
    .line 356
    invoke-virtual {v7, v13}, LG/p;->l(Lq0/n;)V

    .line 357
    .line 358
    .line 359
    goto :goto_5

    .line 360
    :cond_a
    invoke-virtual {v7}, LG/p;->h0()V

    .line 361
    .line 362
    .line 363
    :goto_5
    invoke-static {v7, v8, v14}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 364
    .line 365
    .line 366
    invoke-static {v7, v3, v10}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 367
    .line 368
    .line 369
    iget-boolean v1, v7, LG/p;->O:Z

    .line 370
    .line 371
    if-nez v1, :cond_b

    .line 372
    .line 373
    invoke-virtual {v7}, LG/p;->K()Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v1

    .line 377
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 378
    .line 379
    .line 380
    move-result-object v3

    .line 381
    invoke-static {v1, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 382
    .line 383
    .line 384
    move-result v1

    .line 385
    if-nez v1, :cond_c

    .line 386
    .line 387
    :cond_b
    invoke-static {v15, v7, v15, v12}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 388
    .line 389
    .line 390
    :cond_c
    invoke-static {v7, v5, v2}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 391
    .line 392
    .line 393
    sget-object v1, La/a;->g:Lf0/e;

    .line 394
    .line 395
    if-eqz v1, :cond_d

    .line 396
    .line 397
    move-object/from16 v20, v1

    .line 398
    .line 399
    move-object/from16 v45, v2

    .line 400
    .line 401
    move-object/from16 v47, v10

    .line 402
    .line 403
    move-object/from16 v46, v12

    .line 404
    .line 405
    move-object v5, v14

    .line 406
    goto/16 :goto_6

    .line 407
    .line 408
    :cond_d
    new-instance v1, Lf0/d;

    .line 409
    .line 410
    const-string v3, "Rounded.Lock"

    .line 411
    .line 412
    invoke-direct {v1, v3}, Lf0/d;-><init>(Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    sget v3, Lf0/y;->a:I

    .line 416
    .line 417
    new-instance v3, LZ/Q;

    .line 418
    .line 419
    move-object v5, v14

    .line 420
    sget-wide v14, LZ/t;->b:J

    .line 421
    .line 422
    invoke-direct {v3, v14, v15}, LZ/Q;-><init>(J)V

    .line 423
    .line 424
    .line 425
    new-instance v8, LG/R0;

    .line 426
    .line 427
    const/4 v14, 0x1

    .line 428
    invoke-direct {v8, v14}, LG/R0;-><init>(I)V

    .line 429
    .line 430
    .line 431
    const/high16 v15, 0x41900000    # 18.0f

    .line 432
    .line 433
    const/high16 v14, 0x41000000    # 8.0f

    .line 434
    .line 435
    invoke-virtual {v8, v15, v14}, LG/R0;->h(FF)V

    .line 436
    .line 437
    .line 438
    const/high16 v15, -0x40800000    # -1.0f

    .line 439
    .line 440
    invoke-virtual {v8, v15}, LG/R0;->e(F)V

    .line 441
    .line 442
    .line 443
    const/high16 v15, 0x41880000    # 17.0f

    .line 444
    .line 445
    const/high16 v14, 0x40c00000    # 6.0f

    .line 446
    .line 447
    invoke-virtual {v8, v15, v14}, LG/R0;->f(FF)V

    .line 448
    .line 449
    .line 450
    const v22, -0x3ff0a3d7    # -2.24f

    .line 451
    .line 452
    .line 453
    const/high16 v23, -0x3f600000    # -5.0f

    .line 454
    .line 455
    const/16 v20, 0x0

    .line 456
    .line 457
    const v21, -0x3fcf5c29    # -2.76f

    .line 458
    .line 459
    .line 460
    const/high16 v24, -0x3f600000    # -5.0f

    .line 461
    .line 462
    const/high16 v25, -0x3f600000    # -5.0f

    .line 463
    .line 464
    move-object/from16 v19, v8

    .line 465
    .line 466
    invoke-virtual/range {v19 .. v25}, LG/R0;->c(FFFFFF)V

    .line 467
    .line 468
    .line 469
    iget-object v15, v8, LG/R0;->d:Ljava/util/ArrayList;

    .line 470
    .line 471
    new-instance v14, Lf0/m;

    .line 472
    .line 473
    move-object/from16 v45, v2

    .line 474
    .line 475
    const/high16 v2, 0x40e00000    # 7.0f

    .line 476
    .line 477
    move-object/from16 v46, v12

    .line 478
    .line 479
    const v12, 0x404f5c29    # 3.24f

    .line 480
    .line 481
    .line 482
    move-object/from16 v47, v10

    .line 483
    .line 484
    const/high16 v10, 0x40c00000    # 6.0f

    .line 485
    .line 486
    invoke-direct {v14, v2, v12, v2, v10}, Lf0/m;-><init>(FFFF)V

    .line 487
    .line 488
    .line 489
    invoke-virtual {v15, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 490
    .line 491
    .line 492
    const/high16 v2, 0x40000000    # 2.0f

    .line 493
    .line 494
    invoke-virtual {v8, v2}, LG/R0;->k(F)V

    .line 495
    .line 496
    .line 497
    const/high16 v12, 0x41000000    # 8.0f

    .line 498
    .line 499
    invoke-virtual {v8, v10, v12}, LG/R0;->f(FF)V

    .line 500
    .line 501
    .line 502
    const/high16 v22, -0x40000000    # -2.0f

    .line 503
    .line 504
    const v23, 0x3f666666    # 0.9f

    .line 505
    .line 506
    .line 507
    const v20, -0x40733333    # -1.1f

    .line 508
    .line 509
    .line 510
    const/16 v21, 0x0

    .line 511
    .line 512
    const/high16 v24, -0x40000000    # -2.0f

    .line 513
    .line 514
    const/high16 v25, 0x40000000    # 2.0f

    .line 515
    .line 516
    move-object/from16 v19, v8

    .line 517
    .line 518
    invoke-virtual/range {v19 .. v25}, LG/R0;->c(FFFFFF)V

    .line 519
    .line 520
    .line 521
    const/high16 v10, 0x41200000    # 10.0f

    .line 522
    .line 523
    invoke-virtual {v8, v10}, LG/R0;->k(F)V

    .line 524
    .line 525
    .line 526
    const v22, 0x3f666666    # 0.9f

    .line 527
    .line 528
    .line 529
    const/high16 v23, 0x40000000    # 2.0f

    .line 530
    .line 531
    const/16 v20, 0x0

    .line 532
    .line 533
    const v21, 0x3f8ccccd    # 1.1f

    .line 534
    .line 535
    .line 536
    const/high16 v24, 0x40000000    # 2.0f

    .line 537
    .line 538
    invoke-virtual/range {v19 .. v25}, LG/R0;->c(FFFFFF)V

    .line 539
    .line 540
    .line 541
    const/high16 v12, 0x41400000    # 12.0f

    .line 542
    .line 543
    invoke-virtual {v8, v12}, LG/R0;->e(F)V

    .line 544
    .line 545
    .line 546
    const/high16 v22, 0x40000000    # 2.0f

    .line 547
    .line 548
    const v23, -0x4099999a    # -0.9f

    .line 549
    .line 550
    .line 551
    const v20, 0x3f8ccccd    # 1.1f

    .line 552
    .line 553
    .line 554
    const/16 v21, 0x0

    .line 555
    .line 556
    const/high16 v25, -0x40000000    # -2.0f

    .line 557
    .line 558
    invoke-virtual/range {v19 .. v25}, LG/R0;->c(FFFFFF)V

    .line 559
    .line 560
    .line 561
    const/high16 v14, 0x41a00000    # 20.0f

    .line 562
    .line 563
    invoke-virtual {v8, v14, v10}, LG/R0;->f(FF)V

    .line 564
    .line 565
    .line 566
    const v22, -0x4099999a    # -0.9f

    .line 567
    .line 568
    .line 569
    const/high16 v23, -0x40000000    # -2.0f

    .line 570
    .line 571
    const/16 v20, 0x0

    .line 572
    .line 573
    const v21, -0x40733333    # -1.1f

    .line 574
    .line 575
    .line 576
    const/high16 v24, -0x40000000    # -2.0f

    .line 577
    .line 578
    invoke-virtual/range {v19 .. v25}, LG/R0;->c(FFFFFF)V

    .line 579
    .line 580
    .line 581
    invoke-virtual {v8}, LG/R0;->a()V

    .line 582
    .line 583
    .line 584
    const/high16 v10, 0x41880000    # 17.0f

    .line 585
    .line 586
    invoke-virtual {v8, v12, v10}, LG/R0;->h(FF)V

    .line 587
    .line 588
    .line 589
    const/high16 v22, -0x40000000    # -2.0f

    .line 590
    .line 591
    const v23, -0x4099999a    # -0.9f

    .line 592
    .line 593
    .line 594
    const v20, -0x40733333    # -1.1f

    .line 595
    .line 596
    .line 597
    const/16 v21, 0x0

    .line 598
    .line 599
    invoke-virtual/range {v19 .. v25}, LG/R0;->c(FFFFFF)V

    .line 600
    .line 601
    .line 602
    const v10, 0x3f666666    # 0.9f

    .line 603
    .line 604
    .line 605
    const/high16 v12, -0x40000000    # -2.0f

    .line 606
    .line 607
    invoke-virtual {v8, v10, v12, v2, v12}, LG/R0;->i(FFFF)V

    .line 608
    .line 609
    .line 610
    invoke-virtual {v8, v2, v10, v2, v2}, LG/R0;->i(FFFF)V

    .line 611
    .line 612
    .line 613
    const v10, -0x4099999a    # -0.9f

    .line 614
    .line 615
    .line 616
    invoke-virtual {v8, v10, v2, v12, v2}, LG/R0;->i(FFFF)V

    .line 617
    .line 618
    .line 619
    invoke-virtual {v8}, LG/R0;->a()V

    .line 620
    .line 621
    .line 622
    const/high16 v10, 0x41100000    # 9.0f

    .line 623
    .line 624
    const/high16 v12, 0x41000000    # 8.0f

    .line 625
    .line 626
    invoke-virtual {v8, v10, v12}, LG/R0;->h(FF)V

    .line 627
    .line 628
    .line 629
    const/high16 v12, 0x40c00000    # 6.0f

    .line 630
    .line 631
    invoke-virtual {v8, v10, v12}, LG/R0;->f(FF)V

    .line 632
    .line 633
    .line 634
    const v22, 0x3fab851f    # 1.34f

    .line 635
    .line 636
    .line 637
    const/high16 v23, -0x3fc00000    # -3.0f

    .line 638
    .line 639
    const/16 v20, 0x0

    .line 640
    .line 641
    const v21, -0x402b851f    # -1.66f

    .line 642
    .line 643
    .line 644
    const/high16 v24, 0x40400000    # 3.0f

    .line 645
    .line 646
    const/high16 v25, -0x3fc00000    # -3.0f

    .line 647
    .line 648
    invoke-virtual/range {v19 .. v25}, LG/R0;->c(FFFFFF)V

    .line 649
    .line 650
    .line 651
    const v12, 0x3fab851f    # 1.34f

    .line 652
    .line 653
    .line 654
    const/high16 v14, 0x40400000    # 3.0f

    .line 655
    .line 656
    invoke-virtual {v8, v14, v12, v14, v14}, LG/R0;->i(FFFF)V

    .line 657
    .line 658
    .line 659
    invoke-virtual {v8, v2}, LG/R0;->k(F)V

    .line 660
    .line 661
    .line 662
    const/high16 v2, 0x41000000    # 8.0f

    .line 663
    .line 664
    invoke-virtual {v8, v10, v2}, LG/R0;->f(FF)V

    .line 665
    .line 666
    .line 667
    invoke-virtual {v8}, LG/R0;->a()V

    .line 668
    .line 669
    .line 670
    invoke-static {v1, v15, v3}, Lf0/d;->a(Lf0/d;Ljava/util/ArrayList;LZ/Q;)V

    .line 671
    .line 672
    .line 673
    invoke-virtual {v1}, Lf0/d;->b()Lf0/e;

    .line 674
    .line 675
    .line 676
    move-result-object v1

    .line 677
    sput-object v1, La/a;->g:Lf0/e;

    .line 678
    .line 679
    move-object/from16 v20, v1

    .line 680
    .line 681
    :goto_6
    sget-wide v23, Lq1/h;->m:J

    .line 682
    .line 683
    const/16 v1, 0x20

    .line 684
    .line 685
    int-to-float v1, v1

    .line 686
    invoke-static {v4, v1}, Landroidx/compose/foundation/layout/b;->o(LS/q;F)LS/q;

    .line 687
    .line 688
    .line 689
    move-result-object v22

    .line 690
    const/16 v21, 0x0

    .line 691
    .line 692
    const/16 v26, 0xdb0

    .line 693
    .line 694
    move-object/from16 v25, v7

    .line 695
    .line 696
    invoke-static/range {v20 .. v26}, LD/P;->a(Lf0/e;Ljava/lang/String;LS/q;JLG/p;I)V

    .line 697
    .line 698
    .line 699
    const/4 v1, 0x1

    .line 700
    invoke-virtual {v7, v1}, LG/p;->p(Z)V

    .line 701
    .line 702
    .line 703
    const/16 v2, 0x12

    .line 704
    .line 705
    int-to-float v2, v2

    .line 706
    invoke-static {v4, v2}, Landroidx/compose/foundation/layout/b;->f(LS/q;F)LS/q;

    .line 707
    .line 708
    .line 709
    move-result-object v3

    .line 710
    invoke-static {v7, v3}, Lr/c;->a(LG/p;LS/q;)V

    .line 711
    .line 712
    .line 713
    sget-wide v22, Lq1/h;->c:J

    .line 714
    .line 715
    const/16 v3, 0x16

    .line 716
    .line 717
    invoke-static {v3}, LF1/a;->O(I)J

    .line 718
    .line 719
    .line 720
    move-result-wide v24

    .line 721
    sget-object v8, LE0/l;->i:LE0/l;

    .line 722
    .line 723
    new-instance v10, LK0/g;

    .line 724
    .line 725
    const/4 v12, 0x3

    .line 726
    invoke-direct {v10, v12}, LK0/g;-><init>(I)V

    .line 727
    .line 728
    .line 729
    iget-object v12, v0, Lo1/E;->e:Ljava/lang/String;

    .line 730
    .line 731
    move-object/from16 v20, v12

    .line 732
    .line 733
    const/16 v43, 0x0

    .line 734
    .line 735
    const v44, 0x1fdd2

    .line 736
    .line 737
    .line 738
    const/16 v21, 0x0

    .line 739
    .line 740
    const/16 v26, 0x0

    .line 741
    .line 742
    const/16 v28, 0x0

    .line 743
    .line 744
    const-wide/16 v29, 0x0

    .line 745
    .line 746
    const/16 v31, 0x0

    .line 747
    .line 748
    const-wide/16 v33, 0x0

    .line 749
    .line 750
    const/16 v35, 0x0

    .line 751
    .line 752
    const/16 v36, 0x0

    .line 753
    .line 754
    const/16 v37, 0x0

    .line 755
    .line 756
    const/16 v38, 0x0

    .line 757
    .line 758
    const/16 v39, 0x0

    .line 759
    .line 760
    const/16 v40, 0x0

    .line 761
    .line 762
    const v42, 0x30d80

    .line 763
    .line 764
    .line 765
    move-object/from16 v27, v8

    .line 766
    .line 767
    move-object/from16 v32, v10

    .line 768
    .line 769
    move-object/from16 v41, v7

    .line 770
    .line 771
    invoke-static/range {v20 .. v44}, LD/C0;->b(Ljava/lang/String;LS/q;JJLE0/j;LE0/l;LE0/r;JLK0/h;LK0/g;JIZIILkotlin/jvm/functions/Function1;Lz0/G;LG/p;III)V

    .line 772
    .line 773
    .line 774
    const/16 v10, 0xa

    .line 775
    .line 776
    int-to-float v10, v10

    .line 777
    invoke-static {v4, v10}, Landroidx/compose/foundation/layout/b;->f(LS/q;F)LS/q;

    .line 778
    .line 779
    .line 780
    move-result-object v10

    .line 781
    invoke-static {v7, v10}, Lr/c;->a(LG/p;LS/q;)V

    .line 782
    .line 783
    .line 784
    sget-wide v22, Lq1/h;->e:J

    .line 785
    .line 786
    const/16 v10, 0xe

    .line 787
    .line 788
    invoke-static {v10}, LF1/a;->O(I)J

    .line 789
    .line 790
    .line 791
    move-result-wide v24

    .line 792
    const/16 v12, 0x14

    .line 793
    .line 794
    invoke-static {v12}, LF1/a;->O(I)J

    .line 795
    .line 796
    .line 797
    move-result-wide v33

    .line 798
    new-instance v12, LK0/g;

    .line 799
    .line 800
    const/4 v14, 0x3

    .line 801
    invoke-direct {v12, v14}, LK0/g;-><init>(I)V

    .line 802
    .line 803
    .line 804
    iget-object v14, v0, Lo1/E;->f:Ljava/lang/String;

    .line 805
    .line 806
    move-object/from16 v20, v14

    .line 807
    .line 808
    const/16 v43, 0x6

    .line 809
    .line 810
    const v44, 0x1f9f2

    .line 811
    .line 812
    .line 813
    const/16 v21, 0x0

    .line 814
    .line 815
    const/16 v26, 0x0

    .line 816
    .line 817
    const/16 v27, 0x0

    .line 818
    .line 819
    const/16 v28, 0x0

    .line 820
    .line 821
    const-wide/16 v29, 0x0

    .line 822
    .line 823
    const/16 v31, 0x0

    .line 824
    .line 825
    const/16 v35, 0x0

    .line 826
    .line 827
    const/16 v36, 0x0

    .line 828
    .line 829
    const/16 v37, 0x0

    .line 830
    .line 831
    const/16 v38, 0x0

    .line 832
    .line 833
    const/16 v39, 0x0

    .line 834
    .line 835
    const/16 v40, 0x0

    .line 836
    .line 837
    const/16 v42, 0xd80

    .line 838
    .line 839
    move-object/from16 v32, v12

    .line 840
    .line 841
    move-object/from16 v41, v7

    .line 842
    .line 843
    invoke-static/range {v20 .. v44}, LD/C0;->b(Ljava/lang/String;LS/q;JJLE0/j;LE0/l;LE0/r;JLK0/h;LK0/g;JIZIILkotlin/jvm/functions/Function1;Lz0/G;LG/p;III)V

    .line 844
    .line 845
    .line 846
    int-to-float v3, v3

    .line 847
    invoke-static {v4, v3}, Landroidx/compose/foundation/layout/b;->f(LS/q;F)LS/q;

    .line 848
    .line 849
    .line 850
    move-result-object v3

    .line 851
    invoke-static {v7, v3}, Lr/c;->a(LG/p;LS/q;)V

    .line 852
    .line 853
    .line 854
    const v3, -0x407c94da

    .line 855
    .line 856
    .line 857
    invoke-virtual {v7, v3}, LG/p;->U(I)V

    .line 858
    .line 859
    .line 860
    iget-object v3, v0, Lo1/E;->g:Ljava/lang/String;

    .line 861
    .line 862
    invoke-virtual {v7, v3}, LG/p;->f(Ljava/lang/Object;)Z

    .line 863
    .line 864
    .line 865
    move-result v4

    .line 866
    iget-object v12, v0, Lo1/E;->h:Landroid/content/Context;

    .line 867
    .line 868
    invoke-virtual {v7, v12}, LG/p;->h(Ljava/lang/Object;)Z

    .line 869
    .line 870
    .line 871
    move-result v14

    .line 872
    or-int/2addr v4, v14

    .line 873
    iget-object v14, v0, Lo1/E;->i:Lkotlin/jvm/functions/Function0;

    .line 874
    .line 875
    invoke-virtual {v7, v14}, LG/p;->f(Ljava/lang/Object;)Z

    .line 876
    .line 877
    .line 878
    move-result v15

    .line 879
    or-int/2addr v4, v15

    .line 880
    invoke-virtual {v7}, LG/p;->K()Ljava/lang/Object;

    .line 881
    .line 882
    .line 883
    move-result-object v15

    .line 884
    if-nez v4, :cond_e

    .line 885
    .line 886
    sget-object v4, LG/l;->a:LG/W;

    .line 887
    .line 888
    if-ne v15, v4, :cond_f

    .line 889
    .line 890
    :cond_e
    new-instance v15, Lo1/j;

    .line 891
    .line 892
    const/4 v1, 0x1

    .line 893
    invoke-direct {v15, v3, v12, v14, v1}, Lo1/j;-><init>(Ljava/lang/Object;Landroid/content/Context;Ljava/lang/Object;I)V

    .line 894
    .line 895
    .line 896
    invoke-virtual {v7, v15}, LG/p;->e0(Ljava/lang/Object;)V

    .line 897
    .line 898
    .line 899
    :cond_f
    check-cast v15, Lkotlin/jvm/functions/Function0;

    .line 900
    .line 901
    const/4 v3, 0x0

    .line 902
    invoke-virtual {v7, v3}, LG/p;->p(Z)V

    .line 903
    .line 904
    .line 905
    const/16 v3, 0x34

    .line 906
    .line 907
    int-to-float v3, v3

    .line 908
    invoke-static {v9, v3}, Landroidx/compose/foundation/layout/b;->f(LS/q;F)LS/q;

    .line 909
    .line 910
    .line 911
    move-result-object v3

    .line 912
    invoke-static {v2}, Lv/e;->b(F)Lv/d;

    .line 913
    .line 914
    .line 915
    move-result-object v2

    .line 916
    invoke-static {v3, v2}, La/a;->p(LS/q;LZ/O;)LS/q;

    .line 917
    .line 918
    .line 919
    move-result-object v2

    .line 920
    sget-wide v3, Lq1/h;->g:J

    .line 921
    .line 922
    invoke-static {v2, v3, v4, v11}, Landroidx/compose/foundation/a;->b(LS/q;JLZ/O;)LS/q;

    .line 923
    .line 924
    .line 925
    move-result-object v2

    .line 926
    const/4 v3, 0x0

    .line 927
    const/4 v4, 0x7

    .line 928
    const/4 v9, 0x0

    .line 929
    invoke-static {v2, v9, v3, v15, v4}, Landroidx/compose/foundation/a;->e(LS/q;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;I)LS/q;

    .line 930
    .line 931
    .line 932
    move-result-object v2

    .line 933
    invoke-static {v6, v9}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 934
    .line 935
    .line 936
    move-result-object v3

    .line 937
    iget v4, v7, LG/p;->P:I

    .line 938
    .line 939
    invoke-virtual {v7}, LG/p;->m()LG/n0;

    .line 940
    .line 941
    .line 942
    move-result-object v6

    .line 943
    invoke-static {v7, v2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 944
    .line 945
    .line 946
    move-result-object v2

    .line 947
    invoke-virtual {v7}, LG/p;->Y()V

    .line 948
    .line 949
    .line 950
    iget-boolean v9, v7, LG/p;->O:Z

    .line 951
    .line 952
    if-eqz v9, :cond_10

    .line 953
    .line 954
    invoke-virtual {v7, v13}, LG/p;->l(Lq0/n;)V

    .line 955
    .line 956
    .line 957
    goto :goto_7

    .line 958
    :cond_10
    invoke-virtual {v7}, LG/p;->h0()V

    .line 959
    .line 960
    .line 961
    :goto_7
    invoke-static {v7, v3, v5}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 962
    .line 963
    .line 964
    move-object/from16 v3, v47

    .line 965
    .line 966
    invoke-static {v7, v6, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 967
    .line 968
    .line 969
    iget-boolean v3, v7, LG/p;->O:Z

    .line 970
    .line 971
    if-nez v3, :cond_11

    .line 972
    .line 973
    invoke-virtual {v7}, LG/p;->K()Ljava/lang/Object;

    .line 974
    .line 975
    .line 976
    move-result-object v3

    .line 977
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 978
    .line 979
    .line 980
    move-result-object v5

    .line 981
    invoke-static {v3, v5}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 982
    .line 983
    .line 984
    move-result v3

    .line 985
    if-nez v3, :cond_12

    .line 986
    .line 987
    :cond_11
    move-object/from16 v3, v46

    .line 988
    .line 989
    goto :goto_9

    .line 990
    :cond_12
    :goto_8
    move-object/from16 v3, v45

    .line 991
    .line 992
    goto :goto_a

    .line 993
    :goto_9
    invoke-static {v4, v7, v4, v3}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 994
    .line 995
    .line 996
    goto :goto_8

    .line 997
    :goto_a
    invoke-static {v7, v2, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 998
    .line 999
    .line 1000
    sget-wide v22, LZ/t;->c:J

    .line 1001
    .line 1002
    invoke-static {v10}, LF1/a;->O(I)J

    .line 1003
    .line 1004
    .line 1005
    move-result-wide v24

    .line 1006
    const-wide v2, 0x3fe999999999999aL    # 0.8

    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    invoke-static {v2, v3}, LF1/a;->N(D)J

    .line 1012
    .line 1013
    .line 1014
    move-result-wide v29

    .line 1015
    const/16 v43, 0x0

    .line 1016
    .line 1017
    const v44, 0x1ff52

    .line 1018
    .line 1019
    .line 1020
    const-string v20, "TRY AGAIN"

    .line 1021
    .line 1022
    const/16 v21, 0x0

    .line 1023
    .line 1024
    const/16 v26, 0x0

    .line 1025
    .line 1026
    const/16 v28, 0x0

    .line 1027
    .line 1028
    const/16 v31, 0x0

    .line 1029
    .line 1030
    const/16 v32, 0x0

    .line 1031
    .line 1032
    const-wide/16 v33, 0x0

    .line 1033
    .line 1034
    const/16 v35, 0x0

    .line 1035
    .line 1036
    const/16 v36, 0x0

    .line 1037
    .line 1038
    const/16 v37, 0x0

    .line 1039
    .line 1040
    const/16 v38, 0x0

    .line 1041
    .line 1042
    const/16 v39, 0x0

    .line 1043
    .line 1044
    const/16 v40, 0x0

    .line 1045
    .line 1046
    const v42, 0xc30d86

    .line 1047
    .line 1048
    .line 1049
    move-object/from16 v27, v8

    .line 1050
    .line 1051
    move-object/from16 v41, v7

    .line 1052
    .line 1053
    invoke-static/range {v20 .. v44}, LD/C0;->b(Ljava/lang/String;LS/q;JJLE0/j;LE0/l;LE0/r;JLK0/h;LK0/g;JIZIILkotlin/jvm/functions/Function1;Lz0/G;LG/p;III)V

    .line 1054
    .line 1055
    .line 1056
    const/4 v1, 0x1

    .line 1057
    invoke-virtual {v7, v1}, LG/p;->p(Z)V

    .line 1058
    .line 1059
    .line 1060
    invoke-virtual {v7, v1}, LG/p;->p(Z)V

    .line 1061
    .line 1062
    .line 1063
    :goto_b
    return-object v18

    .line 1064
    nop

    .line 1065
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
