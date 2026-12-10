package vn.chuongthi.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/** Đặt lại các nhắc nhở sau khi khởi động lại máy hoặc cập nhật app. */
public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent intent) {
        ReminderScheduler.apply(c);
    }
}
