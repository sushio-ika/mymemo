package com.example.mymemo

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import java.io.BufferedReader
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.InputStreamReader
import java.lang.Exception
import java.lang.StringBuilder

class MainActivity : AppCompatActivity() {

    // 入力テキストUIとボタンUI
    private lateinit var memoEditText: EditText
    private lateinit var saveButton: Button

    // 保存するファイル名
    private val FILENAME = "my_simple_memo.txt"

    // アプリ起動時の処理
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 入力テキスト欄とボタンセット
        memoEditText = findViewById(R.id.memo_edit_text)
        saveButton = findViewById(R.id.save_button)

        // メモ読み込み
        loadMemo()

        // 保存ボタンクリック時処理
        saveButton.setOnClickListener {
            saveMemo()
        }
    }

    // セーブボタン処理
    private fun saveMemo() {
        // テキストを取得
        val memoText = memoEditText.text.toString()

        var output_file: FileOutputStream? = null
        try {
            // ファイルを保存
            output_file = openFileOutput(FILENAME, Context.MODE_PRIVATE)
            output_file.write(memoText.toByteArray())
            Toast.makeText(this, "メモを保存しました", Toast.LENGTH_SHORT).show()
            Log.d("MainActivity", "Memo saved to $FILENAME")
        } catch (e: Exception) {
            // 失敗処理
            e.printStackTrace()
            Toast.makeText(this, "保存に失敗しました", Toast.LENGTH_SHORT).show()
            Log.e("MainActivity", "Error saving memo: ${e.message}")
        } finally {
            // ファイルを閉じる
            output_file?.close()
        }
    }

    // ロード処理
    private fun loadMemo() {
        var inputfile: FileInputStream? = null
        try {
            // 読み込み処理
            inputfile = openFileInput(FILENAME)
            val isr = InputStreamReader(inputfile)
            val buffer = BufferedReader(isr)
            val str = StringBuilder()
            var text: String?
            while (buffer.readLine().also { text = it } != null) {
                str.append(text).append("\n")
            }

            // 最後の改行を削除
            if (str.isNotEmpty() && str.last() == '\n') {
                str.deleteCharAt(str.length - 1)
            }

            // テキストをセット
            memoEditText.setText(str.toString())
            Log.d("MainActivity", "Memo loaded from $FILENAME")
        } catch (e: Exception) {
            // ファイルが存在しない場合、初回も含む
            e.printStackTrace()
            Log.i("MainActivity", "No memo file found or error loading: ${e.message}")
        } finally {
            // ファイルを閉じる
            inputfile?.close()
        }
    }
}
