.class public final LO0/g;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lc/a;Le/k;Ljava/lang/String;Lf/a;LG/c0;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LO0/g;->e:I

    .line 1
    iput-object p1, p0, LO0/g;->g:Ljava/lang/Object;

    iput-object p2, p0, LO0/g;->h:Ljava/lang/Object;

    iput-object p3, p0, LO0/g;->f:Ljava/lang/Object;

    iput-object p4, p0, LO0/g;->i:Ljava/lang/Object;

    iput-object p5, p0, LO0/g;->j:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p6, p0, LO0/g;->e:I

    iput-object p1, p0, LO0/g;->g:Ljava/lang/Object;

    iput-object p2, p0, LO0/g;->h:Ljava/lang/Object;

    iput-object p3, p0, LO0/g;->i:Ljava/lang/Object;

    iput-object p4, p0, LO0/g;->f:Ljava/lang/Object;

    iput-object p5, p0, LO0/g;->j:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x2

    .line 5
    sget-object v3, Lr1/m;->a:Lr1/m;

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    iget-object v5, v0, LO0/g;->j:Ljava/lang/Object;

    .line 9
    .line 10
    iget-object v6, v0, LO0/g;->f:Ljava/lang/Object;

    .line 11
    .line 12
    iget-object v7, v0, LO0/g;->i:Ljava/lang/Object;

    .line 13
    .line 14
    iget-object v8, v0, LO0/g;->g:Ljava/lang/Object;

    .line 15
    .line 16
    iget-object v9, v0, LO0/g;->h:Ljava/lang/Object;

    .line 17
    .line 18
    iget v10, v0, LO0/g;->e:I

    .line 19
    .line 20
    packed-switch v10, :pswitch_data_0

    .line 21
    .line 22
    .line 23
    move-object/from16 v1, p1

    .line 24
    .line 25
    check-cast v1, Ly/y;

    .line 26
    .line 27
    check-cast v9, Ly/f;

    .line 28
    .line 29
    iget-object v2, v9, Ly/f;->a:Ly/u;

    .line 30
    .line 31
    check-cast v8, LF0/y;

    .line 32
    .line 33
    iput-object v8, v1, Ly/y;->h:LF0/y;

    .line 34
    .line 35
    check-cast v7, LF0/m;

    .line 36
    .line 37
    iput-object v7, v1, Ly/y;->i:LF0/m;

    .line 38
    .line 39
    check-cast v6, LP/h;

    .line 40
    .line 41
    iput-object v6, v1, Ly/y;->c:LD1/j;

    .line 42
    .line 43
    check-cast v5, Lw/r;

    .line 44
    .line 45
    iput-object v5, v1, Ly/y;->d:LD1/j;

    .line 46
    .line 47
    if-eqz v2, :cond_0

    .line 48
    .line 49
    iget-object v5, v2, Ly/u;->r:Lw/Q;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    move-object v5, v4

    .line 53
    :goto_0
    iput-object v5, v1, Ly/y;->e:Lw/Q;

    .line 54
    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    iget-object v5, v2, Ly/u;->s:LA/b0;

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    move-object v5, v4

    .line 61
    :goto_1
    iput-object v5, v1, Ly/y;->f:LA/b0;

    .line 62
    .line 63
    if-eqz v2, :cond_2

    .line 64
    .line 65
    sget-object v4, Lr0/m0;->q:LG/T0;

    .line 66
    .line 67
    invoke-static {v2, v4}, Lq0/f;->i(Lq0/k;LG/p0;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    move-object v4, v2

    .line 72
    check-cast v4, Lr0/W0;

    .line 73
    .line 74
    :cond_2
    iput-object v4, v1, Ly/y;->g:Lr0/W0;

    .line 75
    .line 76
    return-object v3

    .line 77
    :pswitch_0
    move-object/from16 v10, p1

    .line 78
    .line 79
    check-cast v10, Lq0/F;

    .line 80
    .line 81
    invoke-virtual {v10}, Lq0/F;->a()V

    .line 82
    .line 83
    .line 84
    check-cast v8, Ly/m;

    .line 85
    .line 86
    iget-object v8, v8, Ly/m;->b:LG/f0;

    .line 87
    .line 88
    invoke-virtual {v8}, LG/f0;->g()F

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    const/4 v11, 0x0

    .line 93
    cmpg-float v12, v8, v11

    .line 94
    .line 95
    if-nez v12, :cond_3

    .line 96
    .line 97
    goto/16 :goto_8

    .line 98
    .line 99
    :cond_3
    check-cast v7, LF0/y;

    .line 100
    .line 101
    sget v12, Lz0/F;->c:I

    .line 102
    .line 103
    const/16 v12, 0x20

    .line 104
    .line 105
    iget-wide v13, v7, LF0/y;->b:J

    .line 106
    .line 107
    shr-long v12, v13, v12

    .line 108
    .line 109
    long-to-int v7, v12

    .line 110
    check-cast v9, LD/N;

    .line 111
    .line 112
    invoke-virtual {v9, v7}, LD/N;->a(I)I

    .line 113
    .line 114
    .line 115
    check-cast v6, Lw/Q;

    .line 116
    .line 117
    invoke-virtual {v6}, Lw/Q;->d()Lw/p0;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    if-eqz v6, :cond_4

    .line 122
    .line 123
    iget-object v6, v6, Lw/p0;->a:Lz0/D;

    .line 124
    .line 125
    invoke-virtual {v6, v7}, Lz0/D;->c(I)LY/e;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    goto :goto_2

    .line 130
    :cond_4
    new-instance v6, LY/e;

    .line 131
    .line 132
    invoke-direct {v6, v11, v11, v11, v11}, LY/e;-><init>(FFFF)V

    .line 133
    .line 134
    .line 135
    :goto_2
    sget v7, Lw/b0;->a:F

    .line 136
    .line 137
    invoke-virtual {v10, v7}, Lq0/F;->H(F)F

    .line 138
    .line 139
    .line 140
    move-result v7

    .line 141
    int-to-float v2, v2

    .line 142
    div-float v2, v7, v2

    .line 143
    .line 144
    iget v9, v6, LY/e;->a:F

    .line 145
    .line 146
    add-float/2addr v9, v2

    .line 147
    iget-object v10, v10, Lq0/F;->d:Lb0/b;

    .line 148
    .line 149
    invoke-interface {v10}, Lb0/d;->g()J

    .line 150
    .line 151
    .line 152
    move-result-wide v11

    .line 153
    invoke-static {v11, v12}, LY/i;->d(J)F

    .line 154
    .line 155
    .line 156
    move-result v11

    .line 157
    sub-float/2addr v11, v2

    .line 158
    invoke-static {v9, v11}, La/a;->r(FF)F

    .line 159
    .line 160
    .line 161
    move-result v9

    .line 162
    cmpg-float v11, v9, v2

    .line 163
    .line 164
    if-gez v11, :cond_5

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_5
    move v2, v9

    .line 168
    :goto_3
    iget v9, v6, LY/e;->b:F

    .line 169
    .line 170
    invoke-static {v2, v9}, LY/d;->z(FF)J

    .line 171
    .line 172
    .line 173
    move-result-wide v12

    .line 174
    iget v6, v6, LY/e;->d:F

    .line 175
    .line 176
    invoke-static {v2, v6}, LY/d;->z(FF)J

    .line 177
    .line 178
    .line 179
    move-result-wide v14

    .line 180
    iget-object v2, v10, Lb0/b;->d:Lb0/a;

    .line 181
    .line 182
    iget-object v11, v2, Lb0/a;->c:LZ/p;

    .line 183
    .line 184
    iget-object v2, v10, Lb0/b;->g:LZ/g;

    .line 185
    .line 186
    if-nez v2, :cond_6

    .line 187
    .line 188
    invoke-static {}, LZ/J;->g()LZ/g;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    invoke-virtual {v2, v1}, LZ/g;->l(I)V

    .line 193
    .line 194
    .line 195
    iput-object v2, v10, Lb0/b;->g:LZ/g;

    .line 196
    .line 197
    :cond_6
    check-cast v5, LZ/J;

    .line 198
    .line 199
    if-eqz v5, :cond_7

    .line 200
    .line 201
    invoke-interface {v10}, Lb0/d;->g()J

    .line 202
    .line 203
    .line 204
    move-result-wide v9

    .line 205
    invoke-virtual {v5, v8, v9, v10, v2}, LZ/J;->k(FJLZ/g;)V

    .line 206
    .line 207
    .line 208
    goto :goto_4

    .line 209
    :cond_7
    iget-object v5, v2, LZ/g;->a:Landroid/graphics/Paint;

    .line 210
    .line 211
    invoke-virtual {v5}, Landroid/graphics/Paint;->getAlpha()I

    .line 212
    .line 213
    .line 214
    move-result v5

    .line 215
    int-to-float v5, v5

    .line 216
    const/high16 v6, 0x437f0000    # 255.0f

    .line 217
    .line 218
    div-float/2addr v5, v6

    .line 219
    cmpg-float v5, v5, v8

    .line 220
    .line 221
    if-nez v5, :cond_8

    .line 222
    .line 223
    goto :goto_4

    .line 224
    :cond_8
    invoke-virtual {v2, v8}, LZ/g;->c(F)V

    .line 225
    .line 226
    .line 227
    :goto_4
    iget-object v5, v2, LZ/g;->d:LZ/l;

    .line 228
    .line 229
    invoke-static {v5, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v5

    .line 233
    if-nez v5, :cond_9

    .line 234
    .line 235
    invoke-virtual {v2, v4}, LZ/g;->f(LZ/l;)V

    .line 236
    .line 237
    .line 238
    :cond_9
    iget v5, v2, LZ/g;->b:I

    .line 239
    .line 240
    const/4 v6, 0x3

    .line 241
    invoke-static {v5, v6}, LZ/J;->m(II)Z

    .line 242
    .line 243
    .line 244
    move-result v5

    .line 245
    if-nez v5, :cond_a

    .line 246
    .line 247
    invoke-virtual {v2, v6}, LZ/g;->d(I)V

    .line 248
    .line 249
    .line 250
    :cond_a
    iget-object v5, v2, LZ/g;->a:Landroid/graphics/Paint;

    .line 251
    .line 252
    invoke-virtual {v5}, Landroid/graphics/Paint;->getStrokeWidth()F

    .line 253
    .line 254
    .line 255
    move-result v6

    .line 256
    cmpg-float v6, v6, v7

    .line 257
    .line 258
    if-nez v6, :cond_b

    .line 259
    .line 260
    goto :goto_5

    .line 261
    :cond_b
    invoke-virtual {v2, v7}, LZ/g;->k(F)V

    .line 262
    .line 263
    .line 264
    :goto_5
    invoke-virtual {v5}, Landroid/graphics/Paint;->getStrokeMiter()F

    .line 265
    .line 266
    .line 267
    move-result v6

    .line 268
    const/high16 v7, 0x40800000    # 4.0f

    .line 269
    .line 270
    cmpg-float v6, v6, v7

    .line 271
    .line 272
    if-nez v6, :cond_c

    .line 273
    .line 274
    goto :goto_6

    .line 275
    :cond_c
    iget-object v6, v2, LZ/g;->a:Landroid/graphics/Paint;

    .line 276
    .line 277
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setStrokeMiter(F)V

    .line 278
    .line 279
    .line 280
    :goto_6
    invoke-virtual {v2}, LZ/g;->a()I

    .line 281
    .line 282
    .line 283
    move-result v6

    .line 284
    const/4 v7, 0x0

    .line 285
    invoke-static {v6, v7}, LZ/J;->p(II)Z

    .line 286
    .line 287
    .line 288
    move-result v6

    .line 289
    if-nez v6, :cond_d

    .line 290
    .line 291
    invoke-virtual {v2, v7}, LZ/g;->i(I)V

    .line 292
    .line 293
    .line 294
    :cond_d
    invoke-virtual {v2}, LZ/g;->b()I

    .line 295
    .line 296
    .line 297
    move-result v6

    .line 298
    invoke-static {v6, v7}, LZ/J;->q(II)Z

    .line 299
    .line 300
    .line 301
    move-result v6

    .line 302
    if-nez v6, :cond_e

    .line 303
    .line 304
    invoke-virtual {v2, v7}, LZ/g;->j(I)V

    .line 305
    .line 306
    .line 307
    :cond_e
    invoke-static {v4, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    move-result v6

    .line 311
    if-nez v6, :cond_f

    .line 312
    .line 313
    iget-object v6, v2, LZ/g;->a:Landroid/graphics/Paint;

    .line 314
    .line 315
    invoke-virtual {v6, v4}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 316
    .line 317
    .line 318
    :cond_f
    invoke-virtual {v5}, Landroid/graphics/Paint;->isFilterBitmap()Z

    .line 319
    .line 320
    .line 321
    move-result v4

    .line 322
    if-ne v4, v1, :cond_10

    .line 323
    .line 324
    goto :goto_7

    .line 325
    :cond_10
    invoke-virtual {v2, v1}, LZ/g;->g(I)V

    .line 326
    .line 327
    .line 328
    :goto_7
    move-object/from16 v16, v2

    .line 329
    .line 330
    invoke-interface/range {v11 .. v16}, LZ/p;->i(JJLZ/g;)V

    .line 331
    .line 332
    .line 333
    :goto_8
    return-object v3

    .line 334
    :pswitch_1
    move-object/from16 v1, p1

    .line 335
    .line 336
    check-cast v1, LG/I;

    .line 337
    .line 338
    new-instance v1, LQ/h;

    .line 339
    .line 340
    check-cast v5, LG/c0;

    .line 341
    .line 342
    invoke-direct {v1, v5}, LQ/h;-><init>(LG/c0;)V

    .line 343
    .line 344
    .line 345
    check-cast v9, Le/k;

    .line 346
    .line 347
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 348
    .line 349
    .line 350
    const-string v3, "key"

    .line 351
    .line 352
    check-cast v6, Ljava/lang/String;

    .line 353
    .line 354
    invoke-static {v6, v3}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    check-cast v7, Lf/a;

    .line 358
    .line 359
    invoke-virtual {v9, v6}, Le/k;->c(Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    iget-object v3, v9, Le/k;->e:Ljava/util/LinkedHashMap;

    .line 363
    .line 364
    new-instance v4, Le/f;

    .line 365
    .line 366
    invoke-direct {v4, v7, v1}, Le/f;-><init>(Lf/a;Le/c;)V

    .line 367
    .line 368
    .line 369
    invoke-interface {v3, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    iget-object v3, v9, Le/k;->f:Ljava/util/LinkedHashMap;

    .line 373
    .line 374
    invoke-interface {v3, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 375
    .line 376
    .line 377
    move-result v4

    .line 378
    if-eqz v4, :cond_11

    .line 379
    .line 380
    invoke-virtual {v3, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v4

    .line 384
    invoke-interface {v3, v6}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    invoke-virtual {v1, v4}, LQ/h;->b(Ljava/lang/Object;)V

    .line 388
    .line 389
    .line 390
    :cond_11
    iget-object v3, v9, Le/k;->g:Landroid/os/Bundle;

    .line 391
    .line 392
    invoke-static {v6, v3}, Li0/c;->v(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v4

    .line 396
    check-cast v4, Le/b;

    .line 397
    .line 398
    if-eqz v4, :cond_12

    .line 399
    .line 400
    invoke-virtual {v3, v6}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 401
    .line 402
    .line 403
    iget v3, v4, Le/b;->d:I

    .line 404
    .line 405
    iget-object v4, v4, Le/b;->e:Landroid/content/Intent;

    .line 406
    .line 407
    invoke-virtual {v7, v4, v3}, Lf/a;->c(Landroid/content/Intent;I)Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v3

    .line 411
    invoke-virtual {v1, v3}, LQ/h;->b(Ljava/lang/Object;)V

    .line 412
    .line 413
    .line 414
    :cond_12
    new-instance v1, Le/j;

    .line 415
    .line 416
    invoke-direct {v1, v9, v6, v7}, Le/j;-><init>(Le/k;Ljava/lang/String;Lf/a;)V

    .line 417
    .line 418
    .line 419
    check-cast v8, Lc/a;

    .line 420
    .line 421
    iput-object v1, v8, Lc/a;->a:Le/j;

    .line 422
    .line 423
    new-instance v1, LO0/a;

    .line 424
    .line 425
    invoke-direct {v1, v2, v8}, LO0/a;-><init>(ILjava/lang/Object;)V

    .line 426
    .line 427
    .line 428
    return-object v1

    .line 429
    :pswitch_2
    move-object/from16 v2, p1

    .line 430
    .line 431
    check-cast v2, LG/I;

    .line 432
    .line 433
    check-cast v8, LO0/B;

    .line 434
    .line 435
    iget-object v2, v8, LO0/B;->r:Landroid/view/WindowManager$LayoutParams;

    .line 436
    .line 437
    iget-object v3, v8, LO0/B;->q:Landroid/view/WindowManager;

    .line 438
    .line 439
    invoke-interface {v3, v8, v2}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 440
    .line 441
    .line 442
    check-cast v6, Ljava/lang/String;

    .line 443
    .line 444
    check-cast v5, LL0/k;

    .line 445
    .line 446
    check-cast v9, Lkotlin/jvm/functions/Function0;

    .line 447
    .line 448
    check-cast v7, LO0/F;

    .line 449
    .line 450
    invoke-virtual {v8, v9, v7, v6, v5}, LO0/B;->i(Lkotlin/jvm/functions/Function0;LO0/F;Ljava/lang/String;LL0/k;)V

    .line 451
    .line 452
    .line 453
    new-instance v2, LO0/a;

    .line 454
    .line 455
    invoke-direct {v2, v1, v8}, LO0/a;-><init>(ILjava/lang/Object;)V

    .line 456
    .line 457
    .line 458
    return-object v2

    .line 459
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
