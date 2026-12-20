package id.canacreid.sakuku;

import android.graphics.Color;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

/**
 * Plugin kecil untuk menyamakan warna latar window (area belakang status bar / navigation bar)
 * dengan tema aplikasi, termasuk pada WebView lama yang belum mendukung env(safe-area-inset-*).
 */
@CapacitorPlugin(name = "SystemChrome")
public class SystemChromePlugin extends Plugin {

    @PluginMethod
    public void setBackgroundColor(PluginCall call) {
        String color = call.getString("color", "#f8fafc");
        final int parsed;
        try {
            parsed = Color.parseColor(color);
        } catch (IllegalArgumentException e) {
            call.reject("Warna tidak valid", e);
            return;
        }

        getActivity().runOnUiThread(() -> {
            if (getActivity() != null) {
                getActivity().getWindow().getDecorView().setBackgroundColor(parsed);
            }
        });
        call.resolve();
    }
}
