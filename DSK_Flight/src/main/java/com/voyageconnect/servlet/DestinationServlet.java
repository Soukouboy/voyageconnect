package com.voyageconnect.servlet;

import java.io.IOException;

import com.voyageconnect.model.Destination;
import com.voyageconnect.service.DestinationService;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/destinations")
public class DestinationServlet extends HttpServlet {

	private DestinationService destinationService;

	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		this.destinationService = new DestinationService();
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			String idParam = req.getParameter("id");

			if (idParam == null || idParam.isEmpty()) {
				var destinations = destinationService.findAll();
				req.setAttribute("destinations", destinations);
				req.getRequestDispatcher("/WEB-INF/views/destinations.jsp").forward(req, resp);
				return;
			}

			Long id = parseId(idParam);
			var destinationOpt = destinationService.findById(id);
			if (!destinationOpt.isPresent()) {
				resp.sendRedirect(req.getContextPath() + "/destination");
				return;
			}

			if (req.getParameter("edit") != null) {
				req.setAttribute("destination", destinationOpt.get());
				req.getRequestDispatcher("/WEB-INF/views/destinations.jsp").forward(req, resp);
			} else if (req.getParameter("delete") != null) {
				destinationService.delete(id);
				resp.sendRedirect(req.getContextPath() + "/destination");
			} else {
				req.setAttribute("destination", destinationOpt.get());
				req.getRequestDispatcher("/WEB-INF/views/destination/detail.jsp").forward(req, resp);
			}

		} catch (Exception e) {
			e.printStackTrace();
			resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
		}
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			String action = req.getParameter("action");
			
				// Save or update based on presence of id
				Destination destination = new Destination();
				String idParam = req.getParameter("id");
				if (idParam != null && !idParam.isEmpty()) {
					destination.setId(Long.parseLong(idParam));
				}

				String country = req.getParameter("country");
				String city = req.getParameter("city");
				String region = req.getParameter("region");
				String description = req.getParameter("description");
				String imageUrl = req.getParameter("imageUrl");

				if (country != null) destination.setCountry(country);
				if (city != null) destination.setCity(city);
				if (region != null) destination.setRegion(region);
				if (description != null) destination.setDescription(description);
				if (imageUrl != null) destination.setImageUrl(imageUrl);

				if (idParam != null && !idParam.isEmpty()) {
					destinationService.update(destination);
				} else {
					destinationService.create(destination);
				}

				resp.sendRedirect(req.getContextPath() + "/destinations");
		} catch (Exception e) {
			e.printStackTrace();
			resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
		}
	}

	private Long parseId(String idParam) {
		try {
			if (idParam != null && !idParam.isEmpty()) {
				return Long.parseLong(idParam);
			}
		} catch (NumberFormatException e) {
			e.printStackTrace();
		}
		return null;
	}
}
