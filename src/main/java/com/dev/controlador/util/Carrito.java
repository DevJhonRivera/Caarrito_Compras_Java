package com.dev.controlador.util;

import com.dev.jt.modelo.DetallePedido;
import java.util.ArrayList;
import javax.servlet.http.HttpServletRequest;

public class Carrito {

    public void AgregarCarrito(DetallePedido detalle, HttpServletRequest request) {
        ArrayList<DetallePedido> lista = ObtenerSesion(request);
        int posc =ExisteProducto(lista, detalle.getProducto().getIdProd());
        
        if(posc == -1){
            lista.add(detalle);
        }else{
            DetallePedido objDet = lista.get(posc);
            objDet.AumentarCantidad(detalle.getCantidad());
            lista.set(posc, objDet);
        }
        GuardarSession(request, lista);
    }
    public double ImporteTotal(ArrayList<DetallePedido> lista){
        double total=0;
        for(DetallePedido item : lista){
            total+= item.Importe();
        }
    return total;
    }
    
    public void RemoverItemCarrito(HttpServletRequest request, int indice){
        ArrayList<DetallePedido> lista = ObtenerSesion(request);
        lista.remove(indice);
        GuardarSession(request, lista);
    }

    public ArrayList<DetallePedido> ObtenerSesion(HttpServletRequest request) {
        ArrayList<DetallePedido> lista;
        if (request.getSession().getAttribute("carrito") == null) {
            lista = new ArrayList<>();
        } else {
            lista = (ArrayList<DetallePedido>) request.getSession().getAttribute("carrito");

        }
        return lista;

    }

    public void GuardarSession(HttpServletRequest request, ArrayList<DetallePedido> lista) {
        request.getSession().setAttribute("carrito", lista);
    }
    public int ExisteProducto(ArrayList<DetallePedido> lista, int idProd){
        
        for (int i =0; i<lista.size();i++){
            if(lista.get(i).getProducto().getIdProd() == idProd){
                return i;
            }
        }
        return -1;
    }

}
