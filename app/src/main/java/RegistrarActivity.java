package loginapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CadastroActivity extends AppCompatActivity {

    EditText edNome, edUser, edPass1, edPass2;
    Button btSalvar;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        db = new DBHelper(this);

        edNome = findViewById(R.id.edNome);
        edUser = findViewById(R.id.edUser);
        edPass1 = findViewById(R.id.edPass1);
        edPass2 = findViewById(R.id.edPass2);
        btSalvar = findViewById(R.id.btSalvar);

        btSalvar.setOnClickListener(v -> {

            String nome = edNome.getText().toString().trim();
            String user = edUser.getText().toString().trim();
            String pass1 = edPass1.getText().toString().trim();
            String pass2 = edPass2.getText().toString().trim();

            if (nome.isEmpty() || user.isEmpty() || pass1.isEmpty() || pass2.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!pass1.equals(pass2)) {
                Toast.makeText(this, "Senhas não conferem", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean ok = db.inserirUsuario(user, pass1);

            if (ok) {
                Toast.makeText(this, "Usuário cadastrado!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Erro ao cadastrar", Toast.LENGTH_SHORT).show();
            }
        });
    }
}