package com.cinematch.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(urlPatterns = {"", "/accueil"})
public class AccueilServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("titre", "CineMatch");

        request.setAttribute("message",
                "Découvrez des films adaptés à vos goûts.");

        request.getRequestDispatcher("/WEB-INF/views/accueil.jsp")
                .forward(request, response);
    }
}