.class public final synthetic Lcom/softworks/ytlite/UsageSync$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f$0:J

.field public final synthetic f$1:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(JLandroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/softworks/ytlite/UsageSync$$ExternalSyntheticLambda0;->f$0:J

    iput-object p3, p0, Lcom/softworks/ytlite/UsageSync$$ExternalSyntheticLambda0;->f$1:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-wide v0, p0, Lcom/softworks/ytlite/UsageSync$$ExternalSyntheticLambda0;->f$0:J

    iget-object v2, p0, Lcom/softworks/ytlite/UsageSync$$ExternalSyntheticLambda0;->f$1:Landroid/content/Context;

    invoke-static {v0, v1, v2}, Lcom/softworks/ytlite/UsageSync;->$r8$lambda$QxJGagDRoAV9UVTuVCsIErelsm8(JLandroid/content/Context;)V

    return-void
.end method
