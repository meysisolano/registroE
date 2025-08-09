package org.example.registroE.run;

import org.openxava.util.*;

/**
 * Ejecuta esta clase para arrancar la aplicación.
 *
 * Con OpenXava Studio/Eclipse: Botón derecho del ratón > Run As > Java Application
 */

public class registroE {

	public static void main(String[] args) throws Exception {
		DBServer.start("registroE-db"); // Para usar tu propia base de datos comenta esta línea y configura src/main/webapp/META-INF/context.xml
		AppServer.run("registroE"); // Usa AppServer.run("") para funcionar en el contexto raíz
	}

}
