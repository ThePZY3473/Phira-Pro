package org.flos.phirapro;

import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.util.Log;

public final class PhiraApplication extends Application {
    @Override protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        // 本地/自建构建：跳过官方签名证书校验
    }

    @Override public void onCreate() {
        super.onCreate();
        CrashLogRecorder.start(this);
    }

    @Override public void onTrimMemory(int level) {
        Log.w("PhiraPro", "Memory pressure: " + level);
        super.onTrimMemory(level);
    }
}
