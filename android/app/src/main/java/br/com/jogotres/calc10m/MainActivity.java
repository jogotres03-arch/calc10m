package br.com.jogotres.calc10m;

import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Mantém o layout original mesmo com a fonte do sistema ampliada
        getBridge().getWebView().getSettings().setTextZoom(100);
    }
}
