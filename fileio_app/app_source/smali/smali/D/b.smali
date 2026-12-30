.class public final LD/b;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .line 1
    iput p2, p0, LD/b;->e:I

    iput-object p1, p0, LD/b;->f:Lkotlin/jvm/functions/Function2;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, LD/b;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LG/p;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/Number;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    and-int/lit8 p2, p2, 0x3

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    if-ne p2, v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, LG/p;->B()Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-nez p2, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {p1}, LG/p;->P()V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    const/4 p2, 0x0

    .line 31
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iget-object v0, p0, LD/b;->f:Lkotlin/jvm/functions/Function2;

    .line 36
    .line 37
    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    :goto_1
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 41
    .line 42
    return-object p1

    .line 43
    :pswitch_0
    check-cast p1, LG/p;

    .line 44
    .line 45
    check-cast p2, Ljava/lang/Number;

    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    and-int/lit8 p2, p2, 0x3

    .line 52
    .line 53
    const/4 v0, 0x2

    .line 54
    if-ne p2, v0, :cond_3

    .line 55
    .line 56
    invoke-virtual {p1}, LG/p;->B()Z

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    if-nez p2, :cond_2

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    invoke-virtual {p1}, LG/p;->P()V

    .line 64
    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_3
    :goto_2
    sget p2, LF/f;->e:F

    .line 68
    .line 69
    invoke-static {p2}, Landroidx/compose/foundation/layout/b;->d(F)LS/q;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    sget-object v0, LS/b;->d:LS/i;

    .line 74
    .line 75
    const/4 v1, 0x0

    .line 76
    invoke-static {v0, v1}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iget v2, p1, LG/p;->P:I

    .line 81
    .line 82
    invoke-virtual {p1}, LG/p;->m()LG/n0;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-static {p1, p2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    sget-object v4, Lq0/j;->c:Lq0/i;

    .line 91
    .line 92
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    sget-object v4, Lq0/i;->b:Lq0/n;

    .line 96
    .line 97
    invoke-virtual {p1}, LG/p;->Y()V

    .line 98
    .line 99
    .line 100
    iget-boolean v5, p1, LG/p;->O:Z

    .line 101
    .line 102
    if-eqz v5, :cond_4

    .line 103
    .line 104
    invoke-virtual {p1, v4}, LG/p;->l(Lq0/n;)V

    .line 105
    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_4
    invoke-virtual {p1}, LG/p;->h0()V

    .line 109
    .line 110
    .line 111
    :goto_3
    sget-object v4, Lq0/i;->e:Lq0/h;

    .line 112
    .line 113
    invoke-static {p1, v0, v4}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 114
    .line 115
    .line 116
    sget-object v0, Lq0/i;->d:Lq0/h;

    .line 117
    .line 118
    invoke-static {p1, v3, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 119
    .line 120
    .line 121
    sget-object v0, Lq0/i;->f:Lq0/h;

    .line 122
    .line 123
    iget-boolean v3, p1, LG/p;->O:Z

    .line 124
    .line 125
    if-nez v3, :cond_5

    .line 126
    .line 127
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    invoke-static {v3, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    if-nez v3, :cond_6

    .line 140
    .line 141
    :cond_5
    invoke-static {v2, p1, v2, v0}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 142
    .line 143
    .line 144
    :cond_6
    sget-object v0, Lq0/i;->c:Lq0/h;

    .line 145
    .line 146
    invoke-static {p1, p2, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 147
    .line 148
    .line 149
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    iget-object v0, p0, LD/b;->f:Lkotlin/jvm/functions/Function2;

    .line 154
    .line 155
    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    const/4 p2, 0x1

    .line 159
    invoke-virtual {p1, p2}, LG/p;->p(Z)V

    .line 160
    .line 161
    .line 162
    :goto_4
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 163
    .line 164
    return-object p1

    .line 165
    :pswitch_1
    check-cast p1, LG/p;

    .line 166
    .line 167
    check-cast p2, Ljava/lang/Number;

    .line 168
    .line 169
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 170
    .line 171
    .line 172
    move-result p2

    .line 173
    and-int/lit8 p2, p2, 0x3

    .line 174
    .line 175
    const/4 v0, 0x2

    .line 176
    if-ne p2, v0, :cond_8

    .line 177
    .line 178
    invoke-virtual {p1}, LG/p;->B()Z

    .line 179
    .line 180
    .line 181
    move-result p2

    .line 182
    if-nez p2, :cond_7

    .line 183
    .line 184
    goto :goto_5

    .line 185
    :cond_7
    invoke-virtual {p1}, LG/p;->P()V

    .line 186
    .line 187
    .line 188
    goto :goto_7

    .line 189
    :cond_8
    :goto_5
    sget p2, LF/f;->d:F

    .line 190
    .line 191
    invoke-static {p2}, Landroidx/compose/foundation/layout/b;->d(F)LS/q;

    .line 192
    .line 193
    .line 194
    move-result-object p2

    .line 195
    sget-object v0, LS/b;->d:LS/i;

    .line 196
    .line 197
    const/4 v1, 0x0

    .line 198
    invoke-static {v0, v1}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    iget v2, p1, LG/p;->P:I

    .line 203
    .line 204
    invoke-virtual {p1}, LG/p;->m()LG/n0;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    invoke-static {p1, p2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 209
    .line 210
    .line 211
    move-result-object p2

    .line 212
    sget-object v4, Lq0/j;->c:Lq0/i;

    .line 213
    .line 214
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 215
    .line 216
    .line 217
    sget-object v4, Lq0/i;->b:Lq0/n;

    .line 218
    .line 219
    invoke-virtual {p1}, LG/p;->Y()V

    .line 220
    .line 221
    .line 222
    iget-boolean v5, p1, LG/p;->O:Z

    .line 223
    .line 224
    if-eqz v5, :cond_9

    .line 225
    .line 226
    invoke-virtual {p1, v4}, LG/p;->l(Lq0/n;)V

    .line 227
    .line 228
    .line 229
    goto :goto_6

    .line 230
    :cond_9
    invoke-virtual {p1}, LG/p;->h0()V

    .line 231
    .line 232
    .line 233
    :goto_6
    sget-object v4, Lq0/i;->e:Lq0/h;

    .line 234
    .line 235
    invoke-static {p1, v0, v4}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 236
    .line 237
    .line 238
    sget-object v0, Lq0/i;->d:Lq0/h;

    .line 239
    .line 240
    invoke-static {p1, v3, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 241
    .line 242
    .line 243
    sget-object v0, Lq0/i;->f:Lq0/h;

    .line 244
    .line 245
    iget-boolean v3, p1, LG/p;->O:Z

    .line 246
    .line 247
    if-nez v3, :cond_a

    .line 248
    .line 249
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 254
    .line 255
    .line 256
    move-result-object v4

    .line 257
    invoke-static {v3, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v3

    .line 261
    if-nez v3, :cond_b

    .line 262
    .line 263
    :cond_a
    invoke-static {v2, p1, v2, v0}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 264
    .line 265
    .line 266
    :cond_b
    sget-object v0, Lq0/i;->c:Lq0/h;

    .line 267
    .line 268
    invoke-static {p1, p2, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 269
    .line 270
    .line 271
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 272
    .line 273
    .line 274
    move-result-object p2

    .line 275
    iget-object v0, p0, LD/b;->f:Lkotlin/jvm/functions/Function2;

    .line 276
    .line 277
    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    const/4 p2, 0x1

    .line 281
    invoke-virtual {p1, p2}, LG/p;->p(Z)V

    .line 282
    .line 283
    .line 284
    :goto_7
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 285
    .line 286
    return-object p1

    .line 287
    :pswitch_2
    check-cast p1, LG/p;

    .line 288
    .line 289
    check-cast p2, Ljava/lang/Number;

    .line 290
    .line 291
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 292
    .line 293
    .line 294
    move-result p2

    .line 295
    and-int/lit8 p2, p2, 0x3

    .line 296
    .line 297
    const/4 v0, 0x2

    .line 298
    if-ne p2, v0, :cond_d

    .line 299
    .line 300
    invoke-virtual {p1}, LG/p;->B()Z

    .line 301
    .line 302
    .line 303
    move-result p2

    .line 304
    if-nez p2, :cond_c

    .line 305
    .line 306
    goto :goto_8

    .line 307
    :cond_c
    invoke-virtual {p1}, LG/p;->P()V

    .line 308
    .line 309
    .line 310
    goto/16 :goto_a

    .line 311
    .line 312
    :cond_d
    :goto_8
    const/high16 p2, 0x3f800000    # 1.0f

    .line 313
    .line 314
    float-to-double v0, p2

    .line 315
    const-wide/16 v2, 0x0

    .line 316
    .line 317
    cmpl-double v0, v0, v2

    .line 318
    .line 319
    if-lez v0, :cond_11

    .line 320
    .line 321
    new-instance v0, Landroidx/compose/foundation/layout/LayoutWeightElement;

    .line 322
    .line 323
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 324
    .line 325
    .line 326
    invoke-static {p2, v1}, La/a;->r(FF)F

    .line 327
    .line 328
    .line 329
    move-result p2

    .line 330
    const/4 v1, 0x0

    .line 331
    invoke-direct {v0, p2, v1}, Landroidx/compose/foundation/layout/LayoutWeightElement;-><init>(FZ)V

    .line 332
    .line 333
    .line 334
    sget-object p2, LD/n;->h:Lr/H;

    .line 335
    .line 336
    invoke-static {v0, p2}, Landroidx/compose/foundation/layout/b;->h(LS/q;Lr/H;)LS/q;

    .line 337
    .line 338
    .line 339
    move-result-object p2

    .line 340
    sget-object v0, LS/b;->p:LS/g;

    .line 341
    .line 342
    new-instance v2, Landroidx/compose/foundation/layout/HorizontalAlignElement;

    .line 343
    .line 344
    invoke-direct {v2, v0}, Landroidx/compose/foundation/layout/HorizontalAlignElement;-><init>(LS/g;)V

    .line 345
    .line 346
    .line 347
    invoke-interface {p2, v2}, LS/q;->i(LS/q;)LS/q;

    .line 348
    .line 349
    .line 350
    move-result-object p2

    .line 351
    sget-object v0, LS/b;->d:LS/i;

    .line 352
    .line 353
    invoke-static {v0, v1}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    iget v2, p1, LG/p;->P:I

    .line 358
    .line 359
    invoke-virtual {p1}, LG/p;->m()LG/n0;

    .line 360
    .line 361
    .line 362
    move-result-object v3

    .line 363
    invoke-static {p1, p2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 364
    .line 365
    .line 366
    move-result-object p2

    .line 367
    sget-object v4, Lq0/j;->c:Lq0/i;

    .line 368
    .line 369
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 370
    .line 371
    .line 372
    sget-object v4, Lq0/i;->b:Lq0/n;

    .line 373
    .line 374
    invoke-virtual {p1}, LG/p;->Y()V

    .line 375
    .line 376
    .line 377
    iget-boolean v5, p1, LG/p;->O:Z

    .line 378
    .line 379
    if-eqz v5, :cond_e

    .line 380
    .line 381
    invoke-virtual {p1, v4}, LG/p;->l(Lq0/n;)V

    .line 382
    .line 383
    .line 384
    goto :goto_9

    .line 385
    :cond_e
    invoke-virtual {p1}, LG/p;->h0()V

    .line 386
    .line 387
    .line 388
    :goto_9
    sget-object v4, Lq0/i;->e:Lq0/h;

    .line 389
    .line 390
    invoke-static {p1, v0, v4}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 391
    .line 392
    .line 393
    sget-object v0, Lq0/i;->d:Lq0/h;

    .line 394
    .line 395
    invoke-static {p1, v3, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 396
    .line 397
    .line 398
    sget-object v0, Lq0/i;->f:Lq0/h;

    .line 399
    .line 400
    iget-boolean v3, p1, LG/p;->O:Z

    .line 401
    .line 402
    if-nez v3, :cond_f

    .line 403
    .line 404
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v3

    .line 408
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 409
    .line 410
    .line 411
    move-result-object v4

    .line 412
    invoke-static {v3, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 413
    .line 414
    .line 415
    move-result v3

    .line 416
    if-nez v3, :cond_10

    .line 417
    .line 418
    :cond_f
    invoke-static {v2, p1, v2, v0}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 419
    .line 420
    .line 421
    :cond_10
    sget-object v0, Lq0/i;->c:Lq0/h;

    .line 422
    .line 423
    invoke-static {p1, p2, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 424
    .line 425
    .line 426
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 427
    .line 428
    .line 429
    move-result-object p2

    .line 430
    iget-object v0, p0, LD/b;->f:Lkotlin/jvm/functions/Function2;

    .line 431
    .line 432
    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    const/4 p2, 0x1

    .line 436
    invoke-virtual {p1, p2}, LG/p;->p(Z)V

    .line 437
    .line 438
    .line 439
    :goto_a
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 440
    .line 441
    return-object p1

    .line 442
    :cond_11
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 443
    .line 444
    const-string p2, "invalid weight 1.0; must be greater than zero"

    .line 445
    .line 446
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    throw p1

    .line 450
    :pswitch_3
    check-cast p1, LG/p;

    .line 451
    .line 452
    check-cast p2, Ljava/lang/Number;

    .line 453
    .line 454
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 455
    .line 456
    .line 457
    move-result p2

    .line 458
    and-int/lit8 p2, p2, 0x3

    .line 459
    .line 460
    const/4 v0, 0x2

    .line 461
    if-ne p2, v0, :cond_13

    .line 462
    .line 463
    invoke-virtual {p1}, LG/p;->B()Z

    .line 464
    .line 465
    .line 466
    move-result p2

    .line 467
    if-nez p2, :cond_12

    .line 468
    .line 469
    goto :goto_b

    .line 470
    :cond_12
    invoke-virtual {p1}, LG/p;->P()V

    .line 471
    .line 472
    .line 473
    goto :goto_d

    .line 474
    :cond_13
    :goto_b
    sget-object p2, LS/n;->a:LS/n;

    .line 475
    .line 476
    sget-object v0, LD/n;->f:Lr/H;

    .line 477
    .line 478
    invoke-static {p2, v0}, Landroidx/compose/foundation/layout/b;->h(LS/q;Lr/H;)LS/q;

    .line 479
    .line 480
    .line 481
    move-result-object p2

    .line 482
    sget-object v0, LS/b;->q:LS/g;

    .line 483
    .line 484
    new-instance v1, Landroidx/compose/foundation/layout/HorizontalAlignElement;

    .line 485
    .line 486
    invoke-direct {v1, v0}, Landroidx/compose/foundation/layout/HorizontalAlignElement;-><init>(LS/g;)V

    .line 487
    .line 488
    .line 489
    invoke-interface {p2, v1}, LS/q;->i(LS/q;)LS/q;

    .line 490
    .line 491
    .line 492
    move-result-object p2

    .line 493
    sget-object v0, LS/b;->d:LS/i;

    .line 494
    .line 495
    const/4 v1, 0x0

    .line 496
    invoke-static {v0, v1}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 497
    .line 498
    .line 499
    move-result-object v0

    .line 500
    iget v2, p1, LG/p;->P:I

    .line 501
    .line 502
    invoke-virtual {p1}, LG/p;->m()LG/n0;

    .line 503
    .line 504
    .line 505
    move-result-object v3

    .line 506
    invoke-static {p1, p2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 507
    .line 508
    .line 509
    move-result-object p2

    .line 510
    sget-object v4, Lq0/j;->c:Lq0/i;

    .line 511
    .line 512
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 513
    .line 514
    .line 515
    sget-object v4, Lq0/i;->b:Lq0/n;

    .line 516
    .line 517
    invoke-virtual {p1}, LG/p;->Y()V

    .line 518
    .line 519
    .line 520
    iget-boolean v5, p1, LG/p;->O:Z

    .line 521
    .line 522
    if-eqz v5, :cond_14

    .line 523
    .line 524
    invoke-virtual {p1, v4}, LG/p;->l(Lq0/n;)V

    .line 525
    .line 526
    .line 527
    goto :goto_c

    .line 528
    :cond_14
    invoke-virtual {p1}, LG/p;->h0()V

    .line 529
    .line 530
    .line 531
    :goto_c
    sget-object v4, Lq0/i;->e:Lq0/h;

    .line 532
    .line 533
    invoke-static {p1, v0, v4}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 534
    .line 535
    .line 536
    sget-object v0, Lq0/i;->d:Lq0/h;

    .line 537
    .line 538
    invoke-static {p1, v3, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 539
    .line 540
    .line 541
    sget-object v0, Lq0/i;->f:Lq0/h;

    .line 542
    .line 543
    iget-boolean v3, p1, LG/p;->O:Z

    .line 544
    .line 545
    if-nez v3, :cond_15

    .line 546
    .line 547
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 548
    .line 549
    .line 550
    move-result-object v3

    .line 551
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 552
    .line 553
    .line 554
    move-result-object v4

    .line 555
    invoke-static {v3, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 556
    .line 557
    .line 558
    move-result v3

    .line 559
    if-nez v3, :cond_16

    .line 560
    .line 561
    :cond_15
    invoke-static {v2, p1, v2, v0}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 562
    .line 563
    .line 564
    :cond_16
    sget-object v0, Lq0/i;->c:Lq0/h;

    .line 565
    .line 566
    invoke-static {p1, p2, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 567
    .line 568
    .line 569
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 570
    .line 571
    .line 572
    move-result-object p2

    .line 573
    iget-object v0, p0, LD/b;->f:Lkotlin/jvm/functions/Function2;

    .line 574
    .line 575
    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 576
    .line 577
    .line 578
    const/4 p2, 0x1

    .line 579
    invoke-virtual {p1, p2}, LG/p;->p(Z)V

    .line 580
    .line 581
    .line 582
    :goto_d
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 583
    .line 584
    return-object p1

    .line 585
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
