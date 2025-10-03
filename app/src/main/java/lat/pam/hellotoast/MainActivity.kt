package lat.pam.hellotoast

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var mCount = 0
    private lateinit var mShowCount: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        mShowCount = findViewById(R.id.show_count)
        val buttonCountUp = findViewById<Button>(R.id.button_count)
        val buttonToast = findViewById<Button>(R.id.button_toast)

        buttonCountUp.setOnClickListener {
            mCount++ // Tambah hitungan
            mShowCount.text = mCount.toString()
        }

        buttonToast.setOnClickListener {
            val toastMessage = getString(R.string.toast_message)
            Toast.makeText(this, toastMessage, Toast.LENGTH_LONG).show()
        }
    }
}