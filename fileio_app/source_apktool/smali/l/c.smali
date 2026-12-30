.class public final Ll/c;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# static fields
.field public static final f:Ll/c;

.field public static final g:Ll/c;

.field public static final h:Ll/c;

.field public static final i:Ll/c;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ll/c;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, Ll/c;-><init>(II)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Ll/c;->f:Ll/c;

    .line 9
    .line 10
    new-instance v0, Ll/c;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-direct {v0, v1, v2}, Ll/c;-><init>(II)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Ll/c;->g:Ll/c;

    .line 18
    .line 19
    new-instance v0, Ll/c;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    const/4 v2, 0x2

    .line 23
    invoke-direct {v0, v1, v2}, Ll/c;-><init>(II)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Ll/c;->h:Ll/c;

    .line 27
    .line 28
    new-instance v0, Ll/c;

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    const/4 v2, 0x3

    .line 32
    invoke-direct {v0, v1, v2}, Ll/c;-><init>(II)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Ll/c;->i:Ll/c;

    .line 36
    .line 37
    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    iput p2, p0, Ll/c;->e:I

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Ll/c;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lm/b0;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x7

    .line 11
    invoke-static {p1, v0, v1}, Lm/e;->k(FLjava/lang/Object;I)Lm/Q;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :pswitch_0
    check-cast p1, Lm/l;

    .line 17
    .line 18
    iget v0, p1, Lm/l;->a:F

    .line 19
    .line 20
    iget p1, p1, Lm/l;->b:F

    .line 21
    .line 22
    invoke-static {v0, p1}, LZ/J;->i(FF)J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    new-instance p1, LZ/T;

    .line 27
    .line 28
    invoke-direct {p1, v0, v1}, LZ/T;-><init>(J)V

    .line 29
    .line 30
    .line 31
    return-object p1

    .line 32
    :pswitch_1
    check-cast p1, LZ/T;

    .line 33
    .line 34
    iget-wide v0, p1, LZ/T;->a:J

    .line 35
    .line 36
    new-instance p1, Lm/l;

    .line 37
    .line 38
    invoke-static {v0, v1}, LZ/T;->b(J)F

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-static {v0, v1}, LZ/T;->c(J)F

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-direct {p1, v2, v0}, Lm/l;-><init>(FF)V

    .line 47
    .line 48
    .line 49
    :pswitch_2
    return-object p1

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
