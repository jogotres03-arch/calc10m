package br.com.jogotres.calc10m;

import android.os.Bundle;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(BarsPlugin.class);
        super.onCreate(savedInstanceState);
        // Mesmo comportamento em todas as versões: o app desenha sob as barras e reserva o espaço abaixo
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        // Mantém o layout original mesmo com a fonte do sistema ampliada
        getBridge().getWebView().getSettings().setTextZoom(100);

        // O espaço das barras é reservado só aqui. Se o Android já o reservou, os valores chegam zerados.
        View content = findViewById(android.R.id.content);
        ViewCompat.setOnApplyWindowInsetsListener(content, (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            // Em cima vale a barra de status, que já cobre o recorte da câmera
            int statusBar = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top;
            view.setPadding(bars.left, statusBar > 0 ? statusBar : bars.top, bars.right, bars.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
    }
}
