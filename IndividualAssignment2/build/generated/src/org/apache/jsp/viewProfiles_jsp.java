package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class viewProfiles_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("<title>All Student Profiles</title>\n");
      out.write("<link rel=\"stylesheet\" href=\"CSS/style.css\">\n");
      out.write("<style>\n");
      out.write(".container { width: 1200px; max-width: 98%; max-height: 95vh; overflow-y: auto; padding: 20px; }\n");
      out.write("table { width: 100%; border-collapse: collapse; margin-top: 20px; background: white; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }\n");
      out.write("th { background: #764ba2; color: white; padding: 12px; font-size: 0.85em; text-transform: uppercase; }\n");
      out.write("td { padding: 10px; border-bottom: 1px solid #eee; text-align: left; font-size: 0.8em; vertical-align: top; }\n");
      out.write(".intro-cell { max-width: 200px; font-style: italic; color: #666; }\n");
      out.write(".action-links a { color: #764ba2; text-decoration: none; font-weight: bold; }\n");
      out.write(".delete-btn { color: #ff4d4d; background: none; border: none; font-weight: bold; cursor: pointer; padding: 0; font-family: inherit; }\n");
      out.write("</style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("<div class=\"container\">\n");
      out.write("<h1>Student Profiles</h1>\n");
      out.write("<table>\n");
      out.write("<tr>\n");
      out.write("<th>Student ID</th>\n");
      out.write("<th>Full Name</th>\n");
      out.write("<th>Program</th>\n");
      out.write("<th>Email</th>\n");
      out.write("<th>Hobbies</th>\n");
      out.write("<th>Self Introduction</th>\n");
      out.write("<th>Actions</th>\n");
      out.write("</tr>\n");

try {
Class.forName("org.apache.derby.jdbc.ClientDriver");
Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/student_profiles", "app", "app");
Statement stmt = conn.createStatement();
ResultSet rs = stmt.executeQuery("SELECT * FROM profile");
while(rs.next()) {

      out.write("\n");
      out.write("<tr>\n");
      out.write("<td>");
      out.print( rs.getString("studentID") );
      out.write("</td>\n");
      out.write("<td>");
      out.print( rs.getString("fullName") );
      out.write("</td>\n");
      out.write("<td>");
      out.print( rs.getString("program") );
      out.write("</td>\n");
      out.write("<td>");
      out.print( rs.getString("email") );
      out.write("</td>\n");
      out.write("<td>");
      out.print( rs.getString("hobbies") );
      out.write("</td>\n");
      out.write("<td class=\"intro-cell\">");
      out.print( rs.getString("intro") );
      out.write("</td>\n");
      out.write("<td class=\"action-links\">\n");
      out.write("<a href=\"editProfile.jsp?id=");
      out.print( rs.getString("studentID") );
      out.write("\">Update</a> |\n");
      out.write("<form action=\"ProfileServlet\" method=\"post\" style=\"display:inline;\" onsubmit=\"return confirm('Delete this student record?');\">\n");
      out.write("<input type=\"hidden\" name=\"action\" value=\"delete\">\n");
      out.write("<input type=\"hidden\" name=\"studentID\" value=\"");
      out.print( rs.getString("studentID") );
      out.write("\">\n");
      out.write("<button type=\"submit\" class=\"delete-btn\">Delete</button>\n");
      out.write("</form>\n");
      out.write("</td>\n");
      out.write("</tr>\n");

}
conn.close();
} catch(Exception e) { out.println("<tr><td colspan='7'>Error: " + e.getMessage() + "</td></tr>"); }

      out.write("\n");
      out.write("</table>\n");
      out.write("\n");
      out.write("<a href=\"index.html\" style=\"color: #764ba2; font-weight: bold;\">+ Create New Profile</a>\n");
      out.write("</div>\n");
      out.write("</body>\n");
      out.write("</html>");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
