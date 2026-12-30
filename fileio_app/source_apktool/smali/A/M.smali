.class public final LA/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP1/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;LM1/w;I)V
    .locals 0

    .line 1
    iput p3, p0, LA/M;->d:I

    iput-object p1, p0, LA/M;->f:Ljava/lang/Object;

    iput-object p2, p0, LA/M;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function2;LD1/t;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LA/M;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    check-cast p1, Lx1/i;

    iput-object p1, p0, LA/M;->f:Ljava/lang/Object;

    iput-object p2, p0, LA/M;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lv1/d;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, LA/M;->d:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    instance-of v0, p2, LP1/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p2

    .line 11
    check-cast v0, LP1/l;

    .line 12
    .line 13
    iget v1, v0, LP1/l;->i:I

    .line 14
    .line 15
    const/high16 v2, -0x80000000

    .line 16
    .line 17
    and-int v3, v1, v2

    .line 18
    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    sub-int/2addr v1, v2

    .line 22
    iput v1, v0, LP1/l;->i:I

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v0, LP1/l;

    .line 26
    .line 27
    invoke-direct {v0, p0, p2}, LP1/l;-><init>(LA/M;Lv1/d;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object p2, v0, LP1/l;->h:Ljava/lang/Object;

    .line 31
    .line 32
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 33
    .line 34
    iget v2, v0, LP1/l;->i:I

    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    iget-object p1, v0, LP1/l;->k:Ljava/lang/Object;

    .line 42
    .line 43
    iget-object v0, v0, LP1/l;->g:LA/M;

    .line 44
    .line 45
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1

    .line 57
    :cond_2
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iput-object p0, v0, LP1/l;->g:LA/M;

    .line 61
    .line 62
    iput-object p1, v0, LP1/l;->k:Ljava/lang/Object;

    .line 63
    .line 64
    iput v3, v0, LP1/l;->i:I

    .line 65
    .line 66
    iget-object p2, p0, LA/M;->f:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p2, Lx1/i;

    .line 69
    .line 70
    invoke-interface {p2, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    if-ne p2, v1, :cond_3

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_3
    move-object v0, p0

    .line 78
    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    .line 79
    .line 80
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    if-nez p2, :cond_4

    .line 85
    .line 86
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 87
    .line 88
    :goto_2
    return-object v1

    .line 89
    :cond_4
    iget-object p2, v0, LA/M;->e:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast p2, LD1/t;

    .line 92
    .line 93
    iput-object p1, p2, LD1/t;->d:Ljava/lang/Object;

    .line 94
    .line 95
    new-instance p1, LQ1/a;

    .line 96
    .line 97
    invoke-direct {p1, v0}, LQ1/a;-><init>(LA/M;)V

    .line 98
    .line 99
    .line 100
    throw p1

    .line 101
    :pswitch_0
    check-cast p1, Lq/h;

    .line 102
    .line 103
    instance-of p2, p1, Lq/m;

    .line 104
    .line 105
    iget-object v0, p0, LA/M;->f:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v0, LC/y;

    .line 108
    .line 109
    if-eqz p2, :cond_6

    .line 110
    .line 111
    iget-boolean p2, v0, LC/y;->y:Z

    .line 112
    .line 113
    if-eqz p2, :cond_5

    .line 114
    .line 115
    check-cast p1, Lq/m;

    .line 116
    .line 117
    invoke-virtual {v0, p1}, LC/y;->y0(Lq/m;)V

    .line 118
    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_5
    iget-object p2, v0, LC/y;->z:Lj/x;

    .line 122
    .line 123
    invoke-virtual {p2, p1}, Lj/x;->a(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_6
    iget-object p2, v0, LC/y;->v:LC/F;

    .line 128
    .line 129
    if-nez p2, :cond_7

    .line 130
    .line 131
    new-instance p2, LC/F;

    .line 132
    .line 133
    iget-object v1, v0, LC/y;->u:LD/J;

    .line 134
    .line 135
    iget-boolean v2, v0, LC/y;->r:Z

    .line 136
    .line 137
    invoke-direct {p2, v1, v2}, LC/F;-><init>(Lkotlin/jvm/functions/Function0;Z)V

    .line 138
    .line 139
    .line 140
    invoke-static {v0}, Lq0/f;->m(Lq0/o;)V

    .line 141
    .line 142
    .line 143
    iput-object p2, v0, LC/y;->v:LC/F;

    .line 144
    .line 145
    :cond_7
    iget-object v0, p0, LA/M;->e:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v0, LM1/w;

    .line 148
    .line 149
    invoke-virtual {p2, p1, v0}, LC/F;->b(Lq/h;LM1/w;)V

    .line 150
    .line 151
    .line 152
    :goto_3
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 153
    .line 154
    return-object p1

    .line 155
    :pswitch_1
    check-cast p1, Lq/h;

    .line 156
    .line 157
    instance-of p2, p1, Lq/k;

    .line 158
    .line 159
    iget-object v0, p0, LA/M;->f:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v0, LC/a;

    .line 162
    .line 163
    if-eqz p2, :cond_9

    .line 164
    .line 165
    move-object v2, p1

    .line 166
    check-cast v2, Lq/k;

    .line 167
    .line 168
    iget-object p1, v0, LC/a;->k:LC/r;

    .line 169
    .line 170
    if-eqz p1, :cond_8

    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_8
    iget-object p1, v0, LC/a;->j:Landroid/view/ViewGroup;

    .line 174
    .line 175
    invoke-static {p1}, LC/C;->a(Landroid/view/ViewGroup;)LC/r;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    iput-object p1, v0, LC/a;->k:LC/r;

    .line 180
    .line 181
    invoke-static {p1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    :goto_4
    invoke-virtual {p1, v0}, LC/r;->a(LC/s;)LC/u;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    iget-wide v4, v0, LC/a;->n:J

    .line 189
    .line 190
    iget v6, v0, LC/a;->o:I

    .line 191
    .line 192
    iget-object p2, v0, LC/a;->h:LG/c0;

    .line 193
    .line 194
    invoke-interface {p2}, LG/S0;->getValue()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    check-cast p2, LZ/t;

    .line 199
    .line 200
    iget-wide v7, p2, LZ/t;->a:J

    .line 201
    .line 202
    iget-object p2, v0, LC/a;->i:LG/c0;

    .line 203
    .line 204
    invoke-interface {p2}, LG/S0;->getValue()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    check-cast p2, LC/h;

    .line 209
    .line 210
    iget v9, p2, LC/h;->d:F

    .line 211
    .line 212
    iget-object v10, v0, LC/a;->p:LA/K;

    .line 213
    .line 214
    iget-boolean v3, v0, LC/a;->f:Z

    .line 215
    .line 216
    move-object v1, p1

    .line 217
    invoke-virtual/range {v1 .. v10}, LC/u;->b(Lq/k;ZJIJFLkotlin/jvm/functions/Function0;)V

    .line 218
    .line 219
    .line 220
    iget-object p2, v0, LC/a;->l:LG/j0;

    .line 221
    .line 222
    invoke-virtual {p2, p1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    goto :goto_5

    .line 226
    :cond_9
    instance-of p2, p1, Lq/l;

    .line 227
    .line 228
    if-eqz p2, :cond_a

    .line 229
    .line 230
    check-cast p1, Lq/l;

    .line 231
    .line 232
    iget-object p1, p1, Lq/l;->a:Lq/k;

    .line 233
    .line 234
    iget-object p1, v0, LC/a;->l:LG/j0;

    .line 235
    .line 236
    invoke-virtual {p1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    check-cast p1, LC/u;

    .line 241
    .line 242
    if-eqz p1, :cond_c

    .line 243
    .line 244
    invoke-virtual {p1}, LC/u;->d()V

    .line 245
    .line 246
    .line 247
    goto :goto_5

    .line 248
    :cond_a
    instance-of p2, p1, Lq/j;

    .line 249
    .line 250
    if-eqz p2, :cond_b

    .line 251
    .line 252
    check-cast p1, Lq/j;

    .line 253
    .line 254
    iget-object p1, p1, Lq/j;->a:Lq/k;

    .line 255
    .line 256
    iget-object p1, v0, LC/a;->l:LG/j0;

    .line 257
    .line 258
    invoke-virtual {p1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    check-cast p1, LC/u;

    .line 263
    .line 264
    if-eqz p1, :cond_c

    .line 265
    .line 266
    invoke-virtual {p1}, LC/u;->d()V

    .line 267
    .line 268
    .line 269
    goto :goto_5

    .line 270
    :cond_b
    iget-object p2, v0, LC/a;->e:LC/F;

    .line 271
    .line 272
    iget-object v0, p0, LA/M;->e:Ljava/lang/Object;

    .line 273
    .line 274
    check-cast v0, LM1/w;

    .line 275
    .line 276
    invoke-virtual {p2, p1, v0}, LC/F;->b(Lq/h;LM1/w;)V

    .line 277
    .line 278
    .line 279
    :cond_c
    :goto_5
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 280
    .line 281
    return-object p1

    .line 282
    :pswitch_2
    check-cast p1, LY/c;

    .line 283
    .line 284
    iget-wide v0, p1, LY/c;->a:J

    .line 285
    .line 286
    iget-object p1, p0, LA/M;->f:Ljava/lang/Object;

    .line 287
    .line 288
    check-cast p1, Lm/d;

    .line 289
    .line 290
    invoke-virtual {p1}, Lm/d;->d()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    check-cast v2, LY/c;

    .line 295
    .line 296
    iget-wide v2, v2, LY/c;->a:J

    .line 297
    .line 298
    invoke-static {v2, v3}, LY/d;->b0(J)Z

    .line 299
    .line 300
    .line 301
    move-result v2

    .line 302
    sget-object v3, Lr1/m;->a:Lr1/m;

    .line 303
    .line 304
    if-eqz v2, :cond_e

    .line 305
    .line 306
    invoke-static {v0, v1}, LY/d;->b0(J)Z

    .line 307
    .line 308
    .line 309
    move-result v2

    .line 310
    if-eqz v2, :cond_e

    .line 311
    .line 312
    invoke-virtual {p1}, Lm/d;->d()Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    check-cast v2, LY/c;

    .line 317
    .line 318
    iget-wide v4, v2, LY/c;->a:J

    .line 319
    .line 320
    invoke-static {v4, v5}, LY/c;->e(J)F

    .line 321
    .line 322
    .line 323
    move-result v2

    .line 324
    invoke-static {v0, v1}, LY/c;->e(J)F

    .line 325
    .line 326
    .line 327
    move-result v4

    .line 328
    cmpg-float v2, v2, v4

    .line 329
    .line 330
    if-nez v2, :cond_d

    .line 331
    .line 332
    goto :goto_6

    .line 333
    :cond_d
    new-instance p2, LA/L;

    .line 334
    .line 335
    const/4 v2, 0x0

    .line 336
    invoke-direct {p2, p1, v0, v1, v2}, LA/L;-><init>(Lm/d;JLv1/d;)V

    .line 337
    .line 338
    .line 339
    const/4 p1, 0x3

    .line 340
    const/4 v0, 0x0

    .line 341
    iget-object v1, p0, LA/M;->e:Ljava/lang/Object;

    .line 342
    .line 343
    check-cast v1, LM1/w;

    .line 344
    .line 345
    invoke-static {v1, v2, v0, p2, p1}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 346
    .line 347
    .line 348
    goto :goto_7

    .line 349
    :cond_e
    :goto_6
    new-instance v2, LY/c;

    .line 350
    .line 351
    invoke-direct {v2, v0, v1}, LY/c;-><init>(J)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {p1, v2, p2}, Lm/d;->e(Ljava/lang/Object;Lv1/d;)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object p1

    .line 358
    sget-object p2, Lw1/a;->d:Lw1/a;

    .line 359
    .line 360
    if-ne p1, p2, :cond_f

    .line 361
    .line 362
    move-object v3, p1

    .line 363
    :cond_f
    :goto_7
    return-object v3

    .line 364
    nop

    .line 365
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
