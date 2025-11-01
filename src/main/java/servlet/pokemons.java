package servlet;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
import dominio.Pokemon;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jrasc
 */
@WebServlet("/welcome")
public class pokemons extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet pokemons</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet pokemons at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String nombre = request.getParameter("nombre");
        String numero = request.getParameter("numero");
        String tipo = request.getParameter("tipo");
        String url = request.getParameter("url");

        if (nombre == null || nombre.isEmpty()) {
            request.setAttribute("error", "El nombre no debe estar vacio");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }

        if (numero == null || numero.isEmpty()) {
            request.setAttribute("error", "El pokemon debe de tener un numero");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }

        int numeroPokemon = Integer.parseInt(numero);
        if (numeroPokemon <= 0) {
            request.setAttribute("error", "El numero del pokemon debe ser mayor a 0");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }

        if (tipo == null || tipo.isEmpty()) {
            request.setAttribute("error", "El pokemon debe de tener un tipo");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }

        if (url == null || url.isEmpty()) {
            request.setAttribute("error", "Debes agregar una imagen al pokemon");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }

        Pokemon pokemon = new Pokemon(nombre, numeroPokemon, tipo, url);

        List<Pokemon> pokemones = (List<Pokemon>) getServletContext().getAttribute("listaPokemones");
        if (pokemones == null) {
            pokemones = new ArrayList<>();
            getServletContext().setAttribute("listaPokemones", pokemones);
        }
        pokemones.add(pokemon);
        response.sendRedirect(request.getContextPath() + "/welcome.jsp");
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
