package zeev.fraiman.firstapp_exacttime;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.util.Locale;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity {

    private TextView infoTextView;
    private Button startButton, stopButton, renewButton;
    private int targetTimeInSeconds;
    private long startTime;
    private CountDownTimer timer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        infoTextView = findViewById(R.id.infoTextView);
        startButton = findViewById(R.id.startButton);
        stopButton = findViewById(R.id.stopButton);
        renewButton = findViewById(R.id.renewButton);

        stopButton.setVisibility(View.GONE);
        renewButton.setVisibility(View.GONE);

        targetTimeInSeconds = (int)((60-5+1)*Math.random());
        infoTextView.setText("Press Start and then Stop exactly in "
                + targetTimeInSeconds + " second!");

        startButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startGame();
            }
        });

        stopButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopGame();
            }
        });

        renewButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                targetTimeInSeconds = (int)((60-5+1)*Math.random());
                infoTextView.setText("Press Start and then Stop exactly in "
                        + targetTimeInSeconds + " second!");
                stopButton.setVisibility(View.GONE);
                startButton.setVisibility(View.VISIBLE);
                renewButton.setVisibility(View.GONE);
            }
        });
    }

    private void startGame() {
        /*targetTimeInSeconds = (int)((60-5+1)*Math.random());
        infoTextView.setText("Press Start and then Stop exactly in "
                + targetTimeInSeconds + " second!");
        */
        startButton.setVisibility(View.GONE);
        renewButton.setVisibility(View.GONE);
        stopButton.setVisibility(View.VISIBLE);

        startTime = System.currentTimeMillis();

        timer = new CountDownTimer(60000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {

            }

            @Override
            public void onFinish() {
                stopGame();
            }
        };
        timer.start();
    }

    private void stopGame() {
        if (timer != null) {
            timer.cancel();
        }

        long elapsedTime = System.currentTimeMillis() - startTime;

        long targetTimeInMillis = TimeUnit.SECONDS.toMillis(targetTimeInSeconds);
        long difference = Math.abs(elapsedTime - targetTimeInMillis);

        long differenceInSeconds = (long) (difference / 1000.0);
        long userResultInSeconds = (long) (elapsedTime / 1000.0);

        String resultText = "Conceived: "+targetTimeInSeconds+" sec.\n";
        resultText+="Your result: "+userResultInSeconds+" sec.\n";
        resultText+="Error: "+differenceInSeconds+" sec.";

        infoTextView.setText(resultText);

        stopButton.setVisibility(View.GONE);
        startButton.setVisibility(View.GONE);
        renewButton.setVisibility(View.VISIBLE);

    }
}