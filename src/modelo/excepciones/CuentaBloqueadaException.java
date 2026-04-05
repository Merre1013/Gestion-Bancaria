
package modelo.excepciones;
import java.time.LocalDateTime;

public class CuentaBloqueadaException  extends SistemaBancarioException{
    public CuentaBloqueadaException(String mensaje, String codigoError) {
        super(mensaje, codigoError);
    }
    
}
