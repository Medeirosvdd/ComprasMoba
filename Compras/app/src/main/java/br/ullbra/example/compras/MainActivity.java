package br.ullbra.example.compras;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



public class MainActivity extends AppCompatActivity {

    CheckBox chkArroz, chkLeite, chkCarne, chkFeijao;
    Button btTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        chkArroz = (CheckBox) findViewById(R.id.chkArroz);
        chkLeite = (CheckBox) findViewById(R.id.chkLeite);
        chkCarne = (CheckBox) findViewById(R.id.chkCarne);
        chkFeijao = (CheckBox) findViewById(R.id.chkFeijao);
        Button btTotal = (Button) findViewById(R.id.btTotal);
        btTotal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                double total = 0;
                if (chkArroz.isChecked())  {  total += 2.69; }
                if (chkLeite.isChecked())   {  total += 5.00;  }
                if (chkCarne.isChecked()) {  total += 9.7;   }
                if (chkFeijao.isChecked())  { total += 2.30; }

                AlertDialog.Builder dialogo = new AlertDialog.Builder(MainActivity.this);
                dialogo.setTitle("Aviso");
                dialogo.setMessage("Valor total da compra :"+ String.valueOf(total));
                dialogo.setNeutralButton("OK", null);
                dialogo.show();

            }  });

    }
}
