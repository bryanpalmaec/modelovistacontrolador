package controladores;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import modelos.Rectangulo;

import java.io.IOException;

@WebServlet(name="ServletControlador", urlPatterns = {"/ServletControlador"})
public class ServletRectangulo extends HttpServlet {
    /*
    * Procesamos la peticiones reques para ambos metodos HTTP <code>GET</code> y <code>POST</code
    *
    * @param request servlet request
    * @param response servlet response
    * @throws ServletException para control de excepciones del Servlet que pueden ocurrir
    * @throws IOException para posibles manejo de caracteres
    * */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //1. Procesamos los parametros
        String accion = request.getParameter("accion");
        //2. Creamos los JavaBeans (clase Modelo)
        Rectangulo rectanguloRequest = new Rectangulo(2,1);
        Rectangulo rectanguloSession = new Rectangulo(3,4);
        Rectangulo rectanguloApplication = new Rectangulo(5,6);
        //3. Agregamos el JavaBeans a algun alcance (request, session, applitcation
        if("agregarVariables".equals(accion)){
            //Setteamos el objeto en el alcance request
            request.setAttribute("rectanguloRequest", rectanguloRequest);
            //Setteamos el objeto en el alcance de sesion
            HttpSession session = request.getSession();
            session.setAttribute("rectanguloSession", rectanguloSession);
            //Alcance de la aplicacion
            ServletContext application = getServletContext();
            application.setAttribute("rectanguloApplication", rectanguloApplication);

            //Setteamos el mensaje
            request.setAttribute("mensaje","Las variables fueron agregadas");

            //4. Redireccionamiento
            request.getRequestDispatcher("index.jsp").forward(request,response);
        }else if("listarVariables".equals(accion)){
            request.getRequestDispatcher("WEB-INF/alcanceparametros.jsp").forward(request,response);
        }else{
            request.setAttribute("mensaje","Accion no proporcionada o desconocida");
            request.getRequestDispatcher("index.jsp").forward(request,response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
