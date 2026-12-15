package br.com.jogotres.calc10m;

import android.graphics.Color;
import android.view.Window;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

/** Deixa as barras do Android na cor do tema da calculadora. */
@CapacitorPlugin(name = "Bars")
public class BarsPlugin extends Plugin {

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
