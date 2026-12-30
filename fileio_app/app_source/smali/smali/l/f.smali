.class public final Ll/f;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# static fields
.field public static final e:Ll/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ll/f;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, LD1/j;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ll/f;->e:Ll/f;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LL0/j;

    .line 2
    .line 3
    iget-wide v0, p1, LL0/j;->a:J

    .line 4
    .line 5
    check-cast p2, LL0/j;

    .line 6
    .line 7
    iget-wide p1, p2, LL0/j;->a:J

    .line 8
    .line 9
    sget-object p1, Lm/v0;->a:Ljava/lang/Object;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-static {p1, p1}, Li0/c;->c(II)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    new-instance p2, LL0/j;

    .line 17
    .line 18
    invoke-direct {p2, v0, v1}, LL0/j;-><init>(J)V

    .line 19
    .line 20
    .line 21
    const/high16 v0, 0x43c80000    # 400.0f

    .line 22
    .line 23
    invoke-static {v0, p2, p1}, Lm/e;->k(FLjava/lang/Object;I)Lm/Q;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method
