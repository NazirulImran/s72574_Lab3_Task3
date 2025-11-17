package s72574.lab3.task3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import s72574.lab3.task3.databinding.ActivityMainBinding
import android.widget.SeekBar


class MainActivity : AppCompatActivity() {

    // Binding object (generated from activity_main.xml)
    // Can access views directly via binding
    private lateinit var binding: ActivityMainBinding

    // State variables
    private var currentName: String = "" //Store current text input from EditText
    private var isGreetingEnabled: Boolean = false //Track Switch state
    private var isShoutMode: Boolean = false //Track Shout Mode state


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate layout using Data Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //call function to setup listeners
        setupListeners()
    }

    private fun setupListeners() {

        // 1. Text change listener on EditText
        binding.edtName.addTextChangedListener(object : TextWatcher {

            //called before text changes
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
                // Not used, required by interface
            }

            //called as text being typed or deleted
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // Update current name and greeting
                //if null, set to empty string
                currentName = s?.toString()?.trim() ?: ""
                updateGreeting()
            }

            //call after text changes
            override fun afterTextChanged(s: Editable?) {
                // Not used
            }
        })

        // 2. Checked change listener on Switch
        binding.switchEnable.setOnCheckedChangeListener { _, isChecked ->

            //update state variable
            isGreetingEnabled = isChecked
            //update status text ("enable" / "disable")
            updateStatusText()
            //update greeting if necessary
            updateGreeting()
        }

        // 3. Checked change listener on CheckBox
        binding.checkShout.setOnCheckedChangeListener { _, isChecked ->

            isShoutMode = isChecked //update state variable

            if (isChecked) {
                //if shout mode, convert greeting to uppercase
                binding.txtGreeting.text = binding.txtGreeting.text.toString().uppercase()
            } else {
                //if not checked, update normally
                updateGreeting()
            }
        }

        // 4. SeekBar change listener for text size
        binding.seekTextSize.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {

                //minimum text size is 12
                val size = if (progress < 12) 12f
                else progress.toFloat()
                binding.txtGreeting.textSize = size
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
                // Not used, required by interface
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                // Not used, required by interface
            }
        })
    }

        //method to update status TextView based on switch state
        private fun updateStatusText() {
            binding.txtStatus.text =
                if (isGreetingEnabled) "Greeting is enabled." else "Greeting is disabled."
        }

        //Function to update greeting TextView based on Switch and EditText states
        private fun updateGreeting() {
            val message = when {
                //switch enable and name is not empty
                isGreetingEnabled && currentName.isNotEmpty() -> "Hello, $currentName!"
                //Switch enabled and name is empty
                isGreetingEnabled && currentName.isEmpty() -> "Please type your name."
                //Switch disabled
                else -> ""
            }
            binding.txtGreeting.text = if (isShoutMode) message.uppercase() else message
        }
}
