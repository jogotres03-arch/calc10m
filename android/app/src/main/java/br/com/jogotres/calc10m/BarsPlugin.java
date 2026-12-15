package br.com.jogotres.calc10m;

import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

/** Deixa as barras do Android na cor do tema da calculadora. */
@CapacitorPlugin(name = "Bars")
public class BarsPlugin extends Plugin {

    /** Medidas do aparelho, para diagnosticar problemas de layout. */
    @PluginMethod
    public void info(PluginCall call) {
        getActivity().runOnUiThread(() -> {
            View content = getActivity().findViewById(android.R.id.content);
            View web = getBridge().getWebView();
            View decor = getActivity().getWindow().getDecorView();
            WindowInsetsCompat insets = ViewCompat.getRootWindowInsets(decor);
            int[] contentPos = new int[2];
            int[] webPos = new int[2];
            content.getLocationInWindow(contentPos);
            web.getLocationInWindow(webPos);
            String text = "Aparelho: " + Build.MANUFACTURER + " " + Build.MODEL
                + "\nAndroid: " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")"
                + "\nDensidade: " + getContext().getResources().getDisplayMetrics().density
                + "\nJanela: " + decor.getWidth() + "x" + decor.getHeight()
                + "\nConteúdo: y=" + contentPos[1] + " altura=" + content.getHeight()
                + " margens=" + content.getPaddingTop() + "/" + content.getPaddingBottom()
                + "\nWebView: y=" + webPos[1] + " altura=" + web.getHeight();
            if (insets != null) {
                text += "\nBarra de status: " + insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
                    + "\nNavegação: " + insets.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom
                    + "\nRecorte: " + insets.getInsets(WindowInsetsCompat.Type.displayCutout()).top;
            }
            JSObject result = new JSObject();
            result.put("text", text);
            call.resolve(result);
        });
    }

    @PluginMethod
    @SuppressWarnings("deprecation")
    public void setTheme(PluginCall call) {
        boolean dark = Boolean.TRUE.equals(call.getBoolean("dark", true));
        getActivity().runOnUiThread(() -> {
            int color = Color.parseColor(dark ? "#141310" : "#FDF9F3");
            Window window = getActivity().getWindow();
            // Android 15+: a cor vem do fundo atrás das barras; versões anteriores: da própria barra
            getActivity().findViewById(android.R.id.content).setBackgroundColor(color);
            window.setStatusBarColor(color);
            window.setNavigationBarColor(color);
            WindowInsetsControllerCompat bars = WindowCompat.getInsetsController(window, window.getDecorView());
            bars.setAppearanceLightStatusBars(!dark);
            bars.setAppearanceLightNavigationBars(!dark);
            call.resolve();
        });
    }
}
