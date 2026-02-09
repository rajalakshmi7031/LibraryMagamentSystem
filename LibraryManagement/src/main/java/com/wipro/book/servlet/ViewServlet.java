package com.wipro.book.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

import com.wipro.book.bean.BookBean;


@WebServlet("/ViewServlet")
public class ViewServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
 protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		HttpSession session=request.getSession();
		BookBean bookbean=(BookBean)session.getAttribute("book");
		out.print("<html><body>");
		out.print("Book Title:"+bookbean.getBookName());
		out.print("Author Name:"+bookbean.getAuthor().getAuthorName());
		out.print("Author Contact:"+bookbean.getAuthor().getConductNumber());
		out.print("Book Price:"+bookbean.getCost());
		out.print("Book ISBN"+bookbean.getIsbn());
		out.print("</body></html>");
	}

}
