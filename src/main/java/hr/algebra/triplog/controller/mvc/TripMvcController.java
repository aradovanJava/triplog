package hr.algebra.triplog.controller.mvc;

import hr.algebra.triplog.dto.TripDto;
import hr.algebra.triplog.entity.User;
import hr.algebra.triplog.enums.TripStatus;
import hr.algebra.triplog.enums.TripType;
import hr.algebra.triplog.service.TripService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.NoSuchElementException;

@Controller
@RequestMapping("/trips")
public class TripMvcController {

    private final TripService tripService;

    public TripMvcController(TripService tripService) {
        this.tripService = tripService;
    }

    @GetMapping
    public String list(
        @RequestParam(required = false) String query,
        @RequestParam(required = false) TripType type,
        @RequestParam(required = false) TripStatus status,
        @RequestParam(required = false) String continent,
        Model model
    ) {
        boolean searching = query != null || type != null || status != null || continent != null;
        model.addAttribute("trips", searching
            ? tripService.search(query, type, status, continent)
            : tripService.findAll());
        model.addAttribute("tripTypes", TripType.values());
        model.addAttribute("tripStatuses", TripStatus.values());
        model.addAttribute("query", query);
        model.addAttribute("selectedType", type);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("continent", continent);
        return "trips/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        try {
            model.addAttribute("trip", tripService.findById(id));
            return "trips/detail";
        } catch (NoSuchElementException e) {
            return "redirect:/trips";
        }
    }

    @GetMapping("/new")
    @PreAuthorize("hasRole('ADMIN')")
    public String newForm(Model model) {
        model.addAttribute("trip", new TripDto(
            null, "", "", "", null, null, null, null,
            null, null, "", "", null, "", "", null, null, null
        ));
        model.addAttribute("tripTypes", TripType.values());
        model.addAttribute("tripStatuses", TripStatus.values());
        model.addAttribute("editMode", false);
        return "trips/form";
    }

    @PostMapping("/new")
    @PreAuthorize("hasRole('ADMIN')")
    public String create(
        @Valid @ModelAttribute("trip") TripDto dto,
        BindingResult result,
        @AuthenticationPrincipal User currentUser,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            model.addAttribute("tripTypes", TripType.values());
            model.addAttribute("tripStatuses", TripStatus.values());
            model.addAttribute("editMode", false);
            return "trips/form";
        }
        tripService.create(dto, currentUser);
        redirectAttributes.addFlashAttribute("successMessage", "Trip added to your log.");
        return "redirect:/trips";
    }

    @GetMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String editForm(@PathVariable Long id, Model model) {
        try {
            model.addAttribute("trip", tripService.findById(id));
            model.addAttribute("tripTypes", TripType.values());
            model.addAttribute("tripStatuses", TripStatus.values());
            model.addAttribute("editMode", true);
            return "trips/form";
        } catch (NoSuchElementException e) {
            return "redirect:/trips";
        }
    }

    @PostMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String update(
        @PathVariable Long id,
        @Valid @ModelAttribute("trip") TripDto dto,
        BindingResult result,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            model.addAttribute("tripTypes", TripType.values());
            model.addAttribute("tripStatuses", TripStatus.values());
            model.addAttribute("editMode", true);
            return "trips/form";
        }
        tripService.update(id, dto);
        redirectAttributes.addFlashAttribute("successMessage", "Trip updated.");
        return "redirect:/trips";
    }

    @PostMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        tripService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Trip removed.");
        return "redirect:/trips";
    }
}
