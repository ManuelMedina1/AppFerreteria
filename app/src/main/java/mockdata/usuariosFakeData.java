package mockdata;

import com.example.appferreteria.UsuarioActivity;

import java.util.ArrayList;
import java.util.List;

public class usuariosFakeData {

    private static List<UsuarioActivity> usuarios = new ArrayList<>();

    private static UsuarioActivity usuarioActual = null;

    static{
        usuarios.add(new UsuarioActivity("Nicole", "Nicolix", "administrador"));

    }
}
