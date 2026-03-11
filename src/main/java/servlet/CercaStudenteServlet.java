package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/cercaStudente")
public class CercaStudenteServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1️. Leggere parametro dalla query string
        String nome = request.getParameter("nome");

        // 2️. Tipo di risposta JSON
        response.setContentType("application/json");

        PrintWriter out = response.getWriter();

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // 3️. Caricare driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 4️. Connessione al database
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/scuola",
                    "root",
                    "");

            stmt = conn.createStatement();

            // 5️. Query SQL
            String query = "SELECT * FROM studenti WHERE nome = '" + nome + "'";
            rs = stmt.executeQuery(query);

            // 6️. Creazione JSON manuale
            out.print("[");
            boolean first = true;

            while (rs.next()) {
                if (!first) out.print(",");

                out.print("{");
                out.print("\"id\": " + rs.getInt("id") + ",");
                out.print("\"nome\": \"" + rs.getString("nome") + "\",");
                out.print("\"cognome\": \"" + rs.getString("cognome") + "\",");
                out.print("\"eta\": " + rs.getInt("eta"));
                out.print("}");

                first = false;
            }
            out.print("]");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}