.class public final LD/W;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LD/W;->e:I

    iput-object p1, p0, LD/W;->g:Ljava/lang/Object;

    iput-object p2, p0, LD/W;->h:Ljava/lang/Object;

    iput-object p3, p0, LD/W;->f:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lo/c;LS/q;LA/y;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LD/W;->e:I

    .line 2
    iput-object p1, p0, LD/W;->h:Ljava/lang/Object;

    iput-object p2, p0, LD/W;->g:Ljava/lang/Object;

    iput-object p3, p0, LD/W;->f:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, LD/W;->e:I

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
    iget-object p2, p0, LD/W;->g:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p2, Lr0/w;

    .line 33
    .line 34
    iget-object v0, p0, LD/W;->f:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, LO/o;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    iget-object v2, p0, LD/W;->h:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v2, Lr0/d0;

    .line 42
    .line 43
    invoke-static {p2, v2, v0, p1, v1}, Lr0/m0;->a(Lq0/f0;Lr0/d0;LO/o;LG/p;I)V

    .line 44
    .line 45
    .line 46
    :goto_1
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 47
    .line 48
    return-object p1

    .line 49
    :pswitch_0
    check-cast p1, Ljava/lang/Number;

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    check-cast p2, Ljava/lang/Number;

    .line 56
    .line 57
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    .line 58
    .line 59
    .line 60
    iget-object p2, p0, LD/W;->g:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p2, LD1/q;

    .line 63
    .line 64
    iget v0, p2, LD1/q;->d:F

    .line 65
    .line 66
    sub-float/2addr p1, v0

    .line 67
    iget-object v0, p0, LD/W;->h:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v0, Lp/u0;

    .line 70
    .line 71
    invoke-virtual {v0, p1}, Lp/u0;->c(F)F

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    invoke-virtual {v0, p1}, Lp/u0;->g(F)J

    .line 76
    .line 77
    .line 78
    move-result-wide v1

    .line 79
    iget-object p1, p0, LD/W;->f:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast p1, Lp/r0;

    .line 82
    .line 83
    iget-object p1, p1, Lp/r0;->a:Lp/u0;

    .line 84
    .line 85
    iget-object v3, p1, Lp/u0;->h:Lp/U;

    .line 86
    .line 87
    const/4 v4, 0x1

    .line 88
    invoke-static {p1, v3, v1, v2, v4}, Lp/u0;->a(Lp/u0;Lp/U;JI)J

    .line 89
    .line 90
    .line 91
    move-result-wide v1

    .line 92
    invoke-virtual {v0, v1, v2}, Lp/u0;->f(J)F

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    invoke-virtual {v0, p1}, Lp/u0;->c(F)F

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    iget v0, p2, LD1/q;->d:F

    .line 101
    .line 102
    add-float/2addr v0, p1

    .line 103
    iput v0, p2, LD1/q;->d:F

    .line 104
    .line 105
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 106
    .line 107
    return-object p1

    .line 108
    :pswitch_1
    check-cast p1, LG/p;

    .line 109
    .line 110
    check-cast p2, Ljava/lang/Number;

    .line 111
    .line 112
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    and-int/lit8 p2, p2, 0x3

    .line 117
    .line 118
    const/4 v0, 0x2

    .line 119
    if-ne p2, v0, :cond_3

    .line 120
    .line 121
    invoke-virtual {p1}, LG/p;->B()Z

    .line 122
    .line 123
    .line 124
    move-result p2

    .line 125
    if-nez p2, :cond_2

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_2
    invoke-virtual {p1}, LG/p;->P()V

    .line 129
    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_3
    :goto_2
    new-instance p2, LA/J;

    .line 133
    .line 134
    iget-object v0, p0, LD/W;->f:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v0, LA/y;

    .line 137
    .line 138
    iget-object v1, p0, LD/W;->h:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v1, Lo/c;

    .line 141
    .line 142
    const/4 v2, 0x3

    .line 143
    invoke-direct {p2, v0, v2, v1}, LA/J;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    const v0, 0x44f1a924

    .line 147
    .line 148
    .line 149
    invoke-static {v0, p2, p1}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    iget-object v0, p0, LD/W;->g:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v0, LS/q;

    .line 156
    .line 157
    const/16 v2, 0x180

    .line 158
    .line 159
    invoke-static {v1, v0, p2, p1, v2}, Lo/p;->a(Lo/c;LS/q;LO/o;LG/p;I)V

    .line 160
    .line 161
    .line 162
    :goto_3
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 163
    .line 164
    return-object p1

    .line 165
    :pswitch_2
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
    if-ne p2, v0, :cond_5

    .line 177
    .line 178
    invoke-virtual {p1}, LG/p;->B()Z

    .line 179
    .line 180
    .line 181
    move-result p2

    .line 182
    if-nez p2, :cond_4

    .line 183
    .line 184
    goto :goto_4

    .line 185
    :cond_4
    invoke-virtual {p1}, LG/p;->P()V

    .line 186
    .line 187
    .line 188
    goto/16 :goto_a

    .line 189
    .line 190
    :cond_5
    :goto_4
    const/high16 p2, 0x3f800000    # 1.0f

    .line 191
    .line 192
    invoke-static {p2}, Lr/N;->a(F)LS/q;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    iget-object p2, p0, LD/W;->g:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast p2, Lkotlin/jvm/functions/Function2;

    .line 199
    .line 200
    const/4 v6, 0x0

    .line 201
    if-eqz p2, :cond_6

    .line 202
    .line 203
    sget p2, LD/Z;->c:F

    .line 204
    .line 205
    :goto_5
    move v1, p2

    .line 206
    goto :goto_6

    .line 207
    :cond_6
    int-to-float p2, v6

    .line 208
    goto :goto_5

    .line 209
    :goto_6
    iget-object p2, p0, LD/W;->h:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast p2, Lkotlin/jvm/functions/Function2;

    .line 212
    .line 213
    if-eqz p2, :cond_7

    .line 214
    .line 215
    sget p2, LD/Z;->c:F

    .line 216
    .line 217
    :goto_7
    move v3, p2

    .line 218
    goto :goto_8

    .line 219
    :cond_7
    int-to-float p2, v6

    .line 220
    goto :goto_7

    .line 221
    :goto_8
    const/4 v4, 0x0

    .line 222
    const/16 v5, 0xa

    .line 223
    .line 224
    const/4 v2, 0x0

    .line 225
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/layout/b;->m(LS/q;FFFFI)LS/q;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    sget-object v0, LS/b;->d:LS/i;

    .line 230
    .line 231
    invoke-static {v0, v6}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    iget v1, p1, LG/p;->P:I

    .line 236
    .line 237
    invoke-virtual {p1}, LG/p;->m()LG/n0;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    invoke-static {p1, p2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 242
    .line 243
    .line 244
    move-result-object p2

    .line 245
    sget-object v3, Lq0/j;->c:Lq0/i;

    .line 246
    .line 247
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 248
    .line 249
    .line 250
    sget-object v3, Lq0/i;->b:Lq0/n;

    .line 251
    .line 252
    invoke-virtual {p1}, LG/p;->Y()V

    .line 253
    .line 254
    .line 255
    iget-boolean v4, p1, LG/p;->O:Z

    .line 256
    .line 257
    if-eqz v4, :cond_8

    .line 258
    .line 259
    invoke-virtual {p1, v3}, LG/p;->l(Lq0/n;)V

    .line 260
    .line 261
    .line 262
    goto :goto_9

    .line 263
    :cond_8
    invoke-virtual {p1}, LG/p;->h0()V

    .line 264
    .line 265
    .line 266
    :goto_9
    sget-object v3, Lq0/i;->e:Lq0/h;

    .line 267
    .line 268
    invoke-static {p1, v0, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 269
    .line 270
    .line 271
    sget-object v0, Lq0/i;->d:Lq0/h;

    .line 272
    .line 273
    invoke-static {p1, v2, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 274
    .line 275
    .line 276
    sget-object v0, Lq0/i;->f:Lq0/h;

    .line 277
    .line 278
    iget-boolean v2, p1, LG/p;->O:Z

    .line 279
    .line 280
    if-nez v2, :cond_9

    .line 281
    .line 282
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    invoke-static {v2, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    if-nez v2, :cond_a

    .line 295
    .line 296
    :cond_9
    invoke-static {v1, p1, v1, v0}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 297
    .line 298
    .line 299
    :cond_a
    sget-object v0, Lq0/i;->c:Lq0/h;

    .line 300
    .line 301
    invoke-static {p1, p2, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 302
    .line 303
    .line 304
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 305
    .line 306
    .line 307
    move-result-object p2

    .line 308
    iget-object v0, p0, LD/W;->f:Ljava/lang/Object;

    .line 309
    .line 310
    check-cast v0, LO/o;

    .line 311
    .line 312
    invoke-virtual {v0, p1, p2}, LO/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    const/4 p2, 0x1

    .line 316
    invoke-virtual {p1, p2}, LG/p;->p(Z)V

    .line 317
    .line 318
    .line 319
    :goto_a
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 320
    .line 321
    return-object p1

    .line 322
    :pswitch_3
    check-cast p1, LG/p;

    .line 323
    .line 324
    check-cast p2, Ljava/lang/Number;

    .line 325
    .line 326
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 327
    .line 328
    .line 329
    move-result p2

    .line 330
    and-int/lit8 p2, p2, 0x3

    .line 331
    .line 332
    const/4 v0, 0x2

    .line 333
    if-ne p2, v0, :cond_c

    .line 334
    .line 335
    invoke-virtual {p1}, LG/p;->B()Z

    .line 336
    .line 337
    .line 338
    move-result p2

    .line 339
    if-nez p2, :cond_b

    .line 340
    .line 341
    goto :goto_b

    .line 342
    :cond_b
    invoke-virtual {p1}, LG/p;->P()V

    .line 343
    .line 344
    .line 345
    goto :goto_d

    .line 346
    :cond_c
    :goto_b
    sget p2, LD/Z;->d:F

    .line 347
    .line 348
    iget-object v0, p0, LD/W;->g:Ljava/lang/Object;

    .line 349
    .line 350
    check-cast v0, LS/q;

    .line 351
    .line 352
    const/4 v1, 0x0

    .line 353
    const/4 v2, 0x1

    .line 354
    invoke-static {v0, v1, p2, v2}, Landroidx/compose/foundation/layout/b;->k(LS/q;FFI)LS/q;

    .line 355
    .line 356
    .line 357
    move-result-object p2

    .line 358
    invoke-static {p2}, Landroidx/compose/foundation/layout/b;->s(LS/q;)LS/q;

    .line 359
    .line 360
    .line 361
    move-result-object p2

    .line 362
    iget-object v0, p0, LD/W;->h:Ljava/lang/Object;

    .line 363
    .line 364
    check-cast v0, Ln/o0;

    .line 365
    .line 366
    invoke-static {p2, v0}, LY/d;->p0(LS/q;Ln/o0;)LS/q;

    .line 367
    .line 368
    .line 369
    move-result-object p2

    .line 370
    sget-object v0, Lr/j;->c:Lr/d;

    .line 371
    .line 372
    sget-object v1, LS/b;->p:LS/g;

    .line 373
    .line 374
    const/4 v3, 0x0

    .line 375
    invoke-static {v0, v1, p1, v3}, Lr/r;->a(Lr/h;LS/g;LG/p;I)Lr/t;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    iget v1, p1, LG/p;->P:I

    .line 380
    .line 381
    invoke-virtual {p1}, LG/p;->m()LG/n0;

    .line 382
    .line 383
    .line 384
    move-result-object v3

    .line 385
    invoke-static {p1, p2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 386
    .line 387
    .line 388
    move-result-object p2

    .line 389
    sget-object v4, Lq0/j;->c:Lq0/i;

    .line 390
    .line 391
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 392
    .line 393
    .line 394
    sget-object v4, Lq0/i;->b:Lq0/n;

    .line 395
    .line 396
    invoke-virtual {p1}, LG/p;->Y()V

    .line 397
    .line 398
    .line 399
    iget-boolean v5, p1, LG/p;->O:Z

    .line 400
    .line 401
    if-eqz v5, :cond_d

    .line 402
    .line 403
    invoke-virtual {p1, v4}, LG/p;->l(Lq0/n;)V

    .line 404
    .line 405
    .line 406
    goto :goto_c

    .line 407
    :cond_d
    invoke-virtual {p1}, LG/p;->h0()V

    .line 408
    .line 409
    .line 410
    :goto_c
    sget-object v4, Lq0/i;->e:Lq0/h;

    .line 411
    .line 412
    invoke-static {p1, v0, v4}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 413
    .line 414
    .line 415
    sget-object v0, Lq0/i;->d:Lq0/h;

    .line 416
    .line 417
    invoke-static {p1, v3, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 418
    .line 419
    .line 420
    sget-object v0, Lq0/i;->f:Lq0/h;

    .line 421
    .line 422
    iget-boolean v3, p1, LG/p;->O:Z

    .line 423
    .line 424
    if-nez v3, :cond_e

    .line 425
    .line 426
    invoke-virtual {p1}, LG/p;->K()Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object v3

    .line 430
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 431
    .line 432
    .line 433
    move-result-object v4

    .line 434
    invoke-static {v3, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    move-result v3

    .line 438
    if-nez v3, :cond_f

    .line 439
    .line 440
    :cond_e
    invoke-static {v1, p1, v1, v0}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 441
    .line 442
    .line 443
    :cond_f
    sget-object v0, Lq0/i;->c:Lq0/h;

    .line 444
    .line 445
    invoke-static {p1, p2, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 446
    .line 447
    .line 448
    sget-object p2, Lr/u;->a:Lr/u;

    .line 449
    .line 450
    const/4 v0, 0x6

    .line 451
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 452
    .line 453
    .line 454
    move-result-object v0

    .line 455
    iget-object v1, p0, LD/W;->f:Ljava/lang/Object;

    .line 456
    .line 457
    check-cast v1, LO/o;

    .line 458
    .line 459
    invoke-virtual {v1, p2, p1, v0}, LO/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 460
    .line 461
    .line 462
    invoke-virtual {p1, v2}, LG/p;->p(Z)V

    .line 463
    .line 464
    .line 465
    :goto_d
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 466
    .line 467
    return-object p1

    .line 468
    nop

    .line 469
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
