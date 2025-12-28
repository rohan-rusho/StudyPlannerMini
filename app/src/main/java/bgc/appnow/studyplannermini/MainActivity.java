package bgc.appnow.studyplannermini;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTotalHours, editDays;
    private TextView textResult;
    private AppCompatButton btnCopy, btnShare, btnReset;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTotalHours = findViewById(R.id.editTotalHours);
        editDays = findViewById(R.id.editDays);
        textResult = findViewById(R.id.textStudyResult);
        btnCopy = findViewById(R.id.btnCopyStudy);
        btnShare = findViewById(R.id.btnShareStudy);
        btnReset = findViewById(R.id.btnResetStudy);

        findViewById(R.id.btnCalculateStudy).setOnClickListener(v -> calculateStudy());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> reset());
    }

    private void calculateStudy() {
        String hoursStr = editTotalHours.getText().toString().trim();
        String daysStr = editDays.getText().toString().trim();

        if (hoursStr.isEmpty() || daysStr.isEmpty()) {
            Toast.makeText(this, "Enter all values", Toast.LENGTH_SHORT).show();
            return;
        }

        double totalHours = Double.parseDouble(hoursStr);
        int days = Integer.parseInt(daysStr);

        if (days <= 0 || totalHours <= 0) {
            Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show();
            return;
        }

        double hoursPerDay = totalHours / days;
        int minutesPerDay = (int) (hoursPerDay * 60);

        DecimalFormat df = new DecimalFormat("#.##");

        resultText =
                "Hours per day: " + df.format(hoursPerDay) + "\n" +
                        "Minutes per day: " + minutesPerDay + "\n" +
                        "Weekly total: " + df.format(totalHours);

        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(ClipData.newPlainText("StudyPlannerMini", resultText));
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(intent, "Share Study Plan"));
    }

    private void reset() {
        editTotalHours.setText("");
        editDays.setText("");
        textResult.setText("Study plan will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
        resultText = "";
    }
}
