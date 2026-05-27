package loginapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText edLogin, edPass;
    Button btLogin;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        db = new DBHelper(this);

        edLogin = findViewById(R.id.edLogin);
        edPass = findViewById(R.id.edPass);
        btLogin = findViewById(R.id.btLogin);

        btLogin.setOnClickListener(v -> {

            String user = edLogin.getText().toString().trim();
            String pass = edPass.getText().toString().trim();

            if (user.isEmpty()) {
                Toast.makeText(this, "Digite o usuário", Toast.LENGTH_SHORT).show();
                return;
            }

            if (pass.isEmpty()) {
                Toast.makeText(this, "Digite a senha", Toast.LENGTH_SHORT).show();
                return;
            }

            String res = db.validarLogin(user, pass);

            if ("OK".equals(res)) {
                Toast.makeText(this, "Login OK!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Usuário ou senha incorretos", Toast.LENGTH_SHORT).show();
            }
        });
    }
}