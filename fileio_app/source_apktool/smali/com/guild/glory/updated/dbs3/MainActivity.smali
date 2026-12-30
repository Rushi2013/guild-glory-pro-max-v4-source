.class public final Lcom/guild/glory/updated/dbs3/MainActivity;
.super Lb/p;
.source "SourceFile"


# static fields
.field public static final $stable:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb/p;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onCreate(Landroid/os/Bundle;)V
    .locals 8

    .line 1
    invoke-super {p0, p1}, Lb/p;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance v1, Lb/I;

    .line 5
    .line 6
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v2, Lb/I;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    sget p1, Lb/q;->a:I

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    const-string p1, "window.decorView"

    .line 25
    .line 26
    invoke-static {v4, p1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-string v0, "view.resources"

    .line 34
    .line 35
    invoke-static {p1, v0}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p1, v0}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 46
    .line 47
    const/16 v0, 0x1e

    .line 48
    .line 49
    if-lt p1, v0, :cond_0

    .line 50
    .line 51
    new-instance p1, Lb/v;

    .line 52
    .line 53
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    const/16 v0, 0x1d

    .line 58
    .line 59
    if-lt p1, v0, :cond_1

    .line 60
    .line 61
    new-instance p1, Lb/u;

    .line 62
    .line 63
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    const/16 v0, 0x1c

    .line 68
    .line 69
    if-lt p1, v0, :cond_2

    .line 70
    .line 71
    new-instance p1, Lb/t;

    .line 72
    .line 73
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    const/16 v0, 0x1a

    .line 78
    .line 79
    if-lt p1, v0, :cond_3

    .line 80
    .line 81
    new-instance p1, Lb/s;

    .line 82
    .line 83
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_3
    new-instance p1, Lb/r;

    .line 88
    .line 89
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 90
    .line 91
    .line 92
    :goto_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    const-string v7, "window"

    .line 97
    .line 98
    invoke-static {v3, v7}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const/4 v5, 0x0

    .line 102
    const/4 v6, 0x0

    .line 103
    move-object v0, p1

    .line 104
    invoke-virtual/range {v0 .. v6}, LY/f;->B(Lb/I;Lb/I;Landroid/view/Window;Landroid/view/View;ZZ)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-static {v0, v7}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, v0}, LY/f;->i(Landroid/view/Window;)V

    .line 115
    .line 116
    .line 117
    sget-object p1, Lo1/c;->b:LO/o;

    .line 118
    .line 119
    sget-object v0, Lc/f;->a:Landroid/view/ViewGroup$LayoutParams;

    .line 120
    .line 121
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    const v1, 0x1020002

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    check-cast v0, Landroid/view/ViewGroup;

    .line 137
    .line 138
    const/4 v1, 0x0

    .line 139
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    instance-of v1, v0, Lr0/l0;

    .line 144
    .line 145
    const/4 v2, 0x0

    .line 146
    if-eqz v1, :cond_4

    .line 147
    .line 148
    check-cast v0, Lr0/l0;

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_4
    move-object v0, v2

    .line 152
    :goto_1
    if-eqz v0, :cond_5

    .line 153
    .line 154
    invoke-virtual {v0, v2}, Lr0/a;->setParentCompositionContext(LG/r;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0, p1}, Lr0/l0;->setContent(Lkotlin/jvm/functions/Function2;)V

    .line 158
    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_5
    new-instance v0, Lr0/l0;

    .line 162
    .line 163
    invoke-direct {v0, p0}, Lr0/l0;-><init>(Lcom/guild/glory/updated/dbs3/MainActivity;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0, v2}, Lr0/a;->setParentCompositionContext(LG/r;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0, p1}, Lr0/l0;->setContent(Lkotlin/jvm/functions/Function2;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    invoke-static {p1}, Landroidx/lifecycle/J;->d(Landroid/view/View;)Landroidx/lifecycle/u;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    if-nez v1, :cond_6

    .line 185
    .line 186
    invoke-static {p1, p0}, Landroidx/lifecycle/J;->h(Landroid/view/View;Landroidx/lifecycle/u;)V

    .line 187
    .line 188
    .line 189
    :cond_6
    invoke-static {p1}, Landroidx/lifecycle/J;->e(Landroid/view/View;)Landroidx/lifecycle/U;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    if-nez v1, :cond_7

    .line 194
    .line 195
    const v1, 0x7f050056

    .line 196
    .line 197
    .line 198
    invoke-virtual {p1, v1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    :cond_7
    invoke-static {p1}, LY/h;->t(Landroid/view/View;)Lk1/g;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    if-nez v1, :cond_8

    .line 206
    .line 207
    const v1, 0x7f050055

    .line 208
    .line 209
    .line 210
    invoke-virtual {p1, v1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    :cond_8
    sget-object p1, Lc/f;->a:Landroid/view/ViewGroup$LayoutParams;

    .line 214
    .line 215
    invoke-virtual {p0, v0, p1}, Lb/p;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 216
    .line 217
    .line 218
    :goto_2
    return-void
.end method
