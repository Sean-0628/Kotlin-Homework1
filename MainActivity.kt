package com.example.112360157

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import androidx.activity.EdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.Insets
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var ed_name: EditText
    private lateinit var tv_text: TextView
    private lateinit var tv_name: TextView
    private lateinit var tv_winner: TextView
    private lateinit var tv_mmora: TextView
    private lateinit var tv_cmora: TextView
    private lateinit var btn_scissor: RadioButton
    private lateinit var btn_stone: RadioButton
    private lateinit var btn_paper: RadioButton
    private lateinit var btn_mora: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        EdgeToEdge.enable(this)
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        ed_name = findViewById(R.id.edit_name)
        tv_text = findViewById(R.id.textView)
        tv_name = findViewById(R.id.textView3)
        tv_winner = findViewById(R.id.textView4)
        tv_mmora = findViewById(R.id.textView5)
        tv_cmora = findViewById(R.id.textView6)

        btn_scissor = findViewById(R.id.btn_scissor)
        btn_stone = findViewById(R.id.btn_stone)
        btn_paper = findViewById(R.id.btn_paper)
        btn_mora = findViewById(R.id.btn_mora)

        btn_mora.setOnClickListener {

            if (ed_name.text.isEmpty()) {
                tv_text.text = "請輸入玩家姓名"
            } else {
                tv_name.text = "名字\n${ed_name.text}"

                if (btn_scissor.isChecked) {
                    tv_mmora.text = "我方出拳\n剪刀"
                } else if (btn_stone.isChecked) {
                    tv_mmora.text = "我方出拳\n石頭"
                } else {
                    tv_mmora.text = "我方出拳\n布"
                }

                val computer_random = (0..2).random()

                when (computer_random) {
                    0 -> tv_cmora.text = "電腦出拳\n剪刀"
                    1 -> tv_cmora.text = "電腦出拳\n石頭"
                    2 -> tv_cmora.text = "電腦出拳\n布"
                }

                if ((btn_scissor.isChecked && computer_random == 2) ||
                    (btn_stone.isChecked && computer_random == 0) ||
                    (btn_paper.isChecked && computer_random == 1)
                ) {
                    tv_winner.text = "勝利者\n${ed_name.text}"
                    tv_text.text = "恭喜您獲勝了！！！"
                } else if ((btn_scissor.isChecked && computer_random == 1) ||
                    (btn_stone.isChecked && computer_random == 2) ||
                    (btn_paper.isChecked && computer_random == 0)
                ) {
                    tv_winner.text = "勝利者\n電腦"
                    tv_text.text = "可惜，電腦獲勝了！"
                } else {
                    tv_winner.text = "勝利者\n平手"
                    tv_text.text = "平局，請再試一次！"
                }
            }
        }
    }
}
