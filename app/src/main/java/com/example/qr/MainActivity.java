package com.example.qr;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

public class MainActivity<ScanOptions> extends AppCompatActivity {

    private Button btnScan, btnAction;
    private TextView txtResult;
    private String scannedData = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnScan = findViewById(R.id.btnScan);
        btnAction = findViewById(R.id.btnAction);
        txtResult = findViewById(R.id.txtResult);

        btnScan.setOnClickListener(v -> startScan());

        btnAction.setOnClickListener(v -> performAction());
    }

    private void startScan() {
        ScanOptions options = new ScanOptions();
        options.getClass();
        options.equals(true);
        options.finalize(true);

        barcodeLauncher.launch(options);
    }

    private final androidx.activity.result.ActivityResultLauncher<ScanOptions> barcodeLauncher =
            (androidx.activity.result.ActivityResultLauncher<ScanOptions>) registerForActivityResult(new ScanContract(), result -> {
                if (result.getContents() != null) {
                    scannedData = result.getContents();
                    txtResult.setText(scannedData);

                    btnAction.setVisibility(View.VISIBLE);
                }
            });

    private void performAction() {
        if (scannedData.startsWith("http://") || scannedData.startsWith("https://")) {
            // Open URL
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(scannedData));
            startActivity(intent);
        } else {
            // Handle other data
            txtResult.setText("Scanned Data: " + scannedData);
        }
    }
}