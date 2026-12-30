.class public final Ll/w;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ll/D;

.field public final synthetic g:Ll/E;


# direct methods
.method public synthetic constructor <init>(Ll/D;Ll/E;I)V
    .locals 0

    .line 1
    iput p3, p0, Ll/w;->e:I

    iput-object p1, p0, Ll/w;->f:Ll/D;

    iput-object p2, p0, Ll/w;->g:Ll/E;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Ll/w;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ll/u;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/high16 v0, 0x3f800000    # 1.0f

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    if-eq p1, v1, :cond_1

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    if-ne p1, v1, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Ll/w;->g:Ll/E;

    .line 23
    .line 24
    iget-object p1, p1, Ll/E;->a:Ll/L;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, LM1/o;

    .line 28
    .line 29
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    :goto_0
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :pswitch_0
    check-cast p1, Lm/b0;

    .line 39
    .line 40
    sget-object v0, Ll/u;->d:Ll/u;

    .line 41
    .line 42
    sget-object v1, Ll/u;->e:Ll/u;

    .line 43
    .line 44
    invoke-interface {p1, v0, v1}, Lm/b0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    sget-object p1, Ll/z;->b:Lm/Q;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    sget-object v0, Ll/u;->f:Ll/u;

    .line 54
    .line 55
    invoke-interface {p1, v1, v0}, Lm/b0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    iget-object p1, p0, Ll/w;->g:Ll/E;

    .line 62
    .line 63
    iget-object p1, p1, Ll/E;->a:Ll/L;

    .line 64
    .line 65
    sget-object p1, Ll/z;->b:Lm/Q;

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    sget-object p1, Ll/z;->b:Lm/Q;

    .line 69
    .line 70
    :goto_1
    return-object p1

    .line 71
    :pswitch_1
    check-cast p1, Ll/u;

    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    const/high16 v0, 0x3f800000    # 1.0f

    .line 78
    .line 79
    if-eqz p1, :cond_5

    .line 80
    .line 81
    const/4 v1, 0x1

    .line 82
    if-eq p1, v1, :cond_6

    .line 83
    .line 84
    const/4 v1, 0x2

    .line 85
    if-ne p1, v1, :cond_4

    .line 86
    .line 87
    iget-object p1, p0, Ll/w;->g:Ll/E;

    .line 88
    .line 89
    iget-object p1, p1, Ll/E;->a:Ll/L;

    .line 90
    .line 91
    iget-object p1, p1, Ll/L;->a:Ll/F;

    .line 92
    .line 93
    if-eqz p1, :cond_6

    .line 94
    .line 95
    iget v0, p1, Ll/F;->a:F

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_4
    new-instance p1, LM1/o;

    .line 99
    .line 100
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 101
    .line 102
    .line 103
    throw p1

    .line 104
    :cond_5
    iget-object p1, p0, Ll/w;->f:Ll/D;

    .line 105
    .line 106
    iget-object p1, p1, Ll/D;->a:Ll/L;

    .line 107
    .line 108
    iget-object p1, p1, Ll/L;->a:Ll/F;

    .line 109
    .line 110
    if-eqz p1, :cond_6

    .line 111
    .line 112
    iget v0, p1, Ll/F;->a:F

    .line 113
    .line 114
    :cond_6
    :goto_2
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    return-object p1

    .line 119
    :pswitch_2
    check-cast p1, Lm/b0;

    .line 120
    .line 121
    sget-object v0, Ll/u;->d:Ll/u;

    .line 122
    .line 123
    sget-object v1, Ll/u;->e:Ll/u;

    .line 124
    .line 125
    invoke-interface {p1, v0, v1}, Lm/b0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_8

    .line 130
    .line 131
    iget-object p1, p0, Ll/w;->f:Ll/D;

    .line 132
    .line 133
    iget-object p1, p1, Ll/D;->a:Ll/L;

    .line 134
    .line 135
    iget-object p1, p1, Ll/L;->a:Ll/F;

    .line 136
    .line 137
    if-eqz p1, :cond_7

    .line 138
    .line 139
    iget-object p1, p1, Ll/F;->b:Lm/y;

    .line 140
    .line 141
    if-nez p1, :cond_b

    .line 142
    .line 143
    :cond_7
    sget-object p1, Ll/z;->b:Lm/Q;

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_8
    sget-object v0, Ll/u;->f:Ll/u;

    .line 147
    .line 148
    invoke-interface {p1, v1, v0}, Lm/b0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    if-eqz p1, :cond_a

    .line 153
    .line 154
    iget-object p1, p0, Ll/w;->g:Ll/E;

    .line 155
    .line 156
    iget-object p1, p1, Ll/E;->a:Ll/L;

    .line 157
    .line 158
    iget-object p1, p1, Ll/L;->a:Ll/F;

    .line 159
    .line 160
    if-eqz p1, :cond_9

    .line 161
    .line 162
    iget-object p1, p1, Ll/F;->b:Lm/y;

    .line 163
    .line 164
    if-nez p1, :cond_b

    .line 165
    .line 166
    :cond_9
    sget-object p1, Ll/z;->b:Lm/Q;

    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_a
    sget-object p1, Ll/z;->b:Lm/Q;

    .line 170
    .line 171
    :cond_b
    :goto_3
    return-object p1

    .line 172
    nop

    .line 173
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
